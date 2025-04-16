package com.hxsay.module.system.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import com.hxsay.module.system.auth.service.PasswordUtil;
import com.hxsay.module.system.dept.domain.entity.SystemDept;
import com.hxsay.module.system.dept.mapper.SystemDeptMapper;
import com.hxsay.module.system.post.domain.entity.SystemPost;
import com.hxsay.module.system.post.mapper.SystemPostMapper;
import com.hxsay.module.system.role.mapper.SystemRoleMapper;
import com.hxsay.module.system.user.domain.dto.UserDto;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.mapper.SystemUserRoleMapper;
import com.hxsay.module.system.user.mapper.UserMapper;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static hxsay.iot.common.exception.enums.ErrorCodeConstants.*;
import static hxsay.iot.common.exception.util.ServiceExceptionUtil.exception;

@Service
@Primary
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserServie {
    @Autowired
    UserMapper userMapper;
    @Autowired
    SystemPostMapper systemPostMapper;
    @Autowired
    SystemDeptMapper systemDeptMapper;

    @Autowired
    SystemUserRoleMapper systemUserRoleMapper;

    @Override
    public Long createUser(UserDto reqDto) {

        //todo 校验用户唯一性
        validateUserForCreateOrUpdate(reqDto);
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
        int isAdmin= systemUserRoleMapper.getTypeByUserId(user.getId());//type=0是管理岗，1是非管理岗
        // 更新用户
          if(isAdmin==0) {
              userMapper.updateById(user);
          }else{
              userMapper.setUserAvatarByUserId(user.getAvatar(),user.getId());
              userMapper.setUserNameByUserId(user.getUserName(),user.getId());
              userMapper.setUserNoteByUserId(user.getNote(),user.getId());
          }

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

/*
* 验证用户名是否唯一
* */
    public void validateUsernameUnique(String username, Long currentUserId) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUserName,username);// 用户名必须等于传入的参数
        if (currentUserId != null) {
            // 如果提供了 currentUserId，则排除这条记录
            queryWrapper.ne(User::getId, currentUserId);
        }
        int count = Math.toIntExact(userMapper.selectCount(queryWrapper)); // 执行查询并计算符合条件的记录数
        if (count > 0) {
            throw  exception(USER_USERNAME_EXISTS);
        }
    }
/*
* 验证手机号是否唯一
* */
    public void validatePhoneUnique(String phone, Long currentUserId) {

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getPhone,phone);// 手机号必须等于传入的参数
        if (currentUserId != null) {
            // 如果提供了 currentUserId，则排除这条记录
            queryWrapper.ne(User::getId, currentUserId);
        }
        int count = Math.toIntExact(userMapper.selectCount(queryWrapper)); // 执行查询并计算符合条件的记录数
        if (count > 0) {
            throw exception(USER_MOBILE_EXISTS);
        }
    }

    /**
     * 验证邮箱唯一性
     */
    public void validateEmailUnique(String email, Long currentUserId) {

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getEmail,email);// 邮箱必须等于传入的参数
        if (currentUserId != null) {
            // 如果提供了 currentUserId，则排除这条记录
            queryWrapper.ne(User::getId, currentUserId);
        }
        int count = Math.toIntExact(userMapper.selectCount(queryWrapper)); // 执行查询并计算符合条件的记录数
        if (count > 0) {
            throw exception(USER_EMAIL_EXISTS);
        }
    }
    /**
     * 校验部门处于开启状态
     */
    private void validateDepartmentStatus(Long departmentId) {
        if (departmentId == null) {
            throw exception(DEPT_NOT_FOUND );
        }
        SystemDept department = systemDeptMapper.selectById(departmentId);
        if (department == null ||department.getStatus()!=0) { //  status 字段为 "0" 表示开启状态
            throw exception(DEPT_NOT_ENABLE );
        }
    }

    /**
     * 校验岗位处于开启状态
     */
    private void validatePositionStatuses(String positionIdsStr) {
        String[] positionIdArr = positionIdsStr.split(",");
        for (String positionIdStr : positionIdArr) {
            Long positionId = Long.parseLong(positionIdStr.trim());
            validateSinglePositionStatus(positionId);
        }
    }

    /**
     * 校验单个岗位是否处于开启状态
     */
    private void validateSinglePositionStatus(Long positionId) {
        if (positionId == null) {
            throw exception(POST_NOT_FOUND);
        }
        SystemPost position = systemPostMapper.selectById(positionId);
        if (position == null || position.getStatus() != 0) { // 直接比较整数类型的状态值
            throw exception(POST_NOT_ENABLE);
        }
    }

/*
* 检验用户的唯一性
* */

    private void validateUserForCreateOrUpdate(User user) {
        // todo 校验用户的唯一性，具体校验如下
        // 校验用户存在
        validateUserExists(user.getId());
        // 校验用户名唯一
       validateUsernameUnique(user.getUserName(),user.getId());
        // 校验手机号唯一
        validatePhoneUnique(user.getPhone(), user.getId());
        // 校验邮箱唯一
         validateEmailUnique(user.getEmail(), user.getId());
        // 校验部门处于开启状态
        validateDepartmentStatus(user.getDeptId());
        // 校验岗位处于开启状态
        validatePositionStatuses(user.getPostIds());
    }

    @Override
    public IPage<User> getAllUsersByPage(Page<User> page) {
        return this.page(page);
    }

}
