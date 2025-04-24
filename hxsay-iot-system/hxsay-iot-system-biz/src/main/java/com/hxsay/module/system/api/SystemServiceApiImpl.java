package com.hxsay.module.system.api;

import api.system.SystemServiceApi;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.domain.user.entity.User;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SystemServiceApiImpl implements SystemServiceApi {
    @Autowired
    IUserServie userServie;
    @Override
    public String feignTest() {
        return "feignTest";
    }

    @Override
    public User selectUserById(Long userId) {
        return userServie.getUser(userId);
    }

    @Override
    public void checkUserExist(Long userId) {
        if(userServie.selectUserById(userId) == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.USER_NOT_EXISTS);
        }
    }

}
