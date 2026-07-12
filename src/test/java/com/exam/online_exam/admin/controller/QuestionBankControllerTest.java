package com.exam.online_exam.admin.controller;

import com.exam.online_exam.admin.VO.QuestionBankVO;
import com.exam.online_exam.admin.service.QuestionBankService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(QuestionBankController.class)
class QuestionBankControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private QuestionBankService bankService;

    @Test
    void deleteBankShouldAcceptDeleteRequest() throws Exception {
        doNothing().when(bankService).deleteBankById(1);

        mockMvc.perform(delete("/questionBank/delete/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));

        verify(bankService).deleteBankById(1);
    }

    @Test
    void allBankShouldReturnQuestionBankList() throws Exception {
        QuestionBankVO bank = new QuestionBankVO();
        bank.setBankId(1);
        bank.setBankName("数学题库");
        when(bankService.getAllBankList()).thenReturn(List.of(bank));

        mockMvc.perform(get("/questionBank/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.data[0].bankName").value("数学题库"));

        verify(bankService).getAllBankList();
    }
}
