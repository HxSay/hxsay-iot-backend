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
import lombok.NonNull;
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
@TableName("device_location")
public class DeviceLocation implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 设备ID，关联设备表的主键ID
     */
    @TableField("device_id")
    @NotBlank(message = "设备ID不能为空")
    private Long deviceId;

    /**
     * 矿区	
     */
    @TableField("mine_area")
    private String mineArea;

    /**
     * 区域
     */
    @TableField("region")
    private String region;

    /**
     * 经度
     */
    @TableField("longitude")
    private BigDecimal longitude;

    /**
     * 纬度
     */
    @TableField("latitude")
    private BigDecimal latitude;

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
     * 海拔
     */
    @TableField("altitude")
    private BigDecimal altitude;
}
