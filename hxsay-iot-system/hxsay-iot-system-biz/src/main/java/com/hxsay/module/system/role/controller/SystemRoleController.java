package com.hxsay.module.system.role.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxsay.module.system.role.role.dto.SystemRoleDto;
import com.hxsay.module.system.role.role.entity.SystemRole;
import com.hxsay.module.system.role.role.vo.SystemRoleVo;
import com.hxsay.module.system.role.service.ISystemRoleService;
import hxsay.iot.common.domain.entity.CommonResult;
import hxsay.iot.common.utils.HxBeanUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static hxsay.iot.common.domain.entity.CommonResult.success;

/**
 * <p>
 * 角色信息表 前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2024-06-12
 */
@Tag(name = "系统模块 - 角色管理")
@RestController
@RequestMapping("/systemRole")
@Validated
public class SystemRoleController {
    @Autowired
    ISystemRoleService roleService;
    @PostMapping("/create")
    @SaCheckLogin
    @Operation(summary = "创建角色")
    public CommonResult<Long> createRole(@Valid @RequestBody SystemRoleDto reqDto) {
        return success(roleService.createRole(reqDto));
    }

    @PutMapping("/update")
    @Operation(summary = "修改角色")
    public CommonResult<Boolean> updateRole(@Valid @RequestBody SystemRoleDto reqDto) {
        roleService.updateRole(reqDto);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除角色")
    @Parameter(name = "id", description = "角色编号", required = true, example = "1024")
    public CommonResult<Boolean> deleteRole(@RequestParam("id") Long id) {
        roleService.deleteRole(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得角色信息")
    public CommonResult<SystemRoleVo> getRole(@RequestParam("id") Long id) {
        SystemRole role = roleService.getRole(id);
        return success(HxBeanUtils.safeCopyBean(role,SystemRoleVo.class));
    }


    @GetMapping("/list")
    @Operation(summary = "获取角色信息列表")
    public CommonResult<IPage<SystemRole>> getRoleList(
           @RequestParam("pageNum") Integer pageNum,
            @RequestParam("pageSize") Integer pageSize
    ) {
        Page<SystemRole> page = new Page<>(pageNum, pageSize);
        return CommonResult.success(roleService.getRoleList(page));
    }
}
