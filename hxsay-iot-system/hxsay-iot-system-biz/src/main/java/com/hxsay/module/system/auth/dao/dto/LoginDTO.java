package com.hxsay.module.system.auth.dao.dto;


// 导入 Lombok 注解，用于自动生成 getter、setter、toString 等方法
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDTO {
    // 使用 @NotBlank 注解确保用户名不为空且长度大于 0
    @NotBlank(message = "用户名不能为空")
    private String username;

    // 使用 @NotBlank 注解确保密码不为空且长度大于 0
    @NotBlank(message = "密码不能为空")
    private String password;
}