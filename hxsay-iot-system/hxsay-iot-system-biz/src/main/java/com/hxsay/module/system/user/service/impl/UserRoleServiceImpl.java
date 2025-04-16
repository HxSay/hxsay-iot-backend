package com.hxsay.module.system.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.role.mapper.SystemRoleMapper;
import com.hxsay.module.system.role.role.entity.SystemRole;
import hxsay.iot.common.domain.user.entity.SystemUserRole;
import com.hxsay.module.system.user.mapper.SystemUserRoleMapper;
import com.hxsay.module.system.user.service.IUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

import static hxsay.iot.common.exception.util.ServiceExceptionUtil.exception;

@Service
@Primary
public class UserRoleServiceImpl extends ServiceImpl<SystemUserRoleMapper, SystemUserRole> implements IUserRoleService {

    @Autowired
    SystemRoleMapper roleMapper;
    @Autowired
    private SystemUserRoleMapper systemUserRoleMapper;

    @Override
    public List<String> getPermissionsByUserId(Long userId) {
        //查询用户角色关联关系
        LambdaQueryWrapper<SystemUserRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemUserRole::getUserId,userId);
        queryWrapper.select(SystemUserRole::getRoleId);
        List<Long> roleIds = systemUserRoleMapper.selectList(queryWrapper).stream().map(SystemUserRole::getRoleId).toList();
        if (roleIds.isEmpty()){
            return null;
        }
        //查询权限
        LambdaQueryWrapper<SystemRole> roleQueryWrapper = new LambdaQueryWrapper<>();
        roleQueryWrapper.in(SystemRole::getId,roleIds);
        return roleMapper.selectList(roleQueryWrapper).stream().map(SystemRole::getPermission).toList();
    }

    @Override
    public List<String> getRolesByUserId(Long userId) {
        return systemUserRoleMapper.getRolesByUserId(userId);
    }
}
