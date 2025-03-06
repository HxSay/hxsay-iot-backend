package com.hxsay.module.system.menu.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.menu.menu.entity.SystemMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 菜单权限表 Mapper 接口
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Mapper
public interface SystemMenuMapper extends BaseMapper<SystemMenu> {
    default SystemMenu selectByParentIdAndName(Long parentId,String name){
        return selectOne(new LambdaQueryWrapper<SystemMenu>()
                .eq(SystemMenu::getParentId,parentId)
                .eq(SystemMenu::getName,name));
    }

    default Long selectCountByParentId(Long parentId){
        return selectCount(
          new LambdaQueryWrapper<SystemMenu>()
                  .eq(SystemMenu::getParentId,parentId)
        );
    }
}
