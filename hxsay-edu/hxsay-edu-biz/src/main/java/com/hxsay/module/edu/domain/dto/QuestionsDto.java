package com.hxsay.module.edu.domain.dto;

import com.hxsay.module.edu.domain.Questions;
import lombok.Data;

import java.util.List;

@Data
public class QuestionsDto extends Questions {
    private List<String> optionList;
}
