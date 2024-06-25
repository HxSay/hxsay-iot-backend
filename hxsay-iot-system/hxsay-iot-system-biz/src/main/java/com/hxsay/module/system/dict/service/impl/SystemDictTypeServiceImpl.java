package com.hxsay.module.system.dict.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.dict.domain.dto.SystemDictTypeDto;
import com.hxsay.module.system.dict.domain.entity.SystemDictData;
import com.hxsay.module.system.dict.domain.entity.SystemDictType;
import com.hxsay.module.system.dict.domain.vo.SystemDictTypeVo;
import com.hxsay.module.system.dict.mapper.SystemDictTypeMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.dict.service.ISystemDictTypeService;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * <p>
 * 字典类型表 服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Service
public class SystemDictTypeServiceImpl extends ServiceImpl<SystemDictTypeMapper, SystemDictType> implements ISystemDictTypeService {

    @Autowired
    SystemDictTypeMapper dictTypeMapper;

    @Override
    public SystemDictType getDictType(String type) {
        return dictTypeMapper.selectOne(
                new LambdaQueryWrapper<SystemDictType>()
                        .eq(SystemDictType::getType,type)
        );
    }

    @Override
    public Long createDictType(SystemDictTypeDto dto) {
        //验证是否有效
        validDictTypeForCreateOrUpdate(dto.getId(),dto.getName(),dto.getType());
        //插入数据库
        SystemDictType dictType = HxBeanUtils.safeCopyBean(dto,SystemDictType.class);
        dictTypeMapper.insert(dictType);
        return dictType.getId();
    }

    @Override
    public void updateDictType(SystemDictTypeDto dto) {
        //验证实体是否有效
        validDictTypeForCreateOrUpdate(dto.getId(),dto.getName(),dto.getType());
        //更新实体
        SystemDictType dictType = HxBeanUtils.safeCopyBean(dto,SystemDictType.class);
        dictTypeMapper.updateById(dictType);
    }

    @Override
    public void deleteDictTypeById(Long id) {
        //验证是否存在
        validDictTypeExits(id);
        //删除
        dictTypeMapper.deleteById(id);
    }

    @Override
    public SystemDictTypeVo getDictTypeById(Long id) {
        SystemDictTypeVo dictTypeVo = HxBeanUtils.safeCopyBean(dictTypeMapper.selectById(id),SystemDictTypeVo.class);
        return dictTypeVo;
    }

    private void validDictTypeForCreateOrUpdate(Long id,String name,String type){
        // 校验自己存在
        validDictTypeExits(id);
        // 校验字典类型的名字唯一
        validDictTypeNameUnique(id,name);
        // 校验字典类型的类型的唯一性
        validDictTypeUnique(id,type);
    }

    private void validDictTypeExits(Long id){
        if(id == null) return;
        SystemDictType dictType = dictTypeMapper.selectById(id);
        if(dictType == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_TYPE_NOT_EXISTS);
        }
    }

    private void validDictTypeUnique(Long id,String type){
        if(!StringUtils.hasText(type)){
            return;
        }
        SystemDictType dictType = dictTypeMapper.selectById(id);
        if(dictType == null) return;
        if(id == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_TYPE_TYPE_DUPLICATE);
        }
        if(!dictType.getId().equals(id)){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_TYPE_TYPE_DUPLICATE);
        }
    }

    private void validDictTypeNameUnique(Long id,String name){
        SystemDictType dictType = dictTypeMapper.selectByName(name);
        if(dictType == null) return;
        if(id == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_TYPE_TYPE_DUPLICATE);
        }
        if(!dictType.getId().equals(id)){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_TYPE_TYPE_DUPLICATE);
        }
    }


}
