package com.hxsay.device.inspection.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.inspection.dao.InspectionPlan;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-22
 */
public interface IInspectionPlanService extends IService<InspectionPlan> {
    void addInspectionPlan(InspectionPlan inspectionPlan);
    void dailyInspectionSchedule();
}
