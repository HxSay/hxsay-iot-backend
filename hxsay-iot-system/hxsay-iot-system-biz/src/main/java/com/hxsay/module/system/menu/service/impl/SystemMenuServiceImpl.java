package com.hxsay.module.system.menu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.menu.menu.dto.SystemMenuDto;
import com.hxsay.module.system.menu.menu.entity.SystemMenu;
import com.hxsay.module.system.menu.mapper.SystemMenuMapper;
import com.hxsay.module.system.menu.menu.vo.SystemMenuVo;
import com.hxsay.module.system.menu.service.ISystemMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hxsay.iot.common.domain.enums.CommonStatusEnum;
import hxsay.iot.common.domain.enums.MenuTypeEnum;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import hxsay.iot.common.utils.HxBeanUtils;
import org.apache.el.util.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.hxsay.module.system.menu.menu.entity.SystemMenu.ID_ROOT;

/**
 * <p>
 * 菜单权限表 服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Service
public class SystemMenuServiceImpl extends ServiceImpl<SystemMenuMapper, SystemMenu> implements ISystemMenuService {
    @Autowired
    SystemMenuMapper menuMapper;

    @Override
    public Long createMenu(SystemMenuDto dto) {
        //检验父菜单存在
        validParentMenu(dto.getParentId(),null);
        //检验自己
        validSelf(dto.getParentId(),dto.getName(),null);
        //插入数据
        SystemMenu menu = HxBeanUtils.safeCopyBean(dto,SystemMenu.class);
        menuMapper.insert(menu);
        return menu.getId();
    }

    @Override
    public void updateMenu(SystemMenuDto dto) {
        //检查更新的菜单是否存在
        if(menuMapper.selectById(dto.getId()) == null){
            ServiceExceptionUtil.exception(ErrorCodeConstants.MENU_NOT_EXISTS);
        }
        //检查父菜单存在
        validParentMenu(dto.getParentId(),dto.getId());
        //检查自己
        validSelf(dto.getParentId(),dto.getName(),dto.getId());
        //更新到数据库
        SystemMenu menu = HxBeanUtils.safeCopyBean(dto,SystemMenu.class);
        menuMapper.updateById(menu);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteMenu(Long id) {
        //检查是否还有子菜单
        if(menuMapper.selectCountByParentId(id) > 0){
            ServiceExceptionUtil.exception(ErrorCodeConstants.MENU_EXISTS_CHILDREN);
        }
        //校验需要删除的菜单是否还存在
        if(menuMapper.selectById(id) == null){
            ServiceExceptionUtil.exception(ErrorCodeConstants.MENU_NOT_EXISTS);
        }
        //删除
        menuMapper.deleteById(id);
        //todo 删除授予给角色的权限,目前权限管理系统还没开发

    }

    @Override
    public SystemMenuVo getMenu(Long id) {
        return HxBeanUtils.safeCopyBean(
                menuMapper.selectById(id),
                SystemMenuVo.class);
    }

    @Override
    public List<SystemMenu> getMenuList() {
        return menuMapper.selectList(new LambdaQueryWrapper<>());
    }

    /**
     * 检查父级菜单已经存在
     * @param parentId
     * @param childId
     */
    void validParentMenu(Long parentId,Long childId){
        if(parentId == null || ID_ROOT.equals(parentId)){
            return;
        }
        //自己不能被设置为父菜单
        if(parentId.equals(childId)){
            ServiceExceptionUtil.exception(ErrorCodeConstants.MENU_PARENT_ERROR);
        }
        SystemMenu menu = menuMapper.selectById(parentId);
        if(menu==null){
            ServiceExceptionUtil.exception(ErrorCodeConstants.MENU_PARENT_NOT_EXISTS);
        }

    }

    /**
     * 检查自己是否已经存在
     * @param parentId
     * @param name
     * @param id
     */
    void validSelf(Long parentId,String name,Long id){
        SystemMenu menu = menuMapper.selectByParentIdAndName(parentId,name);
        if(menu == null){
            return;
        }

        //如果id为空，则说明不用比较是否为id相同的菜单
        if(id == null){
            ServiceExceptionUtil.exception(ErrorCodeConstants.MENU_NAME_DUPLICATE);
        }
        if(!menu.getId().equals(id)){
            ServiceExceptionUtil.exception(ErrorCodeConstants.MENU_NAME_DUPLICATE);
        }
    }

    /**
     * 初始化菜单的通用属性
     * @param menu
     */
    void initMenuProperty(SystemMenu menu){
        if(MenuTypeEnum.BUTTON.getType().equals(menu.getType())){
            menu.setComponent("");
            menu.setComponentName("");
            menu.setIcon("");
            menu.setPath("");
        }
    }
}
