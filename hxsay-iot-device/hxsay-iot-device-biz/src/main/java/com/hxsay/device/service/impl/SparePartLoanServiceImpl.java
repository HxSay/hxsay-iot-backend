
package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.Constants.ApplicationStatus;
import com.hxsay.device.dao.pojo.SparePartLoan;
import com.hxsay.device.mapper.SparePartLoanMapper;
import com.hxsay.device.service.IShortMessageService;
import com.hxsay.device.service.ISparePartLoanService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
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

    @Resource
    IShortMessageService shortMessageService;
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

    @Override
    public void submitApplication(SparePartLoan sparePartLoan) {
        //0.校验申请单
        //1.更改状态为待审核
        sparePartLoan.setStatus(ApplicationStatus.PENDING_REVIEW.getCode());
        //2.申请单落库
        addSparePartLoan(sparePartLoan);
        //3.向审批人推送审批消息
        String msg = "备件出库审批单已发起，请审核！";
        shortMessageService.sendMessage(sparePartLoan.getApproverId(),msg);
    }
}
