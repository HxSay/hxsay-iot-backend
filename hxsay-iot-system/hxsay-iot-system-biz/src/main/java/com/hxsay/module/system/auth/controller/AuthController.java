package com.hxsay.module.system.auth.controller;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.hxsay.module.system.auth.dao.dto.LoginDTO;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import com.hxsay.module.system.auth.service.IAuthService;
import com.hxsay.module.system.auth.service.PasswordUtil;
import com.hxsay.module.system.user.domain.entity.User;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private IAuthService authService;

    @PostMapping("/login")
    public CommonResult<SaTokenInfo> login(@RequestBody LoginDTO dto) {
        authService.login(dto);
        return CommonResult.success(StpUtil.getTokenInfo());
    }

    @PostMapping("/register")
    public CommonResult<String> register(@RequestBody RegisterDTO dto) {
        // 1. 参数校验
        if (StringUtils.isEmpty(dto.getUsername()) || StringUtils.isEmpty(dto.getPassword())) {
            return CommonResult.error("用户名和密码不能为空");
        }

        // 2. 调用注册服务
        User user = authService.register(dto);
        if (user == null) {
            return CommonResult.fail("用户名已存在");
        }

        // 3. 返回注册成功信息
        return CommonResult.success("注册成功");
    }
}