package com.hxsay.device.controller;

import com.hxsay.device.dao.pojo.SparePartLoan;
import com.hxsay.device.service.ISparePartLoanService;
import hxsay.iot.common.domain.entity.CommonResult;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2025-04-11
 */
@RestController
@RequestMapping("/sparePartLoan")
public class SparePartLoanController {

    @Resource
    ISparePartLoanService loanService;

    @PostMapping("/submitApplication")
    public CommonResult<String> submitApplication(SparePartLoan loanApplication) {
        loanService.submitApplication(loanApplication);
        return CommonResult.success("提交成功");
    }

    /**
     * 根据表单状态，拉取待审批列表
     */
    @GetMapping("/getApproveList")
    public CommonResult<List<SparePartLoan>> getApproveList(Long userId,Integer status) {
        List<SparePartLoan> approveList = loanService.getApproveList(userId,status);
        return CommonResult.success(approveList);
    }

    /**
     * 审批申请单
     */
    @PutMapping("/appove")
    public CommonResult<String> appove(Long loanId) {
        loanService.appove(loanId);
        return CommonResult.success("审批成功");
    }

    /**
     * 备件chuku
     */
    @PostMapping("/outStock")
    public CommonResult<String> outStock(Long loanId) {
        loanService.outStock(loanId);
        return CommonResult.success("审批成功");
    }

}
