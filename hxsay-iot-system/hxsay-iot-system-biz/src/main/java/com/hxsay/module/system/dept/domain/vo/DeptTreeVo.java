package com.hxsay.module.system.dept.domain.vo;

import com.hxsay.module.system.dept.domain.entity.SystemDept;
import lombok.Data;

import java.util.List;

@Data
public class DeptTreeVo {
    /**
     * 当前节点
     */
    SystemDept dept;
    /**
     * 当前节点深度
     */
    Integer depth;
    /**
     * 父节点id
     */
    Long parentId;
    /**
     * 子节点
     */
    List<DeptTreeVo> childrenList;
}
