package com.exam.online_exam.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.exam.online_exam.admin.DTO.QuestionBankDTO;
import com.exam.online_exam.admin.VO.QuestionBankVO;
import com.exam.online_exam.admin.common.PageResponse;
import com.exam.online_exam.admin.entity.QuestionBank;

import java.util.List;

public interface QuestionBankService extends IService<QuestionBank> {
        // 新增题库
        void addQuestionBank(QuestionBankDTO dto);
        // 修改题库
        QuestionBank updateQuestionBank(QuestionBankDTO dto);
        // 分页模糊查询题库
        PageResponse<QuestionBankVO> getBankPage(String bankName, Integer pageNo, Integer pageSize);
        // 校验题库名称是否重复
        Boolean checkBankName(String bankName, Integer bankId);
        // 查询全部题库（下拉接口）
        List<QuestionBankVO> getAllBankList();
        // 删除题库（前置校验：不能存在关联试题）
        void deleteBankById(Integer bankId);

}
