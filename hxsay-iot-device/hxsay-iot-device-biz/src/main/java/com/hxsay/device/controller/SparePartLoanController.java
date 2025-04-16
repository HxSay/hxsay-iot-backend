package com.hxsay.device.controller;

import com.hxsay.device.dao.pojo.SparePartLoan;
import com.hxsay.device.service.ISparePartLoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

    @Autowired
    ISparePartLoanService loanService;

    @PostMapping("/submitApplication")
    public String submitApplication(SparePartLoan loanApplication) {
        return "test";
    }
}
