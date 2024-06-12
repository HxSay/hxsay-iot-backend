package com.hxsay.module.system.role.service;

import com.hxsay.module.system.role.role.dto.SystemRoleDto;
import com.hxsay.module.system.role.role.entity.SystemRole;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 角色信息表 服务类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-12
 */
public interface ISystemRoleService extends IService<SystemRole> {

    public Long createRole(SystemRoleDto dto);
}
