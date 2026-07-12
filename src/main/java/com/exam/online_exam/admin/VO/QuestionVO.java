package com.exam.online_exam.admin.VO;

import lombok.Data;

import java.util.Date;

@Data
public class QuestionVO {
    private Integer id;
    private String quContent;
    private Date createTime;
    private String createPerson;
    private Integer quType;
    private Integer level;
    private String image;
    private String quBankId;
    private String quBankName;
    private String analysis;
}
