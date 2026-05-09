package com.school.points.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("user_points")
public class UserPoints {
    private Long id;
    private Long userId;
    private Integer totalPoints;
    private Integer continuousDays;
    private Integer totalDays;
    private LocalDate lastSigninDate;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
