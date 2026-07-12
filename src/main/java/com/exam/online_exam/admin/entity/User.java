package com.exam.online_exam.admin.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.util.Date;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer roleId;
    private String username;
    private String trueName;
    private String password;
    private String salt;
    private Integer status;
    private Date createDate;
}

