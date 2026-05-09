package com.school.points.vo;

import lombok.Data;

@Data
public class PointsInfoVO {
    private Integer totalPoints;
    private Integer continuousDays;
    private Integer totalDays;
    private Boolean hasSignedToday;
    private String lastSigninDate;
}
