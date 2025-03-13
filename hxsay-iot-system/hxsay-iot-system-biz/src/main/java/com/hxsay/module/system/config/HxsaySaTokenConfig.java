package com.hxsay.module.system.config;

import cn.dev33.satoken.config.SaTokenConfig;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HxsaySaTokenConfig extends SaTokenConfig {

    // 每次访问自动续签
    @Override
    public long getActivityTimeout() {
        return 60 * 30; // 30分钟无操作过期
    }
}