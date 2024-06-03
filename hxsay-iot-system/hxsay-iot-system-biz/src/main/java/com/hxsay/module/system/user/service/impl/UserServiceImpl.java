package com.hxsay.module.system.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.user.domain.dto.UserDto;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.mapper.UserMapper;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

import static hxsay.iot.common.exception.enums.ErrorCodeConstants.USER_NOT_EXISTS;
import static hxsay.iot.common.exception.util.ServiceExceptionUtil.exception;

@Service
@Primary
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserServie {
    @Autowired
    UserMapper userMapper;

    @Override
    public Long createUser(UserDto reqDto) {

        //todo 校验用户唯一性

        //todo 插入用户
        User user = HxBeanUtils.safeCopyBean(reqDto, User.class);
        userMapper.insert(user);

        //todo 插入用户对应部门

        //todo 插入用户岗位

        return user.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(Long id) {
        // 校验用户存在
        validateUserExists(id);
        // 删除用户
        userMapper.deleteById(id);
        // todo 删除用户关联数据
        // todo 删除用户岗位
    }

    @Override
    public void updateUser(UserDetails reqDto) {
        // 校验正确性
        User user = HxBeanUtils.safeCopyBean(reqDto,User.class);
        validateUserForCreateOrUpdate(user);
        // 更新用户
        userMapper.updateById(user);
        // todo 更新岗位
    }

    @Override
    public User getUser(Long id) {
        return userMapper.selectById(id);
    }

    void validateUserExists(Long id) {
        if (id == null) {
            return;
        }
        User user = userMapper.selectById(id);
        if (user == null) {
            throw exception(USER_NOT_EXISTS);
        }
    }

    private void validateUserForCreateOrUpdate(User user) {
        // todo 校验用户的唯一性，具体校验如下
        // 校验用户存在
        // 校验用户名唯一
        // 校验手机号唯一
        // 校验邮箱唯一
        // 校验部门处于开启状态
        // 校验岗位处于开启状态
    }
}
