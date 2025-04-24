package com.hxsay.device.inspection.dao;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author hxsay
 * @since 2025-04-22
 */
@Getter
@Setter
@TableName("inspection_record")
public class InspectionRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 巡检计划id
     */
    @TableField("inspection_plan_id")
    private Long inspectionPlanId;

    /**
     * 设备id
     */
    @TableField("device_id")
    private Long deviceId;

    /**
     * 巡检时间
     */
    @TableField("inspection_time")
    private LocalDateTime inspectionTime;

    /**
     * 巡检人
     */
    @TableField("inspector_id")
    private Long inspectorId;

    /**
     * 检查项
     */
    @TableField("check_items")
    private String checkItems;

    /**
     * 异常描述
     */
    @TableField("anomaly_desc")
    private String anomalyDesc;

    /**
     * 处理措施
     */
    @TableField("handling_measures")
    private String handlingMeasures;

    /**
     * 附件url
     */
    @TableField("attachments")
    private String attachments;

    /**
     * 巡检类型巡检计划类型：	1 - 日检	2 - 周检	3 - 月检	4 - 半年检	5 - 年检
     */
    @TableField("inspect_type")
    private Integer inspectType;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 最后更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;

    /**
     * 创建者，目前使用 SysUser 的 id 编号
     */
    @TableField("create_by")
    private String createBy;

    /**
     * 更新者，目前使用 SysUser 的 id 编号
     */
    @TableField("update_by")
    private String updateBy;

    /**
     * 是否删除
     */
    @TableField("del_flag")
    private Boolean delFlag;

    private Long approverId;

    private Long regionId;
}
