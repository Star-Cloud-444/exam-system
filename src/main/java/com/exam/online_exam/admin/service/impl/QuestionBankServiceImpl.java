package com.exam.online_exam.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.exam.online_exam.admin.DTO.QuestionBankDTO;
import com.exam.online_exam.admin.VO.QuestionBankVO;
import com.exam.online_exam.admin.common.PageResponse;
import com.exam.online_exam.admin.entity.Question;
import com.exam.online_exam.admin.entity.QuestionBank;
import com.exam.online_exam.admin.mapper.QuestionBankMapper;
import com.exam.online_exam.admin.mapper.QuestionMapper;
import com.exam.online_exam.admin.service.QuestionBankService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionBankServiceImpl extends ServiceImpl<QuestionBankMapper, QuestionBank>
        implements QuestionBankService {

    @Resource
    private QuestionBankMapper bankMapper;
    @Resource
    private QuestionMapper questionMapper;

    /**
     * 新增题库：校验题库名称唯一性
     */
    @Override
    public void addQuestionBank(QuestionBankDTO dto) {
        if (checkBankName(dto.getBankName(), null)) {
            throw new RuntimeException("该题库名称已存在，无法重复新增");
        }
        QuestionBank bank = new QuestionBank();
        bank.setBankName(dto.getBankName());
        this.save(bank);
    }

    /**
     * 修改题库：排除自身ID校验名称重复
     */
    @Override
    public QuestionBank updateQuestionBank(QuestionBankDTO dto) {
        if (checkBankName(dto.getBankName(), dto.getBankId())) {
            throw new RuntimeException("该题库名称已被占用，请重新填写");
        }
        QuestionBank bank = new QuestionBank();
        bank.setBankId(dto.getBankId());
        bank.setBankName(dto.getBankName());
        this.updateById(bank);
        // 返回最新数据库数据，用于后端缓存刷新
        return this.getById(dto.getBankId());
    }

    /**
     * 分页+题库名称模糊查询
     */
    @Override
    public PageResponse<QuestionBankVO> getBankPage(String bankName, Integer pageNo, Integer pageSize) {
        Page<QuestionBank> page = new Page<>(pageNo, pageSize);
        LambdaQueryWrapper<QuestionBank> wrapper = new LambdaQueryWrapper<>();
        // 非空则拼接模糊查询条件
        if (StringUtils.hasText(bankName)) {
            wrapper.like(QuestionBank::getBankName, bankName);
        }
        IPage<QuestionBank> pageResult = bankMapper.selectPage(page, wrapper);
        // 实体转换为VO返回
        List<QuestionBankVO> voList = pageResult.getRecords().stream().map(this::convertToVO)
                .collect(Collectors.toList());
        return new PageResponse<>(pageResult.getTotal(), voList);
    }

    /**
     * 题库名校验：新增不传bankId，修改传入bankId排除自身
     */
    @Override
    public Boolean checkBankName(String bankName, Integer bankId) {
        LambdaQueryWrapper<QuestionBank> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QuestionBank::getBankName, bankName);
        // 修改场景：排除当前编辑的题库
        if (bankId != null) {
            wrapper.ne(QuestionBank::getBankId, bankId);
        }
        QuestionBank bank = bankMapper.selectOne(wrapper);
        return bank != null;
    }

    /**
     * 查询所有题库（用于试题新增下拉选择）
     */
    @Override
    public List<QuestionBankVO> getAllBankList() {
        List<QuestionBank> bankList = this.list();
        return bankList.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    /**
     * 删除题库：先校验是否关联试题，有则禁止删除
     */
    @Override
    public void deleteBankById(Integer bankId) {
        LambdaQueryWrapper<Question> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Question::getQuBankId, String.valueOf(bankId));
        long count = questionMapper.selectCount(wrapper);
        if (count > 0) {
            throw new RuntimeException("该题库下已有试题，不能直接删除");
        }
        this.removeById(bankId);
    }

    // 私有方法：数据库实体转为返回VO
    private QuestionBankVO convertToVO(QuestionBank bank) {
        QuestionBankVO vo = new QuestionBankVO();
        vo.setBankId(bank.getBankId());
        vo.setBankName(bank.getBankName());
        return vo;
    }

}
