package com.hxsay.module.system.menu.service;

import com.hxsay.module.system.menu.menu.dto.SystemMenuDto;
import com.hxsay.module.system.menu.menu.entity.SystemMenu;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.module.system.menu.menu.vo.SystemMenuVo;

import java.util.List;

/**
 * <p>
 * 菜单权限表 服务类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
public interface ISystemMenuService extends IService<SystemMenu> {
    Long createMenu(SystemMenuDto dto);
    void updateMenu(SystemMenuDto dto);
    void deleteMenu(Long id);
    SystemMenuVo getMenu(Long id);
    List<SystemMenu> getMenuList();
}
