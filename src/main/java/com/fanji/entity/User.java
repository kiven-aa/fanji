package com.fanji.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@TableName("user")  // 对应数据库表名
public class User {
    @TableId(type = IdType.AUTO)  // 主键自增
    private Long id;              // 用户唯一标识
    private String username;      // 登录用户名
    private String password;      // 加密后的密码
    private String phone;         // 手机号
    private String email;         // 邮箱
    private String nickname;      // 昵称
    private String avatar;        // 头像URL
    private Integer gender;       // 性别（0-未知，1-男，2-女）
    private Integer status;       // 账号状态（0-禁用，1-正常，2-注销）
    private String lastLoginIp;   // 最后登录IP
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastLoginTime;  // 最后登录时间
    private Integer thirdPartyType;       // 第三方登录类型（0-无）
    private String thirdPartyId;          // 第三方用户ID
    private LocalDateTime createdAt;      // 创建时间（自动填充）
    private LocalDateTime updatedAt;      // 更新时间（自动填充）
    private LocalDateTime deletedAt;      // 软删除标记
    private Integer deletedFlag;       // 逻辑删除标志（0-未删除）
}