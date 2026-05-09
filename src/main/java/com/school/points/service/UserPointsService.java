package com.school.points.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.school.points.entity.UserPoints;
import com.school.points.vo.PointsInfoVO;
import com.school.points.vo.SigninResultVO;

public interface UserPointsService extends IService<UserPoints> {
    SigninResultVO signin(Long userId);
    PointsInfoVO getPointsInfo(Long userId);
    void addPoints(Long userId, Integer points, String type, String description);
}
