package com.hxsay.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.dao.SparePart;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
public interface ISparePartService extends IService<SparePart> {
    public void addSparePart(SparePart sparePart);
    public void updateSparePart(SparePart sparePart);
    public void deleteSparePart(SparePart sparePart);
    public IPage<SparePart> listSparePart(IPage<SparePart> page);
}
