package com.hxsay.module.system.dict.service;

import com.hxsay.module.system.dict.domain.dto.SystemDictDataDto;
import com.hxsay.module.system.dict.domain.entity.SystemDictData;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.module.system.dict.domain.vo.SystemDictDataVo;

/**
 * <p>
 * 字典数据表 服务类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
public interface ISystemDictDataService extends IService<SystemDictData> {
    public Long createDictData(SystemDictDataDto dto);
    public void updateDictData(SystemDictDataDto dto);
    public void deleteDictData(Long id);
    public SystemDictDataVo getDictData(String dictType,String value);
    public SystemDictDataVo parseDictData(String dictType,String label);
}
