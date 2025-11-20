package com.fanji.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fanji.entity.Note;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 笔记表 服务类
 * </p>
 *
 * @author zjf
 * @since 2025-11-18
 */
public interface NoteService extends IService<Note> {

    /**
     * // 新增/修改笔记（区分草稿和正式笔记）
     * @param note
     * @param userName
     * @return
     */
    public boolean saveOrUpdateNote(Note note, String userName);

    /**
     * 分页查询用户的笔记（未删除）
     * @param page
     * @param userName
     * @param isDraft
     * @return
     */
    public Page<Note> pageNote(Page<Note> page, String userName, Integer isDraft);

    public Note getNoteDetail(Long noteId, String userName);

    /**
     * 逻辑删除笔记（不物理删除）
     * @param noteId
     * @param userName
     * @return
     */
    public boolean removeNote(Long noteId, String userName);

}
