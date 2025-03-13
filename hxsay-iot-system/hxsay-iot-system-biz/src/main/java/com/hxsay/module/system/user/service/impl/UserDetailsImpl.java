package com.hxsay.module.system.user.service.impl;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Service
public class UserDetailsImpl implements UserDetails {
    private Long id;
    private String username;
    private String password;
    List<GrantedAuthority> authorities = new ArrayList<>();

    private List<String> permissions; // 细粒度权限（perm:code）
    private boolean enabled;

    // 角色需以 ROLE_ 前缀开头（Spring Security 约定）
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return permissions.stream()
            .map(perm -> new SimpleGrantedAuthority(perm.startsWith("ROLE_") ?
                perm : "ROLE_" + perm)) // 兼容角色和权限
            .collect(Collectors.toList());
    }

    // 以下为 UserDetails 接口必填方法
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }

    public UserDetailsImpl loadUserById(long userId){
        //todo ts
        return new UserDetailsImpl(1L, "admin", "123456", null,List.of("ROLE_ADMIN", "perm:user:list"), true);
    }

    public UserDetails loadUserByUsername(String username) {
        //todo ts
        return new UserDetailsImpl(1L, "admin", "123456", null,List.of("ROLE_ADMIN", "perm:user:list"), true);
    }
}