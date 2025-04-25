package com.hxsay.device.inspection.controller;

import com.hxsay.device.Constants.InspectionType;
import com.hxsay.device.inspection.constants.InspectionWorkOrderStatus;
import com.hxsay.device.inspection.dao.InspectionRecord;
import com.hxsay.device.inspection.dao.dto.InsRecordDto;
import com.hxsay.device.inspection.service.IInspectionRecordService;
import hxsay.iot.common.domain.entity.CommonResult;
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

    /**
     * 根据用户id查询待填报的巡检工单
     * @return
     */
    @GetMapping("/listRecordByUserId")
    public CommonResult<List<InsRecordDto> > listRecordByUserId(Long userId,
                                                   Integer inspectionType,
                                                   Integer pageNum,
                                                   Integer pageSize){
        List<InsRecordDto> insRecordDtos = inspectionRecordService.listRecordByUserId(userId, inspectionType, pageNum, pageSize);
        return CommonResult.success(insRecordDtos);
    }

    /**
     * 用户填报工单
     */
    @PostMapping("/fillInspectionRecord")
    public CommonResult<String> fillInspectionRecord(@RequestBody InsRecordDto dto){
        inspectionRecordService.fillInspectionRecord(dto);
        return CommonResult.success("巡检工单填报完成");
    }

    /**
     * 查询待审核工单列表
     */
    @GetMapping("/listAuditRecord")
    public CommonResult<List<InsRecordDto>> listAuditRecord(Long userId,
                                                           Integer pageNum,
                                                           Integer pageSize){
        List<InsRecordDto> insRecordDtos = inspectionRecordService.listRecordByUserId(userId,
                InspectionWorkOrderStatus.SUBMITTED.getCode(),
                pageNum,
                pageSize);
        return CommonResult.success(insRecordDtos);
    }


    /**
     * 审核工单
     */
    @PostMapping("/auditInspectionRecord")
    public CommonResult<String> auditInspectionRecord(@RequestBody InsRecordDto dto){
        inspectionRecordService.auditRecord(dto);
        return CommonResult.success("审核工单完成");
    }
}
