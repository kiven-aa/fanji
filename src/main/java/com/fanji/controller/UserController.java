package com.fanji.controller;

import com.fanji.entity.User;
import com.fanji.service.UserService;
import com.fanji.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Map;

/**
 * 用户模块接口（对外暴露）
 */
@RestController
@RequestMapping("/user") // 接口前缀（完整路径：/api/user/xxx）
@Validated // 开启参数校验
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户注册
     * 请求方式：POST
     * 请求路径：/api/user/register
     */
    @PostMapping("/register")
    public Result<?> register(@RequestBody User user) {
        return userService.register(user);
    }

    /**
     * 用户登录
     * 请求方式：GET
     * 请求路径：/api/user/login?username=xxx&password=xxx
     */
    @GetMapping("/login")
    public Result<Map> login(
            @NotBlank(message = "用户名不能为空") @RequestParam String username,
            @NotBlank(message = "密码不能为空") @RequestParam String password
    ) {
        return userService.login(username, password);
    }

    /**
     * 根据用户名查询用户信息
     * 请求方式：GET
     * 请求路径：/api/user/{id}
     */
    @GetMapping("/{username}")
    public Result<User> getUserById(@NotNull(message = "用户名不能为空") @PathVariable String username) {
        return Result.success(userService.getUserByUserName(username));
    }
}
