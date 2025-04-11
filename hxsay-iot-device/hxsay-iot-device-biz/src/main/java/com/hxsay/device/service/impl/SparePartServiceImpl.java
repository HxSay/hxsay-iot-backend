package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.dao.param.SparePartStockInParam;
import com.hxsay.device.dao.pojo.SparePart;
import com.hxsay.device.dao.pojo.SparePartStock;
import com.hxsay.device.dao.vo.BatchSparePartVo;
import com.hxsay.device.mapper.SparePartMapper;
import com.hxsay.device.service.ISparePartService;
import com.hxsay.device.service.ISparePartStockService;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
@Service
public class SparePartServiceImpl extends ServiceImpl<SparePartMapper, SparePart> implements ISparePartService {

    @Autowired
    ISparePartStockService stockService;
    @Override
    public void addSparePart(SparePart sparePart) {
        this.save(sparePart);
    }

    @Override
    public void updateSparePart(SparePart sparePart) {
        this.updateById(sparePart);
    }

    @Override
    public void deleteSparePart(SparePart sparePart) {
        this.removeById(sparePart);
    }

    @Override
    public IPage<SparePart> listSparePart(IPage<SparePart> page) {
        IPage<SparePart> sparePartIPage = this.page(page, null);
        return sparePartIPage;
    }

    void checkSparePartExist(String sparePartNo,String sparePartName){
        LambdaQueryWrapper<SparePart> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(SparePart::getSparePartNo,sparePartNo).or()
                .eq(SparePart::getSparePartName,sparePartName);
        if(this.count(lambdaQueryWrapper) > 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.SPARE_PART_LEGDER_EXISTS);
        }
    }

    void checkSparePartNotExist(String sparePartNo,String sparePartName){
        LambdaQueryWrapper<SparePart> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(SparePart::getSparePartNo,sparePartNo).or()
                .eq(SparePart::getSparePartName,sparePartName);
        if(this.count(lambdaQueryWrapper) == 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.SPARE_PART_LEGDER_NOT_EXISTS);
        }
    }

    @Override
    public void sparePartLegder(SparePart sparePart) {
        //1. 检查备件id、备件名称是否存在
        checkSparePartExist(sparePart.getSparePartNo(), sparePart.getSparePartName());
        //2. 备件台账插入数据
        addSparePart(sparePart);
    }

    @Override
    public List<BatchSparePartVo> batchSparePartLegder(List<SparePart> sparePartList) {
        //批量插入备品备件，如果出现异常则跳过，
        // 并将异常信息返回到前端提示哪些备件没有插入成功
        //todo 后期可以用布隆过滤器优化
        List<BatchSparePartVo> retList = new ArrayList<>();
        for (SparePart sparePart : sparePartList) {
            try {
                sparePartLegder(sparePart);
            } catch (Exception e) {
                BatchSparePartVo batchSparePartVo = BatchSparePartVo
                        .builder()
                        .sparePart(sparePart)
                        .errorMsg(e.getMessage())
                        .build();
                retList.add(batchSparePartVo);
            }
        }
        return retList;
    }

    @Override
    @Transactional
    public void sparePartStockIn(SparePartStockInParam stockInParam) {
        //1. 检查备件台账是否存在，不存在则报错
         checkSparePartNotExist(stockInParam.getSparePartNo(), stockInParam.getSparePartName());
        //2. 备件库存数量修改，
        // 如果存在，则直接修改库存数量
        Integer stockInQuantity = stockInParam.getStockInQuantity();
        if(stockInQuantity <= 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.SPARE_PART_STOCK_IN_QUANTITY_LESS_THAN_ZERO);
        }
        LambdaQueryWrapper<SparePartStock> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(SparePartStock::getSparePartNo, stockInParam.getSparePartNo());
        if(stockService.count(lambdaQueryWrapper) == 0){
            // 如果备件库存信息不存在，则创建备件库存
            SparePartStock sparePartStock = SparePartStock.builder()
                    .sparePartNo(stockInParam.getSparePartNo())
                    .stockQuantity(stockInQuantity)
                    .safetyStock(0)
                    .storageLocation(stockInParam.getStorageLocation())
                    .lastUpdateTime(LocalDateTime.now())
                    .build();
            stockService.save(sparePartStock);
        }else{
            stockService.update(
                    new LambdaUpdateWrapper<SparePartStock>()
                            .setSql("stock_quantity = stock_quantity + " + stockInQuantity)
                            .set(SparePartStock::getLastUpdateTime, LocalDateTime.now()));
        }
    }
}
