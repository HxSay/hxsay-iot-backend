package com.hxsay.module.system.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hxsay.module.system.user.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    @Update("UPDATE user set user_name=#{userName} where id=#{userId}")
    void setUserNameByUserId(@Param("userName") String userName,@Param("userId") Long userId);

    @Update("UPDATE user set avatar=#{avatar} where id=#{userId}")
    void setUserAvatarByUserId(@Param("avatar") String avatar,@Param("userId") Long userId);


    @Update("UPDATE user set note=#{note} where id=#{userId}")
    void setUserNoteByUserId(@Param("avatar") String Note,@Param("userId") Long userId);
}
