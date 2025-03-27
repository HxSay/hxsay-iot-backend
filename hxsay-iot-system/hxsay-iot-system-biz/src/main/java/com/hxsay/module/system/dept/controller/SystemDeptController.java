package com.hxsay.module.system.dept.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hxsay.module.system.dept.domain.dto.SystemDetpDto;
import com.hxsay.module.system.dept.domain.entity.SystemDept;
import com.hxsay.module.system.dept.domain.vo.DeptTreeVo;
import com.hxsay.module.system.dept.service.ISystemDeptService;
import hxsay.iot.common.domain.entity.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 部门表 前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2024-06-14
 */
@Tag(name = "系统模块-部门管理")
@RestController
@RequestMapping("/system/dept")
@Validated
public class SystemDeptController {
    @Autowired
    ISystemDeptService deptService;

    @PostMapping("/create")
    @Operation(summary = "创建部门")
    public CommonResult<Long> createDept(@RequestBody SystemDetpDto reqDto){
        Long dept = deptService.createDept(reqDto);
        return CommonResult.success(dept);
    }

    @PutMapping("/update")
    @Operation(summary = "更新部门")
    public CommonResult<Boolean> updateDept(@RequestBody SystemDetpDto reqDto){
        deptService.updateDept(reqDto);
        return CommonResult.success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除部门")
    public CommonResult<Boolean> deleteDept(Long id){
        deptService.deleteDept(id);
        return CommonResult.success(true);
    }

    @GetMapping("/getChildList")
    @Operation(summary = "获取子部门")
    public CommonResult<List<SystemDept>> getChildList(Long deptId){
        List<SystemDept> childrenList = deptService.getChildrenList(deptId);
        return CommonResult.success(childrenList);
    }

    @GetMapping("/getDeptTree")
    @Operation(summary = "获取部门树")
    public CommonResult<DeptTreeVo> getDeptTree(Integer depth){
        DeptTreeVo treeVo = deptService.getDeptTree(depth);
        return CommonResult.success(treeVo);
    }

    @GetMapping("/list")
    @Operation(summary = "获取部门列表")
    public CommonResult<IPage<SystemDept>> listDept(
            @RequestParam(name = "pageNum") Integer pageNum,
            @RequestParam(name = "pageSize") Integer pageSize
    ){
        return CommonResult.success(deptService.getDeptList(new Page<>(pageNum, pageSize)));
    }
}
