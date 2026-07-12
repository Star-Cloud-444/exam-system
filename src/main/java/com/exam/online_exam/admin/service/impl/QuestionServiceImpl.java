package com.exam.online_exam.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.exam.online_exam.admin.DTO.QuestionDTO;
import com.exam.online_exam.admin.VO.QuestionVO;
import com.exam.online_exam.admin.common.PageResponse;
import com.exam.online_exam.admin.entity.Question;
import com.exam.online_exam.admin.entity.QuestionBank;
import com.exam.online_exam.admin.mapper.QuestionBankMapper;
import com.exam.online_exam.admin.mapper.QuestionMapper;
import com.exam.online_exam.admin.service.QuestionService;

import jakarta.annotation.Resource;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question> implements QuestionService {
    @Resource
    private QuestionBankMapper questionBankMapper;

    @Override
    public void addQuestion(QuestionDTO dto) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        Question question = new Question();
        question.setQuContent(dto.getQuContent());
        question.setCreateTime(new java.sql.Timestamp(System.currentTimeMillis()));
        question.setCreatePerson(dto.getCreatePerson());
        question.setQuType(dto.getQuType());
        question.setLevel(dto.getLevel());
        question.setImage(dto.getImage());
        question.setQuBankId(dto.getQuBankId());
        if (dto.getQuBankId() != null && !dto.getQuBankId().isEmpty()) {
            QuestionBank bank = questionBankMapper.selectById(Integer.valueOf(dto.getQuBankId()));
            System.out.println(bank.getBankName());
            if (bank != null) {
                question.setQuBankName(bank.getBankName());
            }
        }
        question.setAnalysis(dto.getAnalysis());
        this.save(question);
    }

    @Override
    public QuestionVO updateQuestion(QuestionDTO dto) {
        Question question = new Question();
        question.setId(dto.getId());
        question.setQuContent(dto.getQuContent());
        question.setCreateTime(dto.getCreateTime());
        question.setCreatePerson(dto.getCreatePerson());
        question.setQuType(dto.getQuType());
        question.setLevel(dto.getLevel());
        question.setImage(dto.getImage());
        question.setQuBankId(dto.getQuBankId());
        question.setQuBankName(dto.getQuBankName());
        question.setAnalysis(dto.getAnalysis());
        this.updateById(question);
        return this.getQuestionDetail(dto.getId());
    }

    @Override
    public void deleteQuestionById(Integer id) {
        this.removeById(id);
    }

    @Override
    public QuestionVO getQuestionDetail(Integer id) {
        Question question = this.getById(id);
        return convertToVO(question);
    }

    @Override
    public PageResponse<QuestionVO> getQuestionPage(String quContent, Integer pageNo, Integer pageSize) {
        Page<Question> page = new Page<>(pageNo, pageSize);
        LambdaQueryWrapper<Question> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(quContent)) {
            wrapper.like(Question::getQuContent, quContent);
        }
        IPage<Question> pageResult = this.page(page, wrapper);
        List<QuestionVO> voList = pageResult.getRecords().stream().map(this::convertToVO).collect(Collectors.toList());
        return new PageResponse<>(pageResult.getTotal(), voList);
    }

    @Override
    public List<QuestionVO> getAllQuestionList() {
        return this.list().stream().map(this::convertToVO).collect(Collectors.toList());
    }

    private QuestionVO convertToVO(Question question) {
        if (question == null) {
            return null;
        }
        QuestionVO vo = new QuestionVO();
        vo.setId(question.getId());
        vo.setQuContent(question.getQuContent());
        vo.setCreateTime(question.getCreateTime());
        vo.setCreatePerson(question.getCreatePerson());
        vo.setQuType(question.getQuType());
        vo.setLevel(question.getLevel());
        vo.setImage(question.getImage());
        vo.setQuBankId(question.getQuBankId());
        vo.setQuBankName(question.getQuBankName());
        vo.setAnalysis(question.getAnalysis());
        return vo;
    }
}
