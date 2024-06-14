package com.hxsay.module.system.post.service;

import com.hxsay.module.system.post.domain.dto.PostReqDto;
import com.hxsay.module.system.post.domain.dto.SystemPostDto;
import com.hxsay.module.system.post.domain.entity.SystemPost;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 岗位信息表 服务类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-13
 */
public interface ISystemPostService extends IService<SystemPost> {
    public Long createPost(SystemPostDto dto);
    public void updatePost(SystemPostDto dto);
    public void deletePost(Long id);
    public List<SystemPost> getPostList(List<Long> ids,List<Long> statuses);
    public SystemPost getPost(Long id);
}
