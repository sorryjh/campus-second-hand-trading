package com.school.collect.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("collect")
public class Collect {
    private Long id;
    private Long userId;
    private Long goodsId;
    private Long postId;
    private java.time.LocalDateTime createTime;
}
