package com.hxsay.module.system.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import hxsay.iot.common.domain.user.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {

}
