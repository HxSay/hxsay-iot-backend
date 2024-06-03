package com.hxsay.module.system.user.domain.entity;

import hxsay.iot.common.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Data
public class User extends BaseEntity {
  private long id;

  @Schema(description = "用户账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "hxsay")
  @NotBlank(message = "用户账号不能为空")
  @Pattern(regexp = "^[a-zA-Z0-9]{4,30}$", message = "用户账号由 数字、字母 组成")
  @Size(min = 4, max = 30, message = "用户账号长度为 4-30 个字符")
  private String userName;

  @Schema(description = "用户昵称", requiredMode = Schema.RequiredMode.REQUIRED, example = "浣熊")
  @Size(max = 30, message = "用户昵称长度不能超过30个字符")
  private String nickName;

  @Schema(description = "备注", example = "我是一个用户")
  private String note;

  @Schema(description = "部门ID", example = "我是一个用户")
  private long deptId;

  @Schema(description = "岗位编号数组", example = "1")
  private String postIds;

  @Schema(description = "用户邮箱", example = "hxsay@gmail.com")
  @Email(message = "邮箱格式不正确")
  @Size(max = 50, message = "邮箱长度不能超过 50 个字符")
  private String email;

  @Schema(description = "手机号码", example = "15601691300")
  private String phone;

  @Schema(description = "用户性别，参见 SexEnum 枚举类", example = "1")
  private long sex;

  @Schema(description = "用户头像", example = "https://www.iocoder.cn/xxx.png")
  private String avatar;

  @Schema(description = "密码", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
  @NotEmpty(message = "密码不能为空")
  @Size(min = 4, max = 16, message = "密码长度为 4-16 位")
  private String password;

  @Schema(description = "账号状态", example = "1")
  private Integer status;

  @Schema(description = "最后登录ip地址", example = "1")
  private String loginIp;

  @Schema(description = "最后登录时间", example = "1")
  private LocalDateTime loginDate;

}
