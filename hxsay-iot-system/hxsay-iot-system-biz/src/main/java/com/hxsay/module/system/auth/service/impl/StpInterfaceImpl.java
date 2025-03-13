package com.hxsay.module.system.auth.service.impl;

import cn.dev33.satoken.stp.StpInterface;
import com.hxsay.module.system.user.service.IUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StpInterfaceImpl implements StpInterface {
    
    @Autowired
    private IUserRoleService userRoleService;

    // 获取用户权限列表
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        Long userId = Long.parseLong(loginId.toString());
        return userRoleService.getPermissionsByUserId(userId);
    }

    // 获取用户角色列表
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        Long userId = Long.parseLong(loginId.toString());
        return userRoleService.getRolesByUserId(userId);
    }
}