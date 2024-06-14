package com.hxsay.module.system.post.domain.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hxsay.module.system.post.domain.entity.SystemPost;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 岗位信息表
 * </p>
 *
 * @author hxsay
 * @since 2024-06-13
 */
@Getter
@Setter
public class SystemPostDto extends SystemPost {

}
