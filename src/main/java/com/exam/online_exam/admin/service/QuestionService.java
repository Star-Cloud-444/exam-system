package com.exam.online_exam.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.exam.online_exam.admin.DTO.QuestionDTO;
import com.exam.online_exam.admin.VO.QuestionVO;
import com.exam.online_exam.admin.common.PageResponse;
import com.exam.online_exam.admin.entity.Question;

import java.util.List;

public interface QuestionService extends IService<Question> {
    void addQuestion(QuestionDTO dto);

    QuestionVO updateQuestion(QuestionDTO dto);

    void deleteQuestionById(Integer id);

    QuestionVO getQuestionDetail(Integer id);

    PageResponse<QuestionVO> getQuestionPage(String quContent, Integer pageNo, Integer pageSize);

    List<QuestionVO> getAllQuestionList();
}
