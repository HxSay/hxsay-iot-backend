package com.hxsay.module.system.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import com.hxsay.module.system.auth.service.PasswordUtil;
import com.hxsay.module.system.user.domain.dto.UserDto;
import com.hxsay.module.system.user.domain.entity.SystemUserRole;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.mapper.SystemUserRoleMapper;
import com.hxsay.module.system.user.mapper.UserMapper;
import com.hxsay.module.system.user.service.IUserRoleService;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static hxsay.iot.common.exception.enums.ErrorCodeConstants.USER_NOT_EXISTS;
import static hxsay.iot.common.exception.util.ServiceExceptionUtil.exception;

@Service
@Primary
public class UserRoleServiceImpl extends ServiceImpl<SystemUserRoleMapper, SystemUserRole> implements IUserRoleService {

    @Autowired
    private SystemUserRoleMapper systemUserRoleMapper;

    @Override
    public List<String> getPermissionsByUserId(Long userId) {
        return  systemUserRoleMapper.getPermissionsByUserId(userId);
    }

    @Override
    public List<String> getRolesByUserId(Long userId) {
        return systemUserRoleMapper.getRolesByUserId(userId);
    }
}
