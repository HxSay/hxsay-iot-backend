package com.hxsay.module.edu.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author hxsay
 * @since 2025-01-16
 */
@Getter
@Setter
@TableName("tbl_group")
public class TblGroup implements Serializable {

    @TableId(value = "id",type = IdType.INPUT)
    private Long id;

    @NonNull
    @TableField("group_name")
    private String groupName;
    private String groupDesc;

    @TableField("create_by")
    private String createBy;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_by")
    private String updateBy;

    @TableField("update_time")
    private LocalDateTime updateTime;

    @TableField("deleted")
    private String deleted;
    private String color;
}
