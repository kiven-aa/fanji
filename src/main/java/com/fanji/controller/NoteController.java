package com.fanji.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fanji.entity.Note;
import com.fanji.service.NoteService;
import com.fanji.util.JwtUtil;
import com.fanji.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 笔记表 前端控制器
 * </p>
 *
 * @author zjf
 * @since 2025-11-18
 */
@RestController
@RequestMapping("/note")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @Autowired
    private JwtUtil jwtUtil;

    // 新增/修改笔记
    @PostMapping("/save")
    public Result saveOrUpdate(@RequestBody Note note, @RequestHeader("Authorization") String token) {
        jwtUtil.getUsername(token);
        boolean success = noteService.saveOrUpdateNote(note, jwtUtil.getUsername(token));
        return success ? Result.success("操作成功") : Result.error("操作失败");
    }

    // 分页查询笔记
    @GetMapping("/page")
    public Result<Page<Note>> pageNote(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer isDraft,
            @RequestHeader("Authorization") String token) {
        String username = jwtUtil.getUsername(token);
        Page<Note> page = noteService.pageNote(new Page<>(pageNum, pageSize), username, isDraft);
        return Result.success(page);
    }

    // 删除笔记
    @GetMapping("/delete/{noteId}")
    public Result deleteNote(@PathVariable Long noteId, @RequestHeader("Authorization") String token) {
        String username = jwtUtil.getUsername(token);
        boolean success = noteService.removeNote(noteId, username);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }

    // 查看笔记详情
    @GetMapping("/{noteId}")
    public Result<Note> getNoteDetail(@PathVariable Long noteId, @RequestHeader("Authorization") String token) {
        String username = jwtUtil.getUsername(token);
        return Result.success(noteService.getNoteDetail(noteId, username));
    }
}
