package com.hxsay.module.system.user.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.user.domain.entity.SystemUserPost;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 用户岗位表 Mapper 接口
 * </p>
 *
 * @author hxsay
 * @since 2024-06-13
 */
@Mapper
public interface SystemUserPostMapper extends BaseMapper<SystemUserPost> {

    /**
     * 根据用户id和岗位id删除记录
     * @param userId
     * @param postIds
     */
    default void deleteByUserIdAndPostIds(Long userId, List<Long> postIds){
        LambdaQueryWrapper<SystemUserPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemUserPost::getUserId,userId);
        queryWrapper.in(SystemUserPost::getPostId,postIds);
        delete(queryWrapper);
    }

    /**
     * 根据职位id查询和user的映射关系
     * @param postIds
     * @return
     */
    default List<SystemUserPost> selectListByPostIds(List<Long> postIds){
        LambdaQueryWrapper<SystemUserPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(SystemUserPost::getPostId,postIds);
        return selectList(queryWrapper);
    }

    /**
     * 根据用户id删除其所有的关联关系
     * @param userId
     */
    default void deleteByUserId(Long userId){
        LambdaQueryWrapper<SystemUserPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemUserPost::getUserId,userId);
        delete(queryWrapper);
    }

    /**
     * 根据用户id查询关联关系
     * @param userId
     * @return
     */
    default List<SystemUserPost> selectListByUserId(Long userId){
        LambdaQueryWrapper<SystemUserPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(SystemUserPost::getUserId,userId);
        return selectList(queryWrapper);
    }
}
