package com.hxsay.module.edu.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hxsay.module.edu.domain.TblPaper;
import com.hxsay.module.edu.mapper.TblPaperMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2025-01-22
 */
@Service
public class TblPaperServiceImpl extends ServiceImpl<TblPaperMapper, TblPaper> implements ITblPaperService {

    @Override
    public List<TblPaper> listPaperByGroup(Long groupId) {
        LambdaQueryWrapper<TblPaper> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TblPaper::getGroupId,groupId);
        if(this.list(queryWrapper) != null){
            return this.list(queryWrapper);
        }
        return null;
    }
}
