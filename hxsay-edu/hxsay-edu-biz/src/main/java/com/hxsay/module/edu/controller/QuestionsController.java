package com.hxsay.module.edu.controller;

import com.hxsay.module.edu.domain.Questions;
import com.hxsay.module.edu.domain.dto.QuestionsDto;
import com.hxsay.module.edu.service.IQuestionsService;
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

@RestController
@RequestMapping("/questions")
@Tag(name = "Questions", description = "题目管理 API")
public class QuestionsController {

    @Autowired
    private IQuestionsService questionsService;

    @Operation(summary = "保存题目", description = "保存一个新的题目")
    @ApiResponse(responseCode = "200", description = "成功保存题目", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Questions.class)))
    @PostMapping("/save")
    public CommonResult<Boolean> save(@Parameter(description = "题目对象") @RequestBody QuestionsDto dto) {
        return CommonResult.success(questionsService.saveQuestions(dto));
    }

    @Operation(summary = "更新题目", description = "更新一个已存在的题目")
    @ApiResponse(responseCode = "200", description = "成功更新题目", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Questions.class)))
    @PostMapping("/update")
    public CommonResult<Boolean>  update(@Parameter(description = "题目对象") @RequestBody Questions question) {
        return CommonResult.success(questionsService.updateById(question));
    }

    @Operation(summary = "删除题目", description = "根据 ID 删除一个题目")
    @ApiResponse(responseCode = "200", description = "成功删除题目", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Void.class)))
    @DeleteMapping("/delete/{id}")
    public void delete(@Parameter(description = "题目 ID", required = true) @PathVariable Long id) {
        questionsService.removeById(id);
    }

    @Operation(summary = "查询题目", description = "根据 ID 查询题目")
    @ApiResponse(responseCode = "200", description = "成功查询题目", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Questions.class)))
    @GetMapping("/find/{id}")
    public CommonResult<Questions> findById(@Parameter(description = "题目 ID", required = true) @PathVariable Long id) {
        return CommonResult.success(questionsService.getById(id));
    }

    @Operation(summary = "查询所有题目", description = "查询所有题目")
    @ApiResponse(responseCode = "200", description = "成功查询所有题目", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Questions.class, type = "array")))
    @GetMapping("/findAll")
    public CommonResult<List<Questions>> findAll() {
        return CommonResult.success(questionsService.list());
    }
}

