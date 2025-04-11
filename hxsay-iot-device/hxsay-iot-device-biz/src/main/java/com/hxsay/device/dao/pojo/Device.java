package com.hxsay.device.dao.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
@Data
@TableName("devices")
public class Device implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("device_no")
    private String deviceNo;

    @TableField("device_name")
    private String deviceName;

    @TableField("model")
    private String model;

    @TableField("type_id")
    private Long typeId;

    @TableField("manufacturer")
    private String manufacturer;

    @TableField("purchase_date")
    private LocalDate purchaseDate;

    @TableField("warranty_period")
    private Integer warrantyPeriod;

    @TableField("status")
    private Byte status;

    @TableField("location_id")
    private Long locationId;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;

    @TableField("parentId")
    private Long parentId = -1L;

    private Long level;
    private Integer nodeType;
}
