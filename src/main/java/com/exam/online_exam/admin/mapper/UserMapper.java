package com.exam.online_exam.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.exam.online_exam.admin.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    User selectById(Integer id);
    // 条件查询用户
    User selectByUsername(String username);
    // 新增用户
    int insert(User user);
    // 修改用户
    int update(User user);
    // 分页查询全部
    List<User> selectAll();
    // 删除用户
    int deleteById(Integer id);
}
