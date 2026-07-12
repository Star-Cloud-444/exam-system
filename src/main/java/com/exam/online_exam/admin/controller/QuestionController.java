package com.exam.online_exam.admin.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.exam.online_exam.admin.DTO.QuestionDTO;
import com.exam.online_exam.admin.VO.QuestionVO;
import com.exam.online_exam.admin.common.PageResponse;
import com.exam.online_exam.admin.common.Result;
import com.exam.online_exam.admin.entity.Question;
import com.exam.online_exam.admin.service.QuestionService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8080",allowCredentials = "true")
@RequestMapping("/question")
public class QuestionController {

    @Resource
    private QuestionService questionService;

    /**
     * 1. 新增试题
     * 接口测试案例：POST /question/add
     * 请求体示例：{"quContent":"2+2=？","quType":1,"level":1,"quBankId":"1","quBankName":"数学基础","analysis":"4"}
     * curl测试命令：
     * curl -X POST http://localhost:8080/question/add -H "Content-Type:
     * application/json" -d
     * '{"quContent":"2+2=？","quType":1,"level":1,"quBankId":"1","quBankName":"数学基础","analysis":"4"}'
     */
    @PostMapping("/add")
    public Result<String> addQuestion(@RequestBody QuestionDTO dto) {
        questionService.addQuestion(dto);
        return Result.success("试题新增成功");
    }

    /**
     * 2. 修改试题
     * 接口测试案例：PUT /question/update
     * curl测试命令：
     * curl -X PUT http://localhost:8080/question/update -H "Content-Type:
     * application/json" -d
     * '{"id":1,"quContent":"3+3=？","quType":1,"level":1,"quBankId":"1","quBankName":"数学基础","analysis":"6"}'
     */
    @PutMapping("/update")
    public Result<QuestionVO> updateQuestion(@RequestBody QuestionDTO dto) {
        QuestionVO vo = questionService.updateQuestion(dto);
        return Result.success(vo);
    }

    /**
     * 3. 删除试题
     * 接口测试案例：DELETE /question/1
     */
    @GetMapping("/delete/{id}")
    public Result<String> deleteQuestion(@PathVariable Integer id) {
        questionService.deleteQuestionById(id);
        return Result.success("试题删除成功");
    }

    /**
     * 4. 根据ID查询试题详情
     * 接口测试案例：GET /question/1
     */
    @GetMapping("/{id}")
    public Result<QuestionVO> getQuestionDetail(@PathVariable Integer id) {
        QuestionVO vo = questionService.getQuestionDetail(id);
        return Result.success(vo);
    }

    /**
     * 5. 分页模糊查询试题
     * 接口测试案例：GET /question/list?pageNo=1&pageSize=10&quContent=数学
     */
    @GetMapping("/list")
    public Result<PageResponse<QuestionVO>> getQuestionPage(
            @RequestParam(required = false) String quContent,
            @RequestParam(defaultValue = "1") Integer pageNo,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageResponse<QuestionVO> pageData = questionService.getQuestionPage(quContent, pageNo, pageSize);
        return Result.success(pageData);
    }

    @GetMapping("/page")
    public Page<Question> pageQuestion(@RequestParam(defaultValue = "1") Long pageNum,
                                       @RequestParam(defaultValue = "10") Long pageSize) {
        Page<Question> page = new Page<>(pageNum, pageSize);
        return questionService.page(page, null);
    }

    /**
     * 6. 查询所有试题
     * 接口测试案例：GET /question/all
     */
    @GetMapping("/all")
    public Result<List<QuestionVO>> getAllQuestion() {
        List<QuestionVO> list = questionService.getAllQuestionList();
        return Result.success(list);
    }
}
