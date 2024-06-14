package com.hxsay.module.system.post.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.post.domain.entity.SystemPost;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 * 岗位信息表 Mapper 接口
 * </p>
 *
 * @author hxsay
 * @since 2024-06-13
 */
public interface SystemPostMapper extends BaseMapper<SystemPost> {

    default List<SystemPost> getPostList(List<Long> ids,List<Long> statuses){
        LambdaQueryWrapper<SystemPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(SystemPost::getId,ids);
        queryWrapper.in(SystemPost::getStatus,statuses);
        return selectList(queryWrapper);
    }
}
