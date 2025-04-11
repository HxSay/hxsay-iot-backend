package com.hxsay.device.controller;

import com.hxsay.device.dao.SparePart;
import com.hxsay.device.service.ISparePartService;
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
 * @since 2025-04-11
 */
@RestController
@RequestMapping("/sparePart")
public class SparePartController {
    @Autowired
    private ISparePartService sparePartService;

    @PostMapping("/sparePartLegder")
    public CommonResult<Boolean> sparePartLegder(@RequestBody SparePart sparePart){
        sparePartService.sparePartLegder(sparePart);
        return CommonResult.success(true);
    }

    @PostMapping("/batchSparePartLegder")
    public CommonResult<Boolean> batchSparePartLegder(@RequestBody List<SparePart> sparePart){
        return CommonResult.success(true);
    }

}
