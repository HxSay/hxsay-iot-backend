
package com.hxsay.device.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.dao.pojo.SparePartLoan;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
public interface ISparePartLoanService extends IService<SparePartLoan> {
    public void addSparePartLoan(SparePartLoan sparePartLoan);
    public void updateSparePartLoan(SparePartLoan sparePartLoan);
    public void deleteSparePartLoan(SparePartLoan sparePartLoan);
    public IPage<SparePartLoan> listSparePartLoan(IPage<SparePartLoan> page);
    public void submitApplication(SparePartLoan sparePartLoan);
}
