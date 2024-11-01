package com.hxsay.module.edu.service;

import com.hxsay.module.edu.domain.Questions;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.module.edu.domain.dto.QuestionsDto;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2024-11-01
 */
public interface IQuestionsService extends IService<Questions> {

    //新增
    public boolean saveQuestions(QuestionsDto questions);
}
