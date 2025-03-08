package com.hxsay.module.system.auth.controller;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.hxsay.module.system.auth.dao.dto.LoginDTO;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import com.hxsay.module.system.auth.service.PasswordUtil;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private IUserServie userService;

    @PostMapping("/login")
    public CommonResult<SaTokenInfo> login(@RequestBody LoginDTO dto) {
        // 1. 参数校验
        if (StringUtils.isEmpty(dto.getUsername()) || StringUtils.isEmpty(dto.getPassword())) {
            return CommonResult.error("用户名密码不能为空");
        }

        // 2. 查询用户
        User user = userService.findByUsername(dto.getUsername());
        if (user == null || !PasswordUtil.matches(dto.getPassword(), user.getPassword())) {
            return CommonResult.fail("用户名或密码错误");
        }

        // 3. 账号状态检查
        if (user.getStatus() == 0) {
            return CommonResult.fail("账号已被禁用");
        }

        // 4. Sa-Token登录
        StpUtil.login(user.getId());

        // 5. 返回Token信息
        return CommonResult.success(StpUtil.getTokenInfo());
    }

    @PostMapping("/register")
    public CommonResult<String> register(@RequestBody RegisterDTO dto) {
        // 1. 参数校验
        if (StringUtils.isEmpty(dto.getUsername()) || StringUtils.isEmpty(dto.getPassword())) {
            return CommonResult.error("用户名和密码不能为空");
        }

        // 2. 调用注册服务
        User user = userService.register(dto);
        if (user == null) {
            return CommonResult.fail("用户名已存在");
        }

        // 3. 返回注册成功信息
        return CommonResult.success("注册成功");
    }
}