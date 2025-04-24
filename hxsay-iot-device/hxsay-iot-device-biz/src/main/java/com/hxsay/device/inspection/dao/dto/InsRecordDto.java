package com.hxsay.device.inspection.dao.dto;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.util.List;

@Data
@Document(collection = "daily_inspection_record")
public class InsRecordDto {
    @MongoId
    private Long id;
    /**
     * 巡检人id
     */
    private Long inspectorId;
    /**
     * 巡检人姓名
     */
    private Long inspectorName;
    /**
     * 审批人id
     */
    private Long approverId;
    /**
     * 审批人姓名
     */
    private Long approverName;
    /**
     * 巡检计划id
     */
    private Long inspectionPlanId;
    /**
     * 巡检日期
     */
    private String checkDate;
    /**
     * 审批日期
     */
    private String approverDate;
    /**
     * 巡检类型
     */
    private Integer inspectType;
    /**
     * 巡检工单状态
     * -1 - 未知状态
     * 0 - 初始化
     * 1 - 已下发
     * 2 - 已提交
     * 3 - 已审核
     * 4 - 已完成
     */
    private Integer status;
    /**
     * 巡检设备项
     */
    List<Long> checkDeviceIds;
}
