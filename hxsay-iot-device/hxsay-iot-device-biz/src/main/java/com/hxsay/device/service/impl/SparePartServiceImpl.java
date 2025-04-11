package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.dao.pojo.SparePart;
import com.hxsay.device.dao.vo.BatchSparePartVo;
import com.hxsay.device.mapper.SparePartMapper;
import com.hxsay.device.service.ISparePartService;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import org.springframework.stereotype.Service;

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

    void checkSparePartExist(SparePart sparePart){
        LambdaQueryWrapper<SparePart> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(SparePart::getSparePartNo,sparePart.getSparePartNo()).or()
                .eq(SparePart::getSparePartName,sparePart.getSparePartName());
        if(this.count(lambdaQueryWrapper) > 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.SPARE_PART_LEGDER_EXISTS);
        }
    }

    @Override
    public void sparePartLegder(SparePart sparePart) {
        //1. 检查备件id、备件名称是否存在
        checkSparePartExist(sparePart);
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
}
