package com.hxsay.device.dao.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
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
 * @since 2025-04-11
 */
@Getter
@Setter
@Data
@TableName("spare_part")
public class SparePart implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("spare_part_no")
    private String sparePartNo;

    @TableField("spare_part_name")
    private String sparePartName;

    @TableField("model")
    private String model;

    @TableField("specification")
    private String specification;

    @TableField("unit")
    private String unit;

    @TableField("manufacturer")
    private String manufacturer;

    @TableField("remark")
    private String remark;

    @TableField("device_id")
    private Long deviceId;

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
