package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.dao.pojo.SparePartStock;
import com.hxsay.device.mapper.SparePartStockMapper;
import com.hxsay.device.service.ISparePartStockService;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
@Service
public class SparePartStockServiceImpl extends ServiceImpl<SparePartStockMapper, SparePartStock> implements ISparePartStockService {

    @Override
    public void outStock(Long sparePartNo, Integer outQuantity) {
        LambdaQueryWrapper<SparePartStock> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SparePartStock::getSparePartNo,sparePartNo);
        //检查备件是否存在
        if(count(queryWrapper) == 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.SPARE_PART_STOCK_NOT_EXIST);
        }
        //检查备件库存是否充足
        SparePartStock sparePartStock = getOne(queryWrapper);
        if(sparePartStock.getStockQuantity() < outQuantity){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.SPARE_PART_STOCK_NOT_ENOUGH);
        }
        //更新备件库存
        sparePartStock.setStockQuantity(sparePartStock.getStockQuantity() - outQuantity);
        //更新备件库存
        updateById(sparePartStock);
    }
}
