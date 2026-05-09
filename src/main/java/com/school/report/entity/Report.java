package com.school.report.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("report")
public class Report {
    private Long id;
    private Integer type;
    private Long targetId;
    private Long userId;
    private String content;
    private Integer status;
    private java.time.LocalDateTime createTime;
    private java.time.LocalDateTime handleTime;
}
