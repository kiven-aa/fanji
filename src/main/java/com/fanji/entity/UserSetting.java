package com.fanji.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user_setting")
public class UserSetting {
    @TableId(type = IdType.AUTO)
    private Long id;                  // 设置ID
    private Long userId;              // 关联用户ID
    private Integer defaultNotePrivacy; // 新建笔记默认隐私
    private String noteTheme;         // 笔记主题（light/dark）
    private Integer fontSize;         // 字体大小（1-5）
    private Integer syncSwitch;       // 自动同步开关（1-开启）
    private Integer remindSwitch;     // 消息提醒开关（1-开启）
    private LocalDateTime createdAt;  // 创建时间
    private LocalDateTime updatedAt;  // 更新时间
}
