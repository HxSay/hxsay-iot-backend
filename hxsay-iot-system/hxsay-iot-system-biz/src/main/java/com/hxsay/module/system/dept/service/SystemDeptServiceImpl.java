package com.hxsay.module.system.dept.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hxsay.module.system.dept.domain.dto.SystemDetpDto;
import com.hxsay.module.system.dept.domain.entity.SystemDept;
import com.hxsay.module.system.dept.domain.vo.DeptTreeVo;
import com.hxsay.module.system.dept.mapper.SystemDeptMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hxsay.iot.common.domain.enums.DeptEnum;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 部门表 服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-14
 */
@Service
public class SystemDeptServiceImpl extends ServiceImpl<SystemDeptMapper, SystemDept> implements ISystemDeptService {

    @Autowired
    SystemDeptMapper deptMapper;
    @Override
    public Long createDept(SystemDetpDto detpDto) {
        //检查parentID是否为空，如果为空则加入到系统的根部门下
        if(detpDto.getParentId() == null){
            detpDto.setParentId(DeptEnum.ROOT.getId());
        }
        //检查父部门是否存在
        validParentDeptExist(detpDto.getParentId());
        //检查部门名的唯一性
        validDeptNameUnique(detpDto.getName());
        //插入部门
        SystemDept dept = HxBeanUtils.safeCopyBean(detpDto,SystemDept.class);
        deptMapper.insert(dept);
        return dept.getId();
    }

    @Override
    public void deleteDept(Long id) {
        //验证是否存在
        validDeptExists(id);
        //验证是否存在子部门，存在子部门则不可删除
        validHasChidrenDept(id);
        //删除部门
        deptMapper.deleteById(id);
    }

    @Override
    public void updateDept(SystemDetpDto detpDto) {
        //检查实体合法性
        validDeptNameUnique(detpDto.getName());
        validParentDeptExist(detpDto.getParentId());
        //更新部门
        SystemDept dept = HxBeanUtils.safeCopyBean(detpDto,SystemDept.class);
        deptMapper.updateById(dept);
    }

    @Override
    public List<SystemDept> getChildrenList(Long deptId) {
        LambdaQueryWrapper<SystemDept> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemDept::getParentId,deptId);
        return deptMapper.selectList(queryWrapper);
    }

    @Override
    public DeptTreeVo getDeptTree(Integer depth) {
        DeptTreeVo root = new DeptTreeVo();
        root.setParentId(DeptEnum.ROOT.getId());
        root.setDepth(0);
        root.setChildrenList(getDeptTreeCore(root,depth,0));
        return root;
    }

    @Override
    public IPage<SystemDept> getDeptList(IPage<SystemDept> page) {
        return this.page(page);
    }

    private List<DeptTreeVo> getDeptTreeCore(DeptTreeVo deptTreeVo,Integer depth,Integer n){
        //搜索达到指定深度，结束递归返回
        if(Objects.equals(depth, n)){
            return null;
        }
        Long parentId = deptTreeVo.getParentId();
        List<SystemDept> childDeptList = getChildrenList(parentId);
        List<DeptTreeVo> retList = new ArrayList<>();
        for (SystemDept dept:childDeptList){
            DeptTreeVo treeVo = new DeptTreeVo();
            treeVo.setDept(dept);
            treeVo.setDepth(depth);
            //递归的构造所有子节点
            List<DeptTreeVo> children = getDeptTreeCore(treeVo,depth,n+1);
            treeVo.setChildrenList(children);
            retList.add(treeVo);
        }
        return retList;
    }

    public void validParentDeptExist(Long parentId){
        if(Objects.equals(parentId, DeptEnum.ROOT.getId())){
            return;
        }
        //父部门不能不存在
        SystemDept dept = deptMapper.selectById(parentId);
        if(dept == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEPT_PARENT_NOT_EXITS);
        }

        //父部门不能是自己节点的子部门
        List<SystemDept> childDeptList = getChildrenList(parentId);
        if(childDeptList.stream().anyMatch(deptx -> deptx.getId().equals(parentId))){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEPT_PARENT_IS_CHILD);
        }
    }

    public void validDeptNameUnique(String deptName){
        LambdaQueryWrapper<SystemDept> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemDept::getName,deptName);
        SystemDept dept = deptMapper.selectOne(queryWrapper);
        if(dept != null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEPT_NAME_DUPLICATE);
        }
    }

    public void validDeptExists(Long deptId){
        LambdaQueryWrapper<SystemDept> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemDept::getId,deptId);
        SystemDept dept = deptMapper.selectOne(queryWrapper);
        if(dept != null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEPT_NOT_FOUND);
        }
    }

    /**
     * 验证是否拥有子部门,存在子部门的部门是无法删除的
     * @param deptId
     */
    public void validHasChidrenDept(Long deptId){
        LambdaQueryWrapper<SystemDept> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemDept::getParentId,deptId);
        Long count = deptMapper.selectCount(queryWrapper);
        if(count > 0){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DEPT_EXITS_CHILDREN);
        }
    }
}
