
package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.dao.pojo.SparePartLoan;
import com.hxsay.device.mapper.SparePartLoanMapper;
import com.hxsay.device.service.ISparePartLoanService;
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
public class SparePartLoanServiceImpl extends ServiceImpl<SparePartLoanMapper, SparePartLoan> implements ISparePartLoanService {

    @Override
    public void addSparePartLoan(SparePartLoan sparePartLoan) {
        this.save(sparePartLoan);
    }

    @Override
    public void updateSparePartLoan(SparePartLoan sparePartLoan) {
        this.updateById(sparePartLoan);
    }

    @Override
    public void deleteSparePartLoan(SparePartLoan sparePartLoan) {
        this.removeById(sparePartLoan);
    }

    @Override
    public IPage<SparePartLoan> listSparePartLoan(IPage<SparePartLoan> page) {
        IPage<SparePartLoan> sparePartLoanIPage = this.page(page, null);
        return sparePartLoanIPage;
    }
}
