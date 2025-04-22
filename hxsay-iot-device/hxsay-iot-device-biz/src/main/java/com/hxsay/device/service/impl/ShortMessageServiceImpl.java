package com.hxsay.device.service.impl;

import api.system.SystemServiceApi;
import com.hxsay.device.service.IShortMessageService;
import hxsay.iot.common.domain.user.entity.User;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShortMessageServiceImpl implements IShortMessageService {

    @Resource
    SystemServiceApi systemServiceApi;
    // 发送短信的逻辑
    @Override
    public void sendMessage(Long userId, String msg) {
        // 1.使用UserService查询出User
        User user = systemServiceApi.selectUserById(userId);
        // 2.从User中获取phoneNumber
        String phoneNumber = user.getPhone();
        // 3. 发送短信，这里需要调用腾讯云、阿里云这种三方服务
    }
}
