package com.hxsay.module.edu.service;

import com.hxsay.module.edu.domain.Questions;
import com.hxsay.module.edu.domain.dto.QuestionsDto;
import com.hxsay.module.edu.mapper.QuestionsMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hxsay.iot.common.utils.HxBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hxsay
 * @since 2024-11-01
 */
@Service
public class QuestionsServiceImpl extends ServiceImpl<QuestionsMapper, Questions> implements IQuestionsService {

    @Autowired
    private QuestionsMapper questionsMapper;
    @Override
    public boolean saveQuestions(QuestionsDto dto) {
        Questions questions = HxBeanUtils.safeCopyBean(dto, Questions.class);
        if(dto.getOptionList()!=null) {
            questions.setOptions(dto.getOptionList().toString());
        }
        return questionsMapper.insert(questions) > 0;
    }
}
