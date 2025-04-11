package com.hxsay.device.dao.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author hxsay
 * @since 2025-04-08
 */
@Getter
@Setter
@TableName("sensor_data")
public class SensorData implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 设备id，对应设备表的主键
     */
    @TableField("device_id")
    private Long deviceId;

    /**
     * 传感器类型
     */
    @TableField("sensor_type")
    private String sensorType;

    /**
     * 值
     */
    @TableField("value")
    private BigDecimal value;

    /**
     * 收集时间
     */
    @TableField("collect_time")
    private LocalDateTime collectTime;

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

    /**
     * 传感器名称
     */
    @TableField("sensor_name")
    private String sensorName;
}
