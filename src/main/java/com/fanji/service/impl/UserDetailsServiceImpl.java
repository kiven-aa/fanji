package com.fanji.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fanji.entity.User;
import com.fanji.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 实现 Spring Security 的 UserDetailsService：加载用户信息（用于 JWT 验证）
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. 从数据库查询用户（根据用户名）
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("username", username));
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }

        // 2. 封装为 Spring Security 的 UserDetails（包含用户名、密码、权限）
        // 注意：数据库密码需加密存储（这里用 BCrypt 加密，后续登录接口需匹配）
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword()) // 数据库中存储的是 BCrypt 加密后的密码
                .roles("USER") // 角色（可自定义，如 ADMIN/USER）
                .build();
    }

    // 测试用：生成 BCrypt 加密后的密码（如原始密码 123456 → 加密后存入数据库）
    public static void main(String[] args) {
        String rawPassword = "123456";
        String encodedPassword = new BCryptPasswordEncoder().encode(rawPassword);
        System.out.println("加密后的密码：" + encodedPassword);
        // 示例输出：$2a$10$7Z8Z8Z8Z8Z8Z8Z8Z8Z8O7O7O7O7O7O7O7O7O7O7O7O7O7O7O7O7O7O7
    }
}