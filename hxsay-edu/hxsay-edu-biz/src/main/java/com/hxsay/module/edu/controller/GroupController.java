package com.hxsay.module.edu.controller;

import com.hxsay.module.edu.domain.TblGroup;
import com.hxsay.module.edu.service.IGroupService;
import hxsay.iot.common.domain.entity.CommonResult;
import hxsay.iot.common.exception.domain.ErrorCode;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import io.swagger.v3.oas.annotations.Operation;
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
 * @since 2025-01-16
 */
@RestController
@RequestMapping("/groupCompany")
@Tag(name = "Company", description = "央企集团管理API")
public class GroupController {
    @Autowired
    IGroupService groupService;

    @Operation(summary = "查询所有题目", description = "查询所有题目")
    @ApiResponse(responseCode = "200", description = "成功查询所有题目", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TblGroup.class, type = "array")))
    @GetMapping("/list")
    public CommonResult<List<TblGroup>> list() {
        return CommonResult.success(groupService.list());
    }
    @PostMapping("/add")
    public boolean add(@RequestBody TblGroup tblGroup) {
        return groupService.save(tblGroup);
    }

    @DeleteMapping("/deleteById")
    public CommonResult<Boolean> deleteById(@RequestParam("id") Long id) {
        try {
            boolean result = groupService.removeById(id);
            return CommonResult.success(result);
        }catch (Exception e){
            return CommonResult.error(400, "删除失败");
        }
    }
}
