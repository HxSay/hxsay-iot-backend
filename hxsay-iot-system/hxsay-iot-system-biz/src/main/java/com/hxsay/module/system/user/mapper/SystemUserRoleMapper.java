package com.hxsay.module.system.user.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.hxsay.module.system.user.domain.entity.SystemUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * <p>
 * 用户和角色关联表 Mapper 接口
 * </p>
 *
 * @author hxsay
 * @since 2024-06-18
 */
@Mapper
public interface SystemUserRoleMapper extends BaseMapper<SystemUserRole> {
    /**
     * 根据用户id查询关联关系
     * @param userId
     * @return
     */
    default List<SystemUserRole> selectListByUserId(Long userId){
        LambdaQueryWrapper<SystemUserRole> queryWrapper = new LambdaQueryWrapper<>();
        return selectList(queryWrapper);
    }

    /**
     * 根据用户id和角色id的列表来删除映射关系
     * @param userId
     * @param roleIds
     */
    default void deleteListByUserIdAndRoleIds(Long userId,List<Long> roleIds){
        LambdaQueryWrapper<SystemUserRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemUserRole::getUserId,userId);
        queryWrapper.in(SystemUserRole::getRoleId,roleIds);
    }

    /**
     * 根据userId删除关系
     * @param userId
     */
    default void deleteListByUserId(Long userId){
        delete(new LambdaQueryWrapper<SystemUserRole>().eq(SystemUserRole::getUserId,userId));
    }

    /**
     * 根据roleId删除关系
     * @param roleId
     */
    default void deleteListByRoleId(Long roleId){
        delete(new LambdaQueryWrapper<SystemUserRole>()
                .eq(SystemUserRole::getRoleId,roleId));
    }

    /**
     * 根据roleIds查询关系
     * @param roleIds
     * @return
     */
    default List<SystemUserRole> selectListByRoleIds(List<Long> roleIds){
        return selectList(new LambdaQueryWrapper<SystemUserRole>()
                .in(SystemUserRole::getRoleId,roleIds));
    }

    /**
     * 根据用户 ID 获取权限列表
     * @param userId 用户 ID
     * @return 权限列表
     */
    @Select("SELECT p.permission_name " +
            "FROM system_user_role sur " +
            "JOIN role_permission rp ON sur.id = rp.role_id " +
            "JOIN permission p ON rp.permission_id = p.id " +
            "WHERE sur.user_id = #{userId}")
    List<String> getPermissionsByUserId(@Param("userId") Long userId);

    /**
     * 根据用户 ID 获取角色列表
     * @param userId 用户 ID
     * @return 角色列表
     */
    @Select("SELECT r.role_name " +
            "FROM system_user_role sur " +
            "JOIN role r ON sur.role_id = r.id " +
            "WHERE sur.user_id = #{userId}")
    List<String> getRolesByUserId(@Param("userId") Long userId);

    @Select("SELECT r.type " +
            "FROM system_user_role sur " +
            "JOIN role r ON sur.role_id = r.id " +
            "WHERE sur.user_id = #{userId}")
    int getTypeByUserId(@Param("userId") Long userId);



}
