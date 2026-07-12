package com.exam.online_exam.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.exam.online_exam.admin.entity.User;
import com.exam.online_exam.admin.mapper.UserMapper;
import com.exam.online_exam.admin.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

}
