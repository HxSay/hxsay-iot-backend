package com.hxsay.module.system.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import com.hxsay.module.system.auth.service.PasswordUtil;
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
    public void updateUser(UserDto reqDto) {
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

    @Override
    public User findByUsername(String userName) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUserName,userName);
        if(userMapper.selectOne(queryWrapper) != null){
            return userMapper.selectOne(queryWrapper);
        }
        return null;
    }

    @Override
    public User findByPhone(String phoneNumber) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getPhone,phoneNumber);
        if(userMapper.selectOne(queryWrapper) != null){
            return userMapper.selectOne(queryWrapper);
        }
        return null;
    }

    @Override
    public User register(RegisterDTO dto) {
        // 检查用户名是否已存在
        User existingUser = findByUsername(dto.getPhone());
        if (existingUser != null) {
            return null; // 用户名已存在，返回 null
        }

        // 创建新用户对象
        User user = new User();
        user.setUserName(dto.getPhone());
        // 使用 PasswordUtil 对密码进行加密
        user.setPassword(PasswordUtil.encode(dto.getPassword()));
        user.setStatus(1); // 假设 1 表示账号正常

        // 将用户信息保存到数据库
        userMapper.insert(user);

        return user;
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

    @Override
    public IPage<User> getAllUsersByPage(Page<User> page) {
        return this.page(page);
    }

}
