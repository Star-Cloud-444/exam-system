package com.exam.online_exam.admin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("question")
public class Question {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField("qu_content")
    private String quContent;

    @TableField("create_time")
    private Date createTime;

    @TableField("create_person")
    private String createPerson;

    private Integer quType;
    private Integer level;
    private String image;
    private String quBankId;
    private String quBankName;
    private String analysis;
}
