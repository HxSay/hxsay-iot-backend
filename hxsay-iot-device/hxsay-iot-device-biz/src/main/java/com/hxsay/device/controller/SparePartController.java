package com.hxsay.device.controller;

import com.hxsay.device.dao.param.SparePartStockInParam;
import com.hxsay.device.dao.pojo.SparePart;
import com.hxsay.device.dao.vo.BatchSparePartVo;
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
    public CommonResult<List<BatchSparePartVo>> batchSparePartLegder(@RequestBody List<SparePart> sparePart){
        List<BatchSparePartVo> voList = sparePartService.batchSparePartLegder(sparePart);
        return CommonResult.success(voList);
    }

    @PostMapping("/sparePartStockIn")
    public CommonResult<Boolean> sparePartStockIn(@RequestBody SparePartStockInParam stockInParam){
        return CommonResult.success(true);
    }

}
