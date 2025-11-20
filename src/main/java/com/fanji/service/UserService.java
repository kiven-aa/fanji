package com.fanji.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fanji.entity.User;
import com.fanji.util.Result;

import java.util.Map;

/**
 * 用户业务逻辑接口
 */
public interface UserService extends IService<User> {
    // 用户注册
    Result<?> register(User user);

    // 用户登录（返回用户信息，不含密码）
    Result<Map> login(String username, String password);

    // 根据ID查询用户信息
    User getUserByUserName(String userName);
}