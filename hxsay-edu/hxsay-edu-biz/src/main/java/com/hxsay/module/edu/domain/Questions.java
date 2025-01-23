package com.hxsay.module.edu.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author hxsay
 * @since 2024-11-01
 */

@TableName("questions")
@Data
public class Questions implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private Long id;

    @TableField("question")
    private String question;

    @TableField("optionA")
    private String optionA;

    @TableField("optionB")
    private String optionB;

    @TableField("optionC")
    private String optionC;

    @TableField("optionD")
    private String optionD;

    @TableField("ans")
    private String ans;
    /**
     * 题目类型	0 - 选择题	1 - 填空题	2 - 问答题
     */
    @TableField("question_type")
    private Byte questionType;
    @TableField("img_url")
    private String imgUrl;
    @TableField("code")
    private String code;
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
    private String label;
    private LocalDateTime year;
    private String subject;
    private String major;
    private String companyGroup;
    @TableField("parent_id")
    @NonNull
    private String parentId;
    @NonNull
    private String explanation;
    private Long paperId;
    private Long orderId;

}
