package com.hxsay.module.system.login.service;

import cn.dev33.satoken.util.SaResult;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.module.system.user.domain.entity.User;

public interface ILoginService{
    /**
     * 密码登录
     * @param phone
     * @param password
     * @return
     */
    SaResult doLogin(String phone, String password);

    /**
     * 判断当前会话是否已经登录，已经登录返回true，未登录返回false
     * @return
     */
    Boolean isLogin();

    void  doLogout();
    SaResult doLoginByPhone(String phone, String password);
}
