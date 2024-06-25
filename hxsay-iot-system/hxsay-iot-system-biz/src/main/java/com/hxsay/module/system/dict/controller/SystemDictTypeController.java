package com.hxsay.module.system.dict.controller;

import com.hxsay.module.system.dict.domain.dto.SystemDictDataDto;
import com.hxsay.module.system.dict.domain.dto.SystemDictTypeDto;
import com.hxsay.module.system.dict.domain.entity.SystemDictType;
import com.hxsay.module.system.dict.domain.vo.SystemDictTypeVo;
import com.hxsay.module.system.dict.service.ISystemDictTypeService;
import hxsay.iot.common.domain.entity.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 字典类型表 前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Tag(name = "系统模块 - 字典类型")
@RestController
@RequestMapping("/systemDictType")
@Validated
public class SystemDictTypeController {
    @Autowired
    private ISystemDictTypeService dictTypeService;

    @PostMapping("/add")
    @Operation(summary = "新增字典类型")
    public CommonResult<Long> createDictData(@Valid @RequestBody SystemDictTypeDto reqDto){
        return CommonResult.success(
                dictTypeService.createDictType(reqDto)
        );
    }

    @PutMapping("/update")
    @Operation(summary = "更新字典类型")
    public CommonResult<Boolean> updateDictData(@Valid @RequestBody SystemDictTypeDto reqDto){
        dictTypeService.updateDictType(reqDto);
        return CommonResult.success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除字典类型")
    public CommonResult<Boolean> deleteDictData(Long id){
        dictTypeService.deleteDictTypeById(id);
        return CommonResult.success(true);
    }

    @GetMapping("/getById")
    @Operation(summary = "查询字典类型")
    public CommonResult<SystemDictTypeVo> getById(Long id){
        return CommonResult.success(dictTypeService.getDictTypeById(id));
    }
}
