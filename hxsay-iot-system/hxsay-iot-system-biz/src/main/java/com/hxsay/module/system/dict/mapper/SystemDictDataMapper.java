package com.hxsay.module.system.dict.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.dict.domain.entity.SystemDictData;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 字典数据表 Mapper 接口
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Mapper
public interface SystemDictDataMapper extends BaseMapper<SystemDictData> {
    default SystemDictData selectByTypeAndValue(String dictType,String dictValue){
        return selectOne(
                new LambdaQueryWrapper<SystemDictData>()
                        .eq(SystemDictData::getDictType,dictType)
                        .eq(SystemDictData::getValue,dictValue)
        );
    }
}
