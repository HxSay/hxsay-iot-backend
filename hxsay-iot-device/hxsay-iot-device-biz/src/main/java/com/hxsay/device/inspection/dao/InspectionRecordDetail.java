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
@TableName("inspection_record_details")
public class InspectionRecordDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 设备id
     */
    @TableField("device_id")
    private Long deviceId;
    private String deviceName;

    /**
     * 记录类型：	1 - 选择项	2 - 填报项
     */
    @TableField("type")
    private Integer type;

    /**
     * 填报项名
     */
    @TableField("key")
    private String key;

    /**
     * 填报项值
     */
    @TableField("value")
    private String value;

    /**
     * 填报项单位
     */
    @TableField("unit")
    private String unit;

    /**
     * 填报项的附件url列表
     */
    @TableField("attachments")
    private String attachments;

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

    private Integer companyId;
}
