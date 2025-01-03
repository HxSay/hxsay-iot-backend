package com.hxsay.module.system.login.controller;

import cn.dev33.satoken.util.SaResult;
import com.hxsay.module.system.login.service.ILoginService;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/system")
public class LoginController {

    ILoginService loginService;

    @GetMapping("/login")
    public CommonResult<SaResult> login(String phone, String password) {
        SaResult saResult = loginService.doLogin(phone, password);
        return CommonResult.success(saResult);
    }

    @GetMapping("/logout")
    public CommonResult<String> logout() {
        loginService.doLogout();
        return CommonResult.success("success");
    }

}
