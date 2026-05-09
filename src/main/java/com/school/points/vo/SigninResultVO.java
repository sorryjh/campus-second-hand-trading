package com.school.points.vo;

import lombok.Data;

@Data
public class SigninResultVO {
    private Boolean success;
    private String message;
    private Integer points;
    private Integer totalPoints;
    private Integer continuousDays;
    private Integer totalDays;
    private Boolean hasSignedToday;
}
