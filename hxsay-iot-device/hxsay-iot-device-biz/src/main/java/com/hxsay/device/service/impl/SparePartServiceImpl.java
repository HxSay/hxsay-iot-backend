package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.dao.SparePart;
import com.hxsay.device.mapper.SparePartMapper;
import com.hxsay.device.service.ISparePartService;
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
}
