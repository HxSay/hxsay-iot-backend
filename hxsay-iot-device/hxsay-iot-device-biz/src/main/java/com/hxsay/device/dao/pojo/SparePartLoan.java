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
@TableName("spare_part_loan")
public class SparePartLoan implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 备件id
     */
    @TableField("spare_part_id")
    private Long sparePartNo;

    /**
     * 设备id
     */
    @TableField("device_id")
    private Long deviceId;

    /**
     * 领用人
     */
    @TableField("loan_user")
    private String loanUser;

    /**
     * 领用时间
     */
    @TableField("loan_time")
    private LocalDateTime loanTime;

    /**
     * 领用数量
     */
    @TableField("loan_quantity")
    private Integer loanQuantity;

    /**
     * 归还时间
     */
    @TableField("return_time")
    private LocalDateTime returnTime;

    /**
     * 归还数量
     */
    @TableField("return_quantity")
    private Integer returnQuantity;

    /**
     * 状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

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
     * 审批人id
     */
    private Long approverId;
    /**
     * 审批人名字
     */
    private String approverName;
}
