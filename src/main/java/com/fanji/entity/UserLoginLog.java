package com.fanji.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user_login_log")
public class UserLoginLog {
    @TableId(type = IdType.AUTO)
    private Long id;              // 日志ID
    private Long userId;          // 关联用户ID
    private String loginIp;       // 登录IP
    private String loginLocation; // IP所属地区
    private String loginDevice;   // 登录设备
    private Integer loginType;    // 登录类型（1-账号密码）
    private Integer loginResult;  // 登录结果（1-成功，0-失败）
    private String failReason;    // 失败原因
    private LocalDateTime loginTime; // 登录时间
}