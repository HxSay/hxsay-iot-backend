package com.hxsay.module.system.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import com.hxsay.module.system.user.domain.dto.UserDto;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.domain.vo.UserVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;


public interface IUserServie extends IService<User> {

    public Long createUser(@Validated UserDto reqDto);

    @Transactional(rollbackFor = Exception.class)
    void deleteUser(@Param("id") Long id);
    void updateUser(@RequestBody UserDto reqDto);
    User getUser(Long id);
    User findByUsername(String userName);

    User findByPhone(String phoneNumber);

    // 新增的注册方法
    User register(RegisterDTO dto);

    IPage<User> getAllUsersByPage(Page<User> page);
}
