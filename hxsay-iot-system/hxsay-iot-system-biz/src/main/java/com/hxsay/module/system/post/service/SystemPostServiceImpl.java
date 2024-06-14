package com.hxsay.module.system.post.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.post.domain.dto.PostReqDto;
import com.hxsay.module.system.post.domain.dto.SystemPostDto;
import com.hxsay.module.system.post.domain.entity.SystemPost;
import com.hxsay.module.system.post.mapper.SystemPostMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static hxsay.iot.common.exception.util.ServiceExceptionUtil.exception;

/**
 * <p>
 * 岗位信息表 服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-13
 */
@Service
public class SystemPostServiceImpl extends ServiceImpl<SystemPostMapper, SystemPost> implements ISystemPostService {

    @Autowired
    SystemPostMapper postMapper;

    @Override
    public Long createPost(SystemPostDto dto) {
        //校验岗位名字、岗位编码唯一性
        validPostNameUnique(null,dto.getName());
        validPostCodeUnique(null,dto.getName());
        //插入岗位
        SystemPost systemPost = HxBeanUtils.safeCopyBean(dto, SystemPost.class);
        postMapper.insert(systemPost);
        return systemPost.getId();
    }

    @Override
    public void updatePost(SystemPostDto dto) {
        //校验岗位名字、岗位编码唯一性
        validPostNameUnique(null,dto.getName());
        validPostCodeUnique(null,dto.getName());
        //更新岗位
        SystemPost systemPost = HxBeanUtils.safeCopyBean(dto, SystemPost.class);
        postMapper.updateById(systemPost);
    }

    @Override
    public void deletePost(Long id) {
        //校验post是否存在
        validPostExists(id);
        //删除岗位
        postMapper.deleteById(id);
    }

    @Override
    public List<SystemPost> getPostList(List<Long> ids, List<Long> statuses) {
        return postMapper.getPostList(ids,statuses);
    }


    @Override
    public SystemPost getPost(Long id) {
        return postMapper.selectById(id);
    }

    private void validPostNameUnique(Long id,String name){
        LambdaQueryWrapper<SystemPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemPost::getName,name);
        SystemPost post = postMapper.selectOne(queryWrapper);
        if(post == null){
            return;
        }
        if(id == null){
            throw exception(ErrorCodeConstants.POST_NAME_DUPLICATE);
        }
        if(!id.equals(post.getId())){
            throw exception(ErrorCodeConstants.POST_NAME_DUPLICATE);
        }
    }

    private void validPostCodeUnique(Long id,String code){
        LambdaQueryWrapper<SystemPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemPost::getCode,code);
        SystemPost post = postMapper.selectOne(queryWrapper);
        if(post == null){
            return;
        }
        if(id == null){
            throw exception(ErrorCodeConstants.POST_NAME_DUPLICATE);
        }
        if(!id.equals(post.getId())){
            throw exception(ErrorCodeConstants.POST_NAME_DUPLICATE);
        }
    }

    private void validPostExists(Long id){
        if(id == null){
            return;
        }
        if(null == postMapper.selectById(id)){
            throw exception(ErrorCodeConstants.POST_NOT_FOUND);
        }
    }
}
