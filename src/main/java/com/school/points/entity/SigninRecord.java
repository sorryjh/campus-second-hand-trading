package com.school.points.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("signin_record")
public class SigninRecord {
    private Long id;
    private Long userId;
    private LocalDate signinDate;
    private Integer rewardPoints;
    private Integer continuousDays;
    private LocalDateTime createTime;
}
