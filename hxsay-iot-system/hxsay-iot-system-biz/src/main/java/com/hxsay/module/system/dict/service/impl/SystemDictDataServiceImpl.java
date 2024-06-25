package com.hxsay.module.system.dict.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.system.dict.domain.dto.SystemDictDataDto;
import com.hxsay.module.system.dict.domain.entity.SystemDictData;
import com.hxsay.module.system.dict.domain.entity.SystemDictType;
import com.hxsay.module.system.dict.domain.vo.SystemDictDataVo;
import com.hxsay.module.system.dict.mapper.SystemDictDataMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hxsay.module.system.dict.service.ISystemDictDataService;
import com.hxsay.module.system.dict.service.ISystemDictTypeService;
import hxsay.iot.common.domain.enums.CommonStatusEnum;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceException;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 字典数据表 服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2024-06-25
 */
@Service
public class SystemDictDataServiceImpl extends ServiceImpl<SystemDictDataMapper, SystemDictData> implements ISystemDictDataService {

    @Autowired
    SystemDictDataMapper dictDataMapper;

    @Autowired
    ISystemDictTypeService dictTypeService;

    @Override
    public Long createDictData(SystemDictDataDto dto) {
        //校验数据正确性
        validDictDateForCreateOrUpdate(dto.getId(),dto.getDictType(),dto.getValue());
        //插入字典类型数据
        SystemDictData dictData = HxBeanUtils.safeCopyBean(
                dto,
                SystemDictData.class
        );
        dictDataMapper.insert(dictData);
        return dictData.getId();
    }

    @Override
    public void updateDictData(SystemDictDataDto dto) {
        //校验数据正确性
        validDictDateForCreateOrUpdate(dto.getId(),dto.getDictType(),dto.getValue());
        //更新字典类型
        SystemDictData dictData = HxBeanUtils.safeCopyBean(
                dto,
                SystemDictData.class
        );
        dictDataMapper.updateById(dictData);
    }

    @Override
    public void deleteDictData(Long id) {
        //校验是否存在
        validDictDateExist(id);
        //删除字典数据
        dictDataMapper.deleteById(id);

    }

    @Override
    public SystemDictDataVo getDictData(String dictType, String value) {
        return HxBeanUtils.safeCopyBean(dictDataMapper.selectOne(
                new LambdaQueryWrapper<SystemDictData>()
                        .eq(SystemDictData::getDictType,dictType)
                        .eq(SystemDictData::getValue,value)
        ),SystemDictDataVo.class);
    }

    @Override
    public SystemDictDataVo parseDictData(String dictType, String label) {
        return HxBeanUtils.safeCopyBean(dictDataMapper.selectOne(
                new LambdaQueryWrapper<SystemDictData>()
                        .eq(SystemDictData::getDictType,dictType)
                        .eq(SystemDictData::getLabel,label)
        ),SystemDictDataVo.class);
    }

    private void validDictDateForCreateOrUpdate(Long id,String dictType,String value){
        //验证需要添加或更新的dictData是否存在
        validDictDateExist(id);
        //校验字典类型有效
        validDictTypeExist(dictType);
        //校验字典数据的值唯一
        validDictDataValueUnique(id,dictType,value);
    }

    private void validDictTypeExist(String type){
        SystemDictType dictType = dictTypeService.getDictType(type);
        //检查dictType是否存在
        if(dictType == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_TYPE_NOT_EXISTS);
        }
        //检查dictType是否启用
        if(!CommonStatusEnum.ENABLE.getStatus().equals(dictType.getStatus())){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_TYPE_NOT_ENABLE);
        }
    }

    private void validDictDataValueUnique(Long id,String dictType,String value){
        SystemDictData dictData = dictDataMapper.selectByTypeAndValue(dictType,value);
        if(dictData == null){
            return ;
        }
        //如果id为空，则无需比较id是否相同
        if(id == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_DATA_VALUE_DUPLICATE);
        }
        //如果id相同，则说明相同的dictDate已经存在
        if(!dictData.getId().equals(id)){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_DATA_VALUE_DUPLICATE);
        }
    }

    private void validDictDateExist(Long id){
        if(id == null) return;
        SystemDictData dictData = dictDataMapper.selectById(id);
        if(dictData!=null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.DICT_DATA_VALUE_DUPLICATE);
        }
    }
}
