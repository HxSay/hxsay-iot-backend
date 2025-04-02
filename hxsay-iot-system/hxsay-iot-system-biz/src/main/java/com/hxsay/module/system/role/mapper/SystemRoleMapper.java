package com.hxsay.module.system.role.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.role.role.entity.SystemRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 角色信息表 Mapper 接口
 * </p>
 *
 * @author hxsay
 * @since 2024-06-12
 */
@Mapper
public interface SystemRoleMapper extends BaseMapper<SystemRole> {
    default SystemRole selectByName(String name){
        LambdaQueryWrapper<SystemRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemRole::getName,name);
        return selectOne(queryWrapper);
    }

    default SystemRole selectByCode(String code){
        LambdaQueryWrapper<SystemRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemRole::getPermission,code);
        return selectOne(queryWrapper);
    }
}
