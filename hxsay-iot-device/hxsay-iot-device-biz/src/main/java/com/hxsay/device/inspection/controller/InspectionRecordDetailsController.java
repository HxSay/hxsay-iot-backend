package com.hxsay.device.inspection.controller;

import com.hxsay.device.inspection.dao.InspectionRecordDetail;
import com.hxsay.device.inspection.dao.dto.InspectionRecordDetailsReqDto;
import com.hxsay.device.inspection.service.IInspectionRecordDetailsService;
import hxsay.iot.common.domain.entity.CommonResult;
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
@RestController
@RequestMapping("/inspectionRecordDetails")
public class InspectionRecordDetailsController {

    @Autowired
    IInspectionRecordDetailsService detailsService;

    /**
     * 新增一个巡检项目
     */
    @PostMapping("addInspectionDetails")
    public CommonResult<String> addInspectionDetails(@RequestBody InspectionRecordDetailsReqDto dto) {
        detailsService.addInspectionDetails(dto);
        return CommonResult.success("巡检项目新增成功！");
    }



}
