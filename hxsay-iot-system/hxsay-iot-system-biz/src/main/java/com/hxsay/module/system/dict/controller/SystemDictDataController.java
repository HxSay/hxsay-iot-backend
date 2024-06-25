package com.hxsay.module.system.dict.controller;

import com.hxsay.module.system.dict.domain.dto.SystemDictDataDto;
import com.hxsay.module.system.dict.service.ISystemDictDataService;
import hxsay.iot.common.domain.entity.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 字典数据表 前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Tag(name = "系统模块 - 字典数据")
@Validated
@RestController
@RequestMapping("/systemDictData")
public class SystemDictDataController {
    @Autowired
    private ISystemDictDataService dictDataService;

    @PostMapping("/add")
    @Operation(summary = "新增字典数据")
    public CommonResult<Long> createDictData(@Valid @RequestBody SystemDictDataDto reqDto){
        return CommonResult.success(
          dictDataService.createDictData(reqDto)
        );
    }

    @PutMapping("/update")
    @Operation(summary = "更新字典数据")
    public CommonResult<Boolean> updateDictData(@Valid @RequestBody SystemDictDataDto reqDto){
        dictDataService.updateDictData(reqDto);
        return CommonResult.success(true);
    }

    @PutMapping("/delete")
    @Operation(summary = "删除字典数据")
    public CommonResult<Boolean> deleteDictData(Long id){
        dictDataService.deleteDictData(id);
        return CommonResult.success(true);
    }
}
