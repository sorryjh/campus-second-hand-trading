package com.school.comment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("comment")
public class Comment {
    private Long id;
    private Long goodsId;
    private Long userId;
    private String content;
    private Integer status;
    private java.time.LocalDateTime createTime;
}
