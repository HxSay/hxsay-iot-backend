package com.hxsay.module.edu.controller;

import com.hxsay.module.edu.domain.TblPaper;
import com.hxsay.module.edu.service.ITblPaperService;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2025-01-22
 */
@RestController
@RequestMapping("/tblPaper")
public class TblPaperController {
    @Autowired
    private ITblPaperService tblPaperService;

    @PostMapping("addPaper")
    public CommonResult<Boolean> add(@RequestBody TblPaper tblPaper) {
        return CommonResult.success(tblPaperService.save(tblPaper));
    }

    @DeleteMapping("delPaper")
    public CommonResult<Boolean> delete(@RequestParam("id") Integer id) {
        return CommonResult.success(tblPaperService.removeById(id));
    }

    @GetMapping("listPaper")
    public CommonResult<List<TblPaper>> listPaper(Long groupId) {
        return CommonResult.success(tblPaperService.listPaperByGroup(groupId));
    }
}
