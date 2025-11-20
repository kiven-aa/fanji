package com.fanji.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fanji.entity.Note;
import com.fanji.entity.User;
import com.fanji.mapper.NoteMapper;
import com.fanji.service.NoteService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fanji.service.UserService;
import com.fanji.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * <p>
 * 笔记表 服务实现类
 * </p>
 *
 * @author zjf
 * @since 2025-11-18
 */
@Service
public class NoteServiceImpl extends ServiceImpl<NoteMapper, Note> implements NoteService {

    @Autowired
    private UserService userService;

    // 新增/修改笔记（区分草稿和正式笔记）
    @Override
    public boolean saveOrUpdateNote(Note note, String userName) {
        User user = userService.getUserByUserName(userName);
        note.setUserId(user.getId()
        ); // 关联当前登录用户ID（从Token中获取）
        if (note.getId() == null) {
            note.setCreateTime(LocalDateTime.now()); // 新建时设置创建时间
        }
        note.setUpdateTime(LocalDateTime.now()); // 每次修改更新时间
        return saveOrUpdate(note);
    }

    // 分页查询用户的笔记（未删除）
    @Override
    public Page<Note> pageNote(Page<Note> page, String userName, Integer isDraft) {
        User user = userService.getUserByUserName(userName);
        LambdaQueryChainWrapper<Note> query = lambdaQuery()
                .eq(Note::getUserId, user.getId())
                .eq(Note::getIsDeleted, 0); // 过滤已删除笔记
        if (isDraft != null) {
            query.eq(Note::getIsDraft, isDraft); // 可选：筛选草稿/正式笔记
        }
        return query.orderByDesc(Note::getUpdateTime).page(page); // 按修改时间倒序
    }

    @Override
    public Note getNoteDetail(Long noteId, String userName) {
        User user = userService.getUserByUserName(userName);
        return getOne(new LambdaQueryWrapper<Note>().eq(Note::getId, noteId).eq(Note::getUserId, user.getId()));
    }

    // 逻辑删除笔记（不物理删除）
    @Override
    public boolean removeNote(Long noteId, String userName) {
        User user = userService.getUserByUserName(userName);
        return lambdaUpdate()
                .set(Note::getIsDeleted, 1)
                .eq(Note::getId, noteId)
                .eq(Note::getUserId, user.getId()) // 确保只能删除自己的笔记
                .update();
    }

}
