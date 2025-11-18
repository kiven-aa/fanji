package com.fanji.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 笔记表
 * </p>
 *
 * @author zjf
 * @since 2025-11-18
 */
@Getter
@Setter
@Schema(name = "Note", description = "笔记表")
public class Note implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "笔记ID（主键）")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "关联用户ID（外键，关联user表id）")
    private Long userId;

    @Schema(description = "笔记标题")
    private String title;

    @Schema(description = "笔记内容（富文本，存储HTML）")
    private String content;

    @Schema(description = "是否为草稿（0=正式笔记，1=草稿）")
    private Byte isDraft;

    @Schema(description = "逻辑删除（0=未删除，1=已删除）")
    private Byte isDeleted;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "查看次数")
    private Integer viewCount;
}
