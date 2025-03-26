package com.hxsay.module.system.auth.service.impl;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.hxsay.module.system.auth.dao.dto.LoginDTO;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import com.hxsay.module.system.auth.service.IAuthService;
import com.hxsay.module.system.user.domain.dto.UserDto;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Objects;

@Service
public class AuthServiceImpl implements IAuthService {
    @Autowired
    IUserServie userServie;
    @Override
    public User register(RegisterDTO dto) {
        // 检查用户名是否已存在
        User existingUser = userServie.findByUsername(dto.getPhone());
        if (existingUser != null) {
            return null; // 用户名已存在，返回 null
        }

        // 创建新用户对象
        User user = new User();
        user.setUserName(dto.getPhone());
        // 使用 PasswordUtil 对密码进行加密
        user.setPassword(dto.getPassword());
//        user.setPassword(PasswordUtil.encode(dto.getPassword()));
        user.setStatus(1); // 假设 1 表示账号正常

        // 将用户信息保存到数据库
        userServie.createUser(HxBeanUtils.safeCopyBean(user, UserDto.class));

        return user;
    }

    @Override
    public SaTokenInfo login(LoginDTO loginDTO) {
        // 1. 参数校验
        if (StringUtils.isEmpty(loginDTO.getPhone()) || StringUtils.isEmpty(loginDTO.getPassword())) {
            throw new IllegalArgumentException("用户名密码不能为空");
        }

        // 2. 查询用户
        User user = userServie.findByUsername(loginDTO.getPhone());
//        if (user == null || !PasswordUtil.matches(loginDTO.getPassword(), user.getPassword())) {
//            throw new IllegalArgumentException("用户名或密码错误");
//        }

        if (user == null || !Objects.equals(loginDTO.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }

        // 3. 账号状态检查
        if (user.getStatus() == 0) {
            throw new IllegalArgumentException("账号已被禁用");
        }

        // 4. Sa-Token登录,设置 token 有效期为 1 天（单位：秒）

        StpUtil.login(user.getId(),60*60*24);

        // 5. 返回Token信息
        return StpUtil.getTokenInfo();
    }

    // 强制注销
    @Override
    public void kickUser(Long loginId) {
        StpUtil.kickout(loginId);
    }


}
