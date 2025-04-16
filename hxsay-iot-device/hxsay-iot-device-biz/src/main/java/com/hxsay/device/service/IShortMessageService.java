package com.hxsay.device.service;

import org.springframework.stereotype.Service;

public interface IShortMessageService {
    // 发送短信的逻辑
    void sendMessage(Long userId, String msg);
}
