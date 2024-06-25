package com.hxsay.module.system.dict.service;

import com.hxsay.module.system.dict.domain.dto.SystemDictTypeDto;
import com.hxsay.module.system.dict.domain.entity.SystemDictType;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.module.system.dict.domain.vo.SystemDictTypeVo;

/**
 * <p>
 * 字典类型表 服务类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
public interface ISystemDictTypeService extends IService<SystemDictType> {

    public SystemDictType getDictType(String type);
    public Long createDictType(SystemDictTypeDto dto);
    public void updateDictType(SystemDictTypeDto dto );
    public void deleteDictTypeById(Long id);
    public SystemDictTypeVo getDictTypeById(Long id);
}
