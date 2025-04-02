package com.hxsay.module.system.intercepter;

import com.hxsay.module.system.user.service.impl.UserDetailsImpl;
import jakarta.servlet.Filter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(
    prePostEnabled = true,  // 开启 @PreAuthorize 等注解
    securedEnabled = true  // 开启 @Secured 注解
)
public class SecurityConfig {

    private final JwtTokenProvider tokenProvider;
    private final UserDetailsImpl userDetailsService;

    public SecurityConfig(JwtTokenProvider tokenProvider,
                          UserDetailsImpl userDetailsService) {
        this.tokenProvider = tokenProvider;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 禁用 CSRF（前后端分离场景）
            .csrf(csrf -> csrf.disable())
            // 自定义认证入口
            .formLogin(form -> form
                .loginProcessingUrl("/api/auth/login") // 自定义登录接口
                .usernameParameter("username")
                .passwordParameter("password")
                .successHandler(jwtAuthenticationSuccessHandler())
                .failureHandler(authenticationFailureHandler())
            )
            // JWT 认证过滤器
            .addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class)
            // 权限控制
            .authorizeHttpRequests(authz -> authz
                // 公共接口
                .requestMatchers(HttpMethod.GET, "/api/public/").permitAll()
                // 登录接口
                .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                // 管理端接口（需 ADMIN 角色）
                .requestMatchers("/admin/").hasRole("ADMIN")
                // 资源接口（细粒度权限）
                .requestMatchers(HttpMethod.POST, "/api/order").hasAuthority("order:create")
                // 其他接口需认证
                .anyRequest().permitAll()
            )
            // 异常处理
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(unauthorizedHandler())
                .accessDeniedHandler(forbiddenHandler())
            );
        return http.build();
    }

    // 自定义 JWT 过滤器
    @Bean
    public Filter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter(tokenProvider, userDetailsService);
    }

    // 登录成功处理器
    @Bean
    public AuthenticationSuccessHandler jwtAuthenticationSuccessHandler() {
        return (request, response, authentication) -> {
            String token = tokenProvider.generateToken(authentication);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.getWriter().write("{\"code\":200,\"token\":\"" + token + "\"}");
        };
    }

    // 认证失败处理
    @Bean
    public AuthenticationEntryPoint unauthorizedHandler() {
        return (request, response, authException) -> {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.getWriter().write("{\"code\":401,\"msg\":\"" +
                    authException.getMessage() + "\"}");
        };
    }

    // 授权失败处理
    @Bean
    public AccessDeniedHandler forbiddenHandler() {
        return (request, response, accessDeniedException) -> {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("{\"code\":403,\"msg\":\"权限不足\"}");
        };
    }

    // 登录失败处理
    @Bean
    public AuthenticationFailureHandler authenticationFailureHandler() {
        return (request, response, exception) -> {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            try {
                response.getWriter().write("{\"code\":401,\"msg\":\"登录失败: " + exception.getMessage() + "\"}");
            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }
}