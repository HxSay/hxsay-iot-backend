package com.hxsay.device.inspection.controller;

import com.hxsay.device.inspection.dao.InspectionRecord;
import com.hxsay.device.inspection.dao.dto.InsRecordDto;
import com.hxsay.device.inspection.service.IInspectionRecordService;
import hxsay.iot.common.domain.entity.CommonResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author hxsay
 * @since 2025-04-22
 */
@Tag(name = "InspectionRecordController", description = "巡检设备配置")
@RestController
@RequestMapping("/inspectionRecord")
public class InspectionRecordController {

    @Autowired
    private IInspectionRecordService inspectionRecordService;

    /**
     * 新增一个设备巡检工单
     */
    @PostMapping("addInspectionRecord")
    public CommonResult<String> addInspectionRecord(@RequestBody InspectionRecord record) {
        inspectionRecordService.addDeviceInspectionRecord(record);
        return CommonResult.success("巡检设备配置完成");
    }

    /**
     * 新增一个日检工单
     */
    @PostMapping("addDailyInspectionRecord")
    public CommonResult<String> addDailyInspectionRecord(
        @RequestBody InsRecordDto dto
    ) {
        inspectionRecordService.addDailyInspectionRecord(dto);
        return CommonResult.success("巡检设备配置完成");
    }
}
