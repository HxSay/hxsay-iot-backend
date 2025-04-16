package com.hxsay.module.system.auth.service;

import cn.dev33.satoken.stp.SaTokenInfo;
import com.hxsay.module.system.auth.dao.dto.LoginDTO;
import com.hxsay.module.system.auth.dao.dto.RegisterDTO;
import hxsay.iot.common.domain.user.entity.User;

public interface IAuthService {
    /**
     * 用户注册
     * @param dto
     * @return
     */
    User register(RegisterDTO dto);
    SaTokenInfo login(LoginDTO loginDTO);

    /**
     * 强制注销
     * @param loginId
     */
    // 强制注销
    void kickUser(Long loginId);
}
