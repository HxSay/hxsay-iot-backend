package com.hxsay.module.edu.service;

import com.hxsay.module.edu.edu.Questions;
import com.hxsay.module.edu.mapper.QuestionsMapper;
import com.hxsay.module.edu.service.IQuestionsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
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

}
