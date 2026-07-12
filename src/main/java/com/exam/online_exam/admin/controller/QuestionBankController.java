package com.exam.online_exam.admin.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.exam.online_exam.admin.DTO.QuestionBankDTO;
import com.exam.online_exam.admin.VO.QuestionBankVO;
import com.exam.online_exam.admin.common.PageResponse;
import com.exam.online_exam.admin.common.Result;
import com.exam.online_exam.admin.entity.QuestionBank;
import com.exam.online_exam.admin.service.QuestionBankService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8080",allowCredentials = "true")
@RequestMapping({"/questionBank", "/bank"})
public class QuestionBankController {
    @Resource
    private QuestionBankService  bankService;

    /**
     * 1. 新增题库 POST
     * 地址：http://localhost:8080/bank/add
     * curl测试命令：
     * curl -X POST http://localhost:8080/questionBank/add -H "Content-Type:
     * application/json" -d '{"bankName":"数学基础题库"}'
     */
    @PostMapping("/add")
    public Result<String> addBank(@RequestBody QuestionBankDTO dto) {
        bankService.addQuestionBank(dto);
        return Result.success("题库新增成功");
    }

    /**
     * 2. 分页模糊查询题库 GET
     * 地址：http://localhost:8080/bank/list
     */
    @GetMapping("/list")
    public Result<PageResponse<QuestionBankVO>> getBankPage(
            @RequestParam(required = false) String bankName,
            @RequestParam(defaultValue = "1") Integer pageNo,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResponse<QuestionBankVO> pageData = bankService.getBankPage(bankName, pageNo,
                pageSize);
        return Result.success(pageData);
    }

    @GetMapping("/page")
    public Page<QuestionBank> pageBank(@RequestParam(defaultValue = "1") Long pageNum,
            @RequestParam(defaultValue = "10") Long pageSize) {
        Page<QuestionBank> page = new Page<>(pageNum, pageSize);
        return bankService.page(page, null);
    }

    /**
     * 3. 根据ID查询单个题库 GET
     * 地址：http://localhost:8080/bank/1
     */
    @GetMapping("/{bankId}")
    public Result<QuestionBankVO> getBankDetail(@PathVariable Integer bankId) {
        QuestionBank bank = bankService.getById(bankId);
        QuestionBankVO vo = new QuestionBankVO();
        vo.setBankId(bank.getBankId());
        vo.setBankName(bank.getBankName());
        return Result.success(vo);
    }

    /**
     * 4. 修改题库 PUT
     * 地址：http://localhost:8080/bank/update
     * curl测试命令：
     * curl -X PUT http://localhost:8080/questionBank/update -H "Content-Type:
     * application/json" -d '{"bankId":1,"bankName":"数学基础题库（更新版）"}'
     */
    @PutMapping("/update")
    public Result<QuestionBankVO> updateBank(@RequestBody QuestionBankDTO dto) {
        QuestionBank newBank = bankService.updateQuestionBank(dto);
        QuestionBankVO vo = new QuestionBankVO();
        vo.setBankId(newBank.getBankId());
        vo.setBankName(newBank.getBankName());
        return Result.success(vo);
    }

    /**
     * 5. 删除题库 DELETE
     * 地址：http://localhost:8080/questionBank/delete/1
     */
    @DeleteMapping("/delete/{bankId}")
    public Result<String> deleteBank(@PathVariable Integer bankId) {
        bankService.deleteBankById(bankId);
        return Result.success("题库删除成功");
    }

    /**
     * 6. 题库名校验接口 GET
     */
    @GetMapping("/checkName")
    public Result<Boolean> checkBankName(
            @RequestParam String bankName,
            @RequestParam(required = false) Integer bankId) {
        Boolean isExist = bankService.checkBankName(bankName, bankId);
        return Result.success(isExist);
    }

    /**
     * 7. 查询所有题库（下拉数据）GET
     */
    @GetMapping("/all")
    public Result<List<QuestionBankVO>> getAllBank() {
        List<QuestionBankVO> list = bankService.getAllBankList();
        return Result.success(list);
    }
}
