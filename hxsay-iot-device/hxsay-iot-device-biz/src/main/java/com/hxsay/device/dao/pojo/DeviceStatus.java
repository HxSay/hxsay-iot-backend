package com.hxsay.device.dao.pojo;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.springframework.lang.NonNull;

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
@TableName("device_status")
public class DeviceStatus implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 设备id，关键设备表主键id
     */
    @TableField("device_id")
    @NotBlank(message = "设备id不能为空")
    private Long deviceId;

    /**
     * 设备状态码，0-启用、1-禁用、-1-未知
     */
    @TableField("status_code")
    private Byte statusCode;

    /**
     * 设备描述、设备备注
     */
    @TableField("status_desc")
    private String statusDesc;

    /**
     * 设备运行时间
     */
    @TableField("runtime")
    private Integer runtime;

    /**
     * 设备运行温度
     */
    @TableField("temperature")
    private BigDecimal temperature;

    /**
     * 设备运行压力
     */
    @TableField("pressure")
    private BigDecimal pressure;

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
