package com.fanji.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fanji.entity.User;
import com.fanji.entity.UserSetting;
import com.fanji.mapper.UserMapper;
import com.fanji.mapper.UserSettingMapper;
import com.fanji.service.UserService;
import com.fanji.util.JwtUtil;
import com.fanji.util.Result;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户业务逻辑实现
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private AuthenticationManager authenticationManager; // Spring Security 认证管理器

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserSettingMapper userSettingMapper;

    @Autowired
    private JwtUtil jwtUtil;

    // 密码加密器（BCrypt 不可逆加密，与数据库设计一致）
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * 用户注册：1. 校验用户名是否存在 2. 密码加密 3. 保存用户 4. 初始化个性化设置
     */
    @Override
    public Result<?> register(User user) {
        // 1. 参数校验
        if (!StringUtils.hasText(user.getUsername()) || !StringUtils.hasText(user.getPassword())) {
            return Result.badRequest("用户名或密码不能为空");
        }

        // 2. 校验用户名是否已存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<User>()
                .eq(User::getUsername, user.getUsername())
                .isNull(User::getDeletedAt); // 排除软删除用户
        User existUser = userMapper.selectOne(queryWrapper);
        if (existUser != null) {
            return Result.error("用户名已被占用");
        }

        // 3. 密码加密（替换明文密码）
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);

        // 4. 设置默认值
        user.setNickname(user.getUsername()); // 昵称默认等于用户名
        user.setGender(0); // 性别默认未知
        user.setStatus(1); // 账号默认正常

        // 5. 保存用户
        userMapper.insert(user);

        // 6. 初始化用户个性化设置（关联当前用户ID）
        UserSetting setting = new UserSetting();
        setting.setUserId(user.getId());
        setting.setDefaultNotePrivacy(1); // 默认仅自己可见
        setting.setNoteTheme("light");    // 默认浅色主题
        setting.setFontSize(2);           // 默认字体大小
        setting.setSyncSwitch(1);         // 开启自动同步
        setting.setRemindSwitch(1);       // 开启消息提醒
        userSettingMapper.insert(setting);

        return Result.success("注册成功");
    }

    /**
     * 用户登录：1. 校验用户名 2. 校验密码 3. 返回用户信息（隐藏密码）
     */
    @Override
    public Result<Map> login(String username, String password) {

        // 验证用户名和密码（Spring Security 自动匹配加密后的密码）
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        // 2. 验证通过，生成 Token
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        String token = jwtUtil.generateToken(userDetails);

        // 3. 返回 Token（前端需存储 Token，后续请求携带）
        Map<String, String> resultMap = new HashMap<>();
        resultMap.put("token", token);
        resultMap.put("tokenPrefix", "Bearer"); // 告知前端 Token 前缀
        return Result.success(resultMap);
    }

    /**
     * 根据ID查询用户信息
     */
    @Override
    public Result<User> getUserById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null || user.getDeletedAt() != null) {
            return Result.error("用户不存在");
        }
        user.setPassword(null); // 隐藏密码
        return Result.success(user);
    }
}
