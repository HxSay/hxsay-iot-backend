package com.hxsay.module.system.auth.controller;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.hxsay.module.system.auth.dao.dto.LoginDTO;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import com.hxsay.module.system.auth.service.IAuthService;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private IAuthService authService;

    @Autowired
    private IUserServie userServie;

    @PostMapping("/login")
    @CrossOrigin
    public CommonResult<SaTokenInfo> login(@RequestBody LoginDTO dto) {
        authService.login(dto);
        return CommonResult.success(StpUtil.getTokenInfo());
    }

    @PostMapping("/register")
    public CommonResult<String> register(@RequestBody RegisterDTO dto) {
        // 1. 参数校验
        if (StringUtils.isEmpty(dto.getPhone()) || StringUtils.isEmpty(dto.getPassword())) {
            return CommonResult.error("用户名和密码不能为空");
        }

        //查询当前用户是否存在
        User existUser = userServie.findByUsername(dto.getPhone());
        if(existUser != null){
            return CommonResult.error("手机号已注册！");
        }

        // 2. 调用注册服务
        User user = authService.register(dto);
        if(user == null){
            return CommonResult.error("注册失败");
        }

        // 3. 返回注册成功信息
        return CommonResult.success("注册成功");
    }

    @PostMapping("/logout")
    public CommonResult<String> logout(Long loginId) {
        // 调用 Sa-Token 的注销登录方法
        StpUtil.logout(loginId);
        return CommonResult.success("注销登录成功");
    }

    @PostMapping("/kickout")
    public CommonResult<String> kickout(Long loginId) {
        // 调用 Sa-Token 的踢出方法
        authService.kickUser(loginId);
        return CommonResult.success("踢出成功");
    }

    @PostMapping("/replaced")
    public CommonResult<String> replaced(Long loginId) {
        // 调用 Sa-Token 的登录方法
        StpUtil.replaced(loginId,"PC");
        return CommonResult.success("登录成功");
    }

}