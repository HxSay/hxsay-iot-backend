package com.hxsay.module.system.post.controller;

import com.hxsay.module.system.post.domain.dto.SystemPostDto;
import com.hxsay.module.system.post.domain.entity.SystemPost;
import com.hxsay.module.system.post.service.ISystemPostService;
import hxsay.iot.common.domain.entity.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.awt.*;

/**
 * <p>
 * 岗位信息表 前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2024-06-13
 */
@Tag(name = "管理后台 - 岗位信息")
@RestController
@RequestMapping("/systemPost")
@Validated
public class SystemPostController {
    @Autowired
    private ISystemPostService postService;

    @PostMapping("/create")
    @Operation(summary = "创建岗位")
    public CommonResult<Long> createPost(@Validated @RequestBody SystemPostDto reqDto){
        return CommonResult.success(postService.createPost(reqDto));
    }

    @PutMapping("/update")
    @Operation(summary = "修改岗位")
    public CommonResult<Boolean> updatePost(@Validated @RequestBody SystemPostDto reqDto){
        postService.updatePost(reqDto);
        return CommonResult.success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除岗位")
    public CommonResult<Boolean> deletePost(Long id){
        postService.deletePost(id);
        return CommonResult.success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "查询岗位")
    public CommonResult<SystemPost> getPost(Long id){
        return CommonResult.success(postService.getPost(id));
    }
}
