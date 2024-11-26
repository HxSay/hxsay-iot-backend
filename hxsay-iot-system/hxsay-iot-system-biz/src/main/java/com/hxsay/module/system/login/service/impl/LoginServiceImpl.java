package com.hxsay.module.system.login.service.impl;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import com.hxsay.module.system.login.service.ILoginService;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.enums.GlobalErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Slf4j
@Service
public class  LoginServiceImpl implements ILoginService {

    @Resource
    StpUtil stpUtil;

    @Resource
    IUserServie userServie;

    @Override
    public SaResult doLogin(String phone, String password) {
        if(phone == null || password == null){
            log.error("phone or password is null");
            throw ServiceExceptionUtil.exception(GlobalErrorCodeConstants.BAD_REQUEST);
        }
        //检查用户名，密码是否正确
        User user = userServie.getUserByPhone(phone);
        if (user == null) {
            log.error("user is null");
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.AUTH_MOBILE_NOT_EXISTS);
        }
        if(checkPassword(password,user)){
            StpUtil.login(phone); // 登录
            SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
            return SaResult.data(tokenInfo);
        }else{
            log.error("check password error");
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.AUTH_LOGIN_BAD_CREDENTIALS);
        }
    }

    @Override
    public Boolean isLogin() {
        return StpUtil.isLogin();
    }

    @Override
    public void doLogout() {
        StpUtil.logout();
    }

    @Override
    public SaResult doLoginByPhone(String phone, String password) {
        //todo 基于验证码的登录
        return null;
    }


    boolean checkPassword(String password,User user) {
        //todo 增加进一步校验
        return password.equals(user.getPassword());
    }
}
