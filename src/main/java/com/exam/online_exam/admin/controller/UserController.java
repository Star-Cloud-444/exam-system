package com.exam.online_exam.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.exam.online_exam.admin.common.Result;
import com.exam.online_exam.admin.entity.User;
import com.exam.online_exam.admin.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestBody Map<String, String> loginParam) {
        String username = loginParam.get("username");
        String password = loginParam.get("password");
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        User user = userService.getOne(wrapper);

        if (user == null) {
            return Result.fail("用户不存在");
        }
        if (!user.getPassword().equals(password)) {
            return Result.fail("密码错误");
        }

        String token = "token_" + System.currentTimeMillis();
        Map<String, String> map = new HashMap<>();
        map.put("token", token);
        map.put("username", user.getUsername());
        return Result.success(map);
    }

    @RequestMapping("/list")
    public Result<String> getUserList(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            return Result.noLogin();
        }
        return Result.success("用户数据列表");
    }

    @PostMapping("/add")
    public Result<String> addUser(@RequestBody User user) {
        if (user == null || user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return Result.fail("用户名不能为空");
        }

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        if (userService.getOne(wrapper) != null) {
            return Result.fail("用户名已存在");
        }
        if (user.getPassword() == null) {
            user.setPassword("123456");
        }
        if (user.getRoleId() == null) {
            user.setRoleId(2);
        }
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        if (user.getCreateDate() == null) {
            user.setCreateDate(new Date());
        }

        userService.save(user);
        return Result.success("用户新增成功");
    }

    // 2. 根据ID删除用户（浏览器地址栏传id）
    @GetMapping("/delete/{id}")
    public String deleteuser(@PathVariable Integer id) {
        userService.removeById(id);
        return "删除用户成功，删除id: " + id;
    }

    // 3. 修改用户信息
    @PutMapping("/update")
    public Result<String> updateUser(@RequestBody User user) {
        if (user == null || user.getId() == null) {
            return Result.fail("用户ID不能为空");
        }

        User existingUser = userService.getById(user.getId());
        if (existingUser == null) {
            return Result.fail("用户不存在");
        }

        if (user.getUsername() != null && !user.getUsername().trim().isEmpty()) {
            LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(User::getUsername, user.getUsername());
            wrapper.ne(User::getId, user.getId());
            if (userService.getOne(wrapper) != null) {
                return Result.fail("用户名已存在");
            }
            existingUser.setUsername(user.getUsername());
        }

        if (user.getTrueName() != null) {
            existingUser.setTrueName(user.getTrueName());
        }
        if (user.getStatus() != null) {
            existingUser.setStatus(user.getStatus());
        }
        if (user.getSalt() != null) {
            existingUser.setSalt(user.getSalt());
        }

        userService.updateById(existingUser);
        return Result.success("用户更新成功");
    }

    @GetMapping("/get/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getById(id);
    }

    // 5. 查询所有用户
    // @GetMapping("/list")
    // public List<User> listAllUser() {
    // return userService.list();
    // }

    // 6. 条件查询：状态正常、角色ID为1的用户
    @GetMapping("/query")
    public List<User> queryUser() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getId, 2)
                .eq(User::getRoleId, 1);
        return userService.list(wrapper);
    }

    @GetMapping("/page")
    public Page<User> pageUser(@RequestParam(defaultValue = "1") Long pageNum,
            @RequestParam(defaultValue = "10") Long pageSize) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return userService.page(page, null);
    }
}
