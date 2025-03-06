package com.hxsay.module.system.dict.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.dict.domain.entity.SystemDictType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 字典类型表 Mapper 接口
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Mapper
public interface SystemDictTypeMapper extends BaseMapper<SystemDictType> {
    default SystemDictType selectByName(String name){
        return selectOne(
          new LambdaQueryWrapper<SystemDictType>()
                  .eq(SystemDictType::getName,name)
        );
    }
}
