package com.hxsay.module.system.user.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.mapper.UserMapper;
import com.hxsay.module.system.user.service.impl.IUserServie;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserServie {

}
