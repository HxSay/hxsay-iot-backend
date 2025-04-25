package com.hxsay.device.inspection.service;

import api.system.SystemServiceApi;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.hxsay.device.Constants.InspectionType;
import com.hxsay.device.inspection.dao.InspectionPlan;
import com.hxsay.device.inspection.mapper.InspectionPlanMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.device.service.IShortMessageService;
import hxsay.iot.common.domain.enums.CommonStatusEnum;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import hxsay.iot.common.mongodb.MongoConstants;
import hxsay.iot.common.mongodb.service.HxMongoUtils;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
    @Autowired
    private HxMongoUtils hxMongoUtils;
    @Autowired
    SystemServiceApi systemServiceApi;
    @Autowired
    IShortMessageService shortMessageService;
    @Override
    public void addInspectionPlan(InspectionPlan inspectionPlan) {
        //1. 做一些必要的参数校验，这里根据实际需求来，不展开写
        checkInspectionPlan(inspectionPlan);
        //2. 将巡检计划插入数据库
        inspectionPlanMapper.insert(inspectionPlan);
    }

    @Override
    public void dailyInspectionSchedule() {
        //1. 查询有那些巡检计划是日常巡检的，根据以下条件将巡检计划列表拉出来
        LambdaQueryChainWrapper<InspectionPlan> query = lambdaQuery();
        query.eq(InspectionPlan::getCycleType, InspectionType.DAILY_CHECK.getCode());
        //   - 判断当前时间是否是再巡检周期内，
        query.gt(InspectionPlan::getPlanStartTime, System.currentTimeMillis());
        query.lt(InspectionPlan::getPlanEndTime, System.currentTimeMillis());
        //   - 判断当前巡检计划是否有效
        query.eq(InspectionPlan::getStatus, CommonStatusEnum.ENABLE);
        List<InspectionPlan> inspectionPlans = list(query);
        List<Long> planIds = inspectionPlans.stream().map(InspectionPlan::getId).toList();

        //2. 执行巡检逻辑，这里需要调用查询巡检工单
        //   - 去mongdb查询绑定了该巡检计划的工单
        Document filter =new Document(
                "planId",
                new Document("$in",planIds)
        );
        List<Document> documentList = hxMongoUtils.find(MongoConstants.INSPECTION_DATABASE,
                MongoConstants.DAILY_INSPECTION_RECORD_COLLECTION,
                filter
        );

        //调用系统服务，然后发送短信或者邮件给相关人
        documentList.forEach(document -> {
            Long inspectorId = ((Number)document.get("inspectorId")).longValue();
            shortMessageService.sendMessage(inspectorId,"您有一个巡检任务需要处理!");
        });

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
