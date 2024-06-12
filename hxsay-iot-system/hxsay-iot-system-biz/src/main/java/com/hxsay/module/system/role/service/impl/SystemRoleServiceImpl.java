package com.hxsay.module.system.role.service.impl;

import com.hxsay.module.system.role.role.dto.SystemRoleDto;
import com.hxsay.module.system.role.role.entity.SystemRole;
import com.hxsay.module.system.role.mapper.SystemRoleMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.role.service.ISystemRoleService;
import hxsay.iot.common.domain.enums.CommonStatusEnum;
import hxsay.iot.common.domain.enums.DataScopeEnum;
import hxsay.iot.common.domain.enums.RoleCodeEnum;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import static hxsay.iot.common.exception.enums.ErrorCodeConstants.*;
import static hxsay.iot.common.exception.util.ServiceExceptionUtil.exception;

/**
 * <p>
 * 角色信息表 服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-12
 */
@Service
public class SystemRoleServiceImpl extends ServiceImpl<SystemRoleMapper, SystemRole> implements ISystemRoleService {

    @Autowired
    SystemRoleMapper roleMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createRole(SystemRoleDto dto) {
        //校验角色是否重复
        validateRoleDuplicate(dto.getName(),dto.getCode());
        //插入角色到数据库
        SystemRole systemRole = HxBeanUtils.safeCopyBean(dto, SystemRole.class);
        systemRole.setStatus(CommonStatusEnum.ENABLE.getStatus());
        systemRole.setDataScope(DataScopeEnum.ALL.getScope()); //默认设置为所有权限
        roleMapper.insert(systemRole);
        //返回角色id
        return systemRole.getId();
    }

    void validateRoleDuplicate(String name, String code) {
        // 0. 超级管理员，不允许创建
        if (RoleCodeEnum.isSuperAdmin(code)) {
            throw exception(ROLE_ADMIN_CODE_ERROR, code);
        }
        // 1. 该 name 名字被其它角色所使用
        SystemRole role = roleMapper.selectByName(name);
        if (role != null) {
            throw exception(ROLE_NAME_DUPLICATE, name);
        }
        // 2. 是否存在相同编码的角色
        if (!StringUtils.hasText(code)) {
            return;
        }
        // 该 code 编码被其它角色所使用
        role = roleMapper.selectByCode(code);
        if (role != null) {
            throw exception(ROLE_CODE_DUPLICATE, code);
        }
    }
}
