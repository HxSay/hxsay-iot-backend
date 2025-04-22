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
@TableName("inspection_plan")
public class InspectionPlan implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 巡检计划类型：	1 - 日检	2 - 周检	3 - 月检	4 - 半年检	5 - 年检
     */
    private Integer cycleType;

    /**
     * 巡检周期值，如周检就是7天
     */
    @TableField("cycle_value")
    private Integer cycleValue;

    /**
     * 巡检计划开始时间
     */
    @TableField("plan_start_time")
    private LocalDateTime planStartTime;

    /**
     * 巡检计划结束时间
     */
    @TableField("plan_end_time")
    private LocalDateTime planEndTime;

    /**
     * 状态：	0 - 已启用	1 - 未启用	
     */
    @TableField("status")
    private Byte status;

    /**
     * 巡检计划名称
     */
    @TableField("cycle_name")
    private String cycleName;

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
}
