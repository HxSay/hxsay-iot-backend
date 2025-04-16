package com.hxsay.module.system.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxsay.module.system.user.domain.dto.UserDto;
import com.hxsay.module.system.user.domain.entity.User;
import com.hxsay.module.system.user.domain.vo.UserVo;
import com.hxsay.module.system.user.service.IUserServie;
import hxsay.iot.common.domain.entity.CommonResult;
import hxsay.iot.common.exception.domain.ErrorCode;
import hxsay.iot.common.exception.enums.GlobalErrorCodeConstants;
import hxsay.iot.common.utils.HxBeanUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import static hxsay.iot.common.domain.entity.CommonResult.error;
import static hxsay.iot.common.domain.entity.CommonResult.success;

@Tag(name = "系统模块 - 用户管理")
@RestController
@RequestMapping("/system/user")
@Validated
@Slf4j
public class UserController {
    private Logger logger = LoggerFactory.getLogger(UserController.class);
    @Autowired
    IUserServie userServie;

    @PostMapping("/create")
    @Operation(summary = "新增用户")
    public CommonResult<Long> createUser(@Valid @RequestBody UserDto reqDto) {
        try {
            Long id = userServie.createUser(reqDto);
            return success(id);
        }catch (Exception e){
            logger.error(e.getMessage());
            return error(GlobalErrorCodeConstants.NOT_IMPLEMENTED.getCode(),e.getMessage());
        }
    }

    @DeleteMapping("/delete")
    @Operation(summary = "单个-删除用户")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<Long> deleteUser(@RequestParam("id") Long id) {
        try {
            userServie.deleteUser(id);
            return success(id);
        }catch (Exception e){
            logger.error(e.getMessage());
            return error(GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @PutMapping("update")
    @Operation(summary = "修改用户")
    public CommonResult<Boolean> updateUser(@Valid @RequestBody UserDto reqDto) {
        try {
            userServie.updateUser(reqDto);
            return success(true);
        }catch (Exception e){
            logger.error(e.getMessage());
            return error(GlobalErrorCodeConstants.INTERNAL_SERVER_ERROR.getCode(),e.getMessage());
        }
    }

    @GetMapping("/get")
    @Operation(summary = "获得用户详情")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<UserVo> getUser(@RequestParam("id") Long id) {
            User user = userServie.getUser(id);

            //todo  获得部门数据
            return CommonResult.success(HxBeanUtils.safeCopyBean(user,UserVo.class));

    }

    @GetMapping("/list")
    public CommonResult<IPage<User>> getAllUsersByPage(
            @RequestParam("pageSize") Integer pageSize,
            @RequestParam("size")  Integer size
    ) {
        Page<User> page = new Page<>(pageSize, size);
        return CommonResult.success(userServie.getAllUsersByPage(page));
    }
}
