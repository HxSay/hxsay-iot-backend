package com.hxsay.module.edu.service;

import com.hxsay.module.edu.domain.TblPaper;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-01-22
 */
public interface ITblPaperService extends IService<TblPaper> {
    List<TblPaper> listPaperByGroup(Long groupId);
}
