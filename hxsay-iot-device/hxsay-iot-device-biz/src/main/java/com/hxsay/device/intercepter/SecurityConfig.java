package com.hxsay.device.intercepter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authz -> authz
                // 放行 Swagger 相关端点
                .requestMatchers(
                    "/v3/api-docs",
                    "/v3/api-docs/**",
                    "/swagger-ui.html",
                    "/swagger-ui/**",
                    "/webjars/**",
                        "*"
                ).permitAll()
                // 其他端点按需配置（如认证后访问）
                .anyRequest().permitAll()
            )
            // 关闭 CSRF（Swagger UI 需要）
            .csrf(csrf -> csrf.disable())
            // 设置会话策略（无状态或有状态，按需选择）
            ;
        
        return http.build();
    }
}