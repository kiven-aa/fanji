package com.fanji.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fanji.entity.User;
import org.springframework.stereotype.Repository;

/**
 * 用户Mapper（数据库访问层）
 */
@Repository
public interface UserMapper extends BaseMapper<User> {
    // 无需写额外方法，BaseMapper 已提供：insert、deleteById、updateById、selectById、selectList 等
}