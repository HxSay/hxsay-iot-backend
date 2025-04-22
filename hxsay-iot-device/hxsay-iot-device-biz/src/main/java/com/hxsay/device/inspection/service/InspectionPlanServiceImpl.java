package com.hxsay.device.inspection.service;

import com.hxsay.device.Constants.InspectionType;
import com.hxsay.device.inspection.dao.InspectionPlan;
import com.hxsay.device.inspection.mapper.InspectionPlanMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-22
 */
@Service
public class InspectionPlanServiceImpl extends ServiceImpl<InspectionPlanMapper, InspectionPlan> implements IInspectionPlanService {

    @Autowired
    private InspectionPlanMapper inspectionPlanMapper;
    @Override
    public void addInspectionPlan(InspectionPlan inspectionPlan) {
        //1. 做一些必要的参数校验，这里根据实际需求来，不展开写
        checkInspectionPlan(inspectionPlan);
        //2. 将巡检计划插入数据库
        inspectionPlanMapper.insert(inspectionPlan);
    }

    @Override
    public void dailyInspectionSchedule() {
        //todo 巡检工单开发完毕之后开发此接口，目前工单系统还未开发
        //1. 查询有那些巡检计划是日常巡检的，根据以下条件将巡检计划列表拉出来
        //   - 判断当前时间是否是再巡检周期内，
        //   - 判断当前巡检计划是否有效
        //2. 执行巡检逻辑，这里需要调用查询巡检工单
        //   - 查询巡检工单，要求该工单绑定了当前的巡检计划
        //3. 调用系统服务，然后发送短信或者邮件给相关人
    }

    private void checkInspectionPlan(InspectionPlan inspectionPlan) {
        //检查巡检类型是否合法,根据InspectionType
        if(inspectionPlan.getCycleType() == null || (
                inspectionPlan.getCycleType() != InspectionType.DAILY_CHECK.getCode() &&
                        inspectionPlan.getCycleType() != InspectionType.WEEKLY_CHECK.getCode() &&
                        inspectionPlan.getCycleType() != InspectionType.MONTHLY_CHECK.getCode() &&
                        inspectionPlan.getCycleType() != InspectionType.HALF_YEAR_CHECK.getCode() &&
                        inspectionPlan.getCycleType() != InspectionType.YEARLY_CHECK.getCode()
                )){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.INSPECTION_TYPE_NOT_EXISTS);
        }
        //todo ... 做其它检查
    }
}
