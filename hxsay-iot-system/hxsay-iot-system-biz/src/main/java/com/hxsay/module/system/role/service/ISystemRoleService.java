package com.hxsay.module.system.role.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hxsay.module.system.role.role.dto.SystemRoleDto;
import com.hxsay.module.system.role.role.entity.SystemRole;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.module.system.role.role.vo.SystemRoleVo;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.transaction.annotation.Transactional;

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

    void updateRole(SystemRoleDto reqVO);

    SystemRoleVo getRole(Long id);

    @Transactional(rollbackFor = Exception.class)
    void deleteRole(Long id);

    IPage<SystemRole> getRoleList(IPage<SystemRole> page);
}
