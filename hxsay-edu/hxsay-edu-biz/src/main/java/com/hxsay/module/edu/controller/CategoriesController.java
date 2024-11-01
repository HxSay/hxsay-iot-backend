package com.hxsay.module.edu.controller;

import com.hxsay.module.edu.domain.Categories;
import com.hxsay.module.edu.service.ICategoriesService;
import hxsay.iot.common.domain.entity.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2024-11-01
 */
@RestController
@RequestMapping("/categories")
@Tag(name = "Categories", description = "类别管理 API")

public class CategoriesController {
    @Autowired
    ICategoriesService categoriesService;
    //完成增删改查代码书写

   @Operation(summary = "保存类别", description = "保存一个新的类别")
   @ApiResponse(responseCode = "200",
           description = "成功保存类别",
           content = @Content(mediaType = "application/json"))
   @PostMapping("/save")
   public CommonResult<Boolean> save(@Parameter(description = "类别对象") @RequestBody Categories categories) {
       return CommonResult.success(categoriesService.save(categories));

   }

   @Operation(summary = "更新类别", description = "更新一个已存在的类别")
   @ApiResponse(responseCode = "200", description = "成功更新类别", content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
   @PostMapping("/update")
   public CommonResult<Boolean> update(@Parameter(description = "类别对象") @RequestBody Categories categories) {
       return CommonResult.success(categoriesService.updateById(categories));
   }

   @Operation(summary = "删除类别", description = "根据 ID 删除一个类别")
   @ApiResponse(responseCode = "200", description = "成功删除类别", content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
   @PostMapping("/delete")
   public CommonResult<Boolean> delete(@Parameter(description = "类别 ID", required = true) @RequestParam Long id) {
       return CommonResult.success(categoriesService.removeById(id));
   }

   @Operation(summary = "查询类别", description = "查询所有类别")
   @ApiResponse(responseCode = "200", description = "成功查询类别", content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class)))
   @PostMapping("/query")
   public CommonResult<List<Categories>> listAll() {
       return CommonResult.success(categoriesService.list());
   }

}
