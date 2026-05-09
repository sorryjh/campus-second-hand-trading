package com.school.points.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("points_log")
public class PointsLog {
    private Long id;
    private Long userId;
    private Integer points;
    private String type;
    private String description;
    private LocalDateTime createTime;
}
