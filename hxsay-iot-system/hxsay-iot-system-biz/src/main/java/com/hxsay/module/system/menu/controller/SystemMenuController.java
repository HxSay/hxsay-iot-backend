package com.hxsay.module.system.menu.controller;

import com.hxsay.module.system.dict.domain.dto.SystemDictDataDto;
import com.hxsay.module.system.dict.service.ISystemDictDataService;
import com.hxsay.module.system.menu.menu.dto.SystemMenuDto;
import com.hxsay.module.system.menu.menu.entity.SystemMenu;
import com.hxsay.module.system.menu.menu.vo.SystemMenuVo;
import com.hxsay.module.system.menu.service.ISystemMenuService;
import hxsay.iot.common.domain.entity.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 菜单权限表 前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Tag(name = "系统模块 - 菜单管理")
@RestController
@RequestMapping("/systemMenu")
public class SystemMenuController {
    @Autowired
    ISystemMenuService menuService;

    @PostMapping("/add")
    @Operation(summary = "新增菜单")
    public CommonResult<Long> createDictData(@Valid @RequestBody SystemMenuDto reqDto){
        return CommonResult.success(
                menuService.createMenu(reqDto)
        );
    }

    @PutMapping("/update")
    @Operation(summary = "更新菜单")
    public CommonResult<Boolean> updateDictData(@Valid @RequestBody SystemMenuDto reqDto){
        menuService.updateMenu(reqDto);
        return CommonResult.success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除菜单")
    public CommonResult<Boolean> deleteDictData(Long id){
        menuService.deleteMenu(id);
        return CommonResult.success(true);
    }

    @GetMapping("/getById")
    public CommonResult<SystemMenuVo> getById(Long id){
        return CommonResult.success(
                menuService.getMenu(id)
        );
    }
}
