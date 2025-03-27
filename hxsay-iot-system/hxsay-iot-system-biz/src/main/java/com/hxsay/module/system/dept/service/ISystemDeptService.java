package com.hxsay.module.system.dept.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hxsay.module.system.dept.domain.dto.SystemDetpDto;
import com.hxsay.module.system.dept.domain.entity.SystemDept;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.module.system.dept.domain.vo.DeptTreeVo;

import java.util.List;

/**
 * <p>
 * 部门表 服务类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-14
 */
public interface ISystemDeptService extends IService<SystemDept> {
    public Long createDept(SystemDetpDto detpDto);
    public void deleteDept(Long id);
    public void updateDept(SystemDetpDto detpDto);

    /**
     * 根据部门id获取所有子部门,包含该部门下的所有子部门；
     */
    public List<SystemDept> getChildrenList(Long deptId);

    /**
     * 获取整体部门树,当部门层次过深的时候，非常不建议前端使用
     */
    public DeptTreeVo getDeptTree(Integer depth);

    IPage<SystemDept> getDeptList(IPage<SystemDept> page);
}
