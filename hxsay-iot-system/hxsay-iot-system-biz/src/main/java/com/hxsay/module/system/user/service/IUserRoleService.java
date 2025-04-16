package com.hxsay.module.system.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import hxsay.iot.common.domain.user.entity.SystemUserRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface IUserRoleService extends IService<SystemUserRole> {
    List<String> getPermissionsByUserId(Long userId);
    List<String> getRolesByUserId(Long userId);
}
