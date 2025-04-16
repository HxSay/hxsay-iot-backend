package com.hxsay.device.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.dao.pojo.SparePartStock;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
public interface ISparePartStockService extends IService<SparePartStock> {
    /**
     * 出库一定数量的备件
     */
    void outStock(Long stockId, Integer outQuantity);
}
