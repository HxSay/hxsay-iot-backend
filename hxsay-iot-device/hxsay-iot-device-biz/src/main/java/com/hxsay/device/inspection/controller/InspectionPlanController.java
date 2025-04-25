package com.hxsay.device.inspection.controller;

import com.hxsay.device.inspection.dao.InspectionPlan;
import com.hxsay.device.inspection.service.IInspectionPlanService;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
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
@RequestMapping("/inspectionPlan")
public class InspectionPlanController {

    @Autowired
    IInspectionPlanService inspectionPlanService;

    /**
     * 新增巡检计划
     * @param inspectionPlan
     * @return
     */
    @PostMapping("/addInspectionPlan")
    public CommonResult<String> addInspectionPlan(@RequestBody InspectionPlan inspectionPlan) {
        return CommonResult.success("新增巡检计划成功！");
    }

    /**
     * 日常巡检计划的执行
     * 1. 获取当天的巡检计划列表，
     * 2. 派发给相应的工人
     * 3. 执行时间，每天凌晨
     */
    @Scheduled(cron = "0 0 0 * * ?")
    public void dailyInspectionSchedule() {
        inspectionPlanService.dailyInspectionSchedule();
    }

    //todo .. 巡检工单的增删改查作为作业完成!
}
