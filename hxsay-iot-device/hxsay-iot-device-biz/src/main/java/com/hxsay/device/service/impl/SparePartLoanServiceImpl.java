
package com.hxsay.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.Constants.ApplicationStatus;
import com.hxsay.device.dao.pojo.SparePartLoan;
import com.hxsay.device.mapper.SparePartLoanMapper;
import com.hxsay.device.service.IShortMessageService;
import com.hxsay.device.service.ISparePartLoanService;
import com.hxsay.device.service.ISparePartStockService;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
public class SparePartLoanServiceImpl extends ServiceImpl<SparePartLoanMapper, SparePartLoan> implements ISparePartLoanService {

    @Resource
    IShortMessageService shortMessageService;
    @Autowired
    ISparePartStockService stockService;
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

    @Override
    public List<SparePartLoan> getApproveList(Long userId,Integer status) {
        if(status == null || (
                status != ApplicationStatus.PENDING_REVIEW.getCode() &&
                status != ApplicationStatus.REVIEWED.getCode() &&
                status != ApplicationStatus.RECEIVED.getCode()
                )){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.APPLICATION_STATUS_ERROR);
        }
        LambdaQueryWrapper<SparePartLoan> queryWrapper = new LambdaQueryWrapper<>();
        //todo ts这里要区分是审批人还是普通员工
        queryWrapper.eq(SparePartLoan::getApproverId,userId);
        queryWrapper.eq(SparePartLoan::getStatus,status);
        return this.list(queryWrapper);
    }

    @Override
    public void appove(Long loanId) {
        SparePartLoan sparePartLoan = this.getById(loanId);
        if(sparePartLoan == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.APPLICATION_NOT_FOUND);
        }
        if(sparePartLoan.getStatus() != ApplicationStatus.PENDING_REVIEW.getCode()){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.APPLICATION_STATUS_ERROR);
            //todo 给申请人发送信息
        }
        sparePartLoan.setStatus(ApplicationStatus.REVIEWED.getCode());
        updateSparePartLoan(sparePartLoan);
    }

    @Override
    public void outStock(Long loanId) {
        //1. 修改表单状态
        SparePartLoan sparePartLoan = this.getById(loanId);
        if(sparePartLoan == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.APPLICATION_NOT_FOUND);
        }
        if(sparePartLoan.getStatus() != ApplicationStatus.REVIEWED.getCode()){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.APPLICATION_STATUS_ERROR);
        }
        //2. 修改备件库存
        stockService.outStock( sparePartLoan.getSparePartNo(), sparePartLoan.getLoanQuantity());
        sparePartLoan.setStatus(ApplicationStatus.RECEIVED.getCode());
        //3. 完成出库
    }

}
