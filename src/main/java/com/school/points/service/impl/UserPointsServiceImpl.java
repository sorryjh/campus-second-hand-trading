package com.school.points.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.points.entity.PointsLog;
import com.school.points.entity.SigninRecord;
import com.school.points.entity.UserPoints;
import com.school.points.mapper.UserPointsMapper;
import com.school.points.service.PointsLogService;
import com.school.points.service.SigninRecordService;
import com.school.points.service.UserPointsService;
import com.school.points.vo.PointsInfoVO;
import com.school.points.vo.SigninResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class UserPointsServiceImpl extends ServiceImpl<UserPointsMapper, UserPoints> implements UserPointsService {

    @Autowired
    private SigninRecordService signinRecordService;

    @Autowired
    private PointsLogService pointsLogService;

    @Override
    @Transactional
    public SigninResultVO signin(Long userId) {
        SigninResultVO result = new SigninResultVO();
        LocalDate today = LocalDate.now();

        UserPoints userPoints = this.getOne(
            new LambdaQueryWrapper<UserPoints>().eq(UserPoints::getUserId, userId)
        );

        if (userPoints == null) {
            userPoints = new UserPoints();
            userPoints.setUserId(userId);
            userPoints.setTotalPoints(0);
            userPoints.setContinuousDays(0);
            userPoints.setTotalDays(0);
            this.save(userPoints);
        }

        if (today.equals(userPoints.getLastSigninDate())) {
            result.setSuccess(false);
            result.setMessage("今天已经签到过了");
            result.setHasSignedToday(true);
            result.setTotalPoints(userPoints.getTotalPoints());
            result.setContinuousDays(userPoints.getContinuousDays());
            result.setTotalDays(userPoints.getTotalDays());
            return result;
        }

        LocalDate yesterday = today.minusDays(1);
        int continuousDays;
        if (yesterday.equals(userPoints.getLastSigninDate())) {
            continuousDays = userPoints.getContinuousDays() + 1;
        } else {
            continuousDays = 1;
        }

        int basePoints = 10;
        int bonusPoints = calculateBonusPoints(continuousDays);
        int totalPoints = basePoints + bonusPoints;

        userPoints.setTotalPoints(userPoints.getTotalPoints() + totalPoints);
        userPoints.setContinuousDays(continuousDays);
        userPoints.setTotalDays(userPoints.getTotalDays() + 1);
        userPoints.setLastSigninDate(today);
        this.updateById(userPoints);

        SigninRecord record = new SigninRecord();
        record.setUserId(userId);
        record.setSigninDate(today);
        record.setRewardPoints(totalPoints);
        record.setContinuousDays(continuousDays);
        signinRecordService.save(record);

        PointsLog log = new PointsLog();
        log.setUserId(userId);
        log.setPoints(totalPoints);
        log.setType("signin");
        log.setDescription("签到奖励" + (continuousDays > 1 ? "(连续" + continuousDays + "天)" : ""));
        pointsLogService.save(log);

        result.setSuccess(true);
        result.setMessage("签到成功");
        result.setPoints(totalPoints);
        result.setTotalPoints(userPoints.getTotalPoints());
        result.setContinuousDays(continuousDays);
        result.setTotalDays(userPoints.getTotalDays());
        result.setHasSignedToday(true);
        return result;
    }

    @Override
    public PointsInfoVO getPointsInfo(Long userId) {
        UserPoints userPoints = this.getOne(
            new LambdaQueryWrapper<UserPoints>().eq(UserPoints::getUserId, userId)
        );

        PointsInfoVO vo = new PointsInfoVO();
        if (userPoints == null) {
            vo.setTotalPoints(0);
            vo.setContinuousDays(0);
            vo.setTotalDays(0);
            vo.setHasSignedToday(false);
            vo.setLastSigninDate(null);
        } else {
            vo.setTotalPoints(userPoints.getTotalPoints());
            vo.setContinuousDays(userPoints.getContinuousDays());
            vo.setTotalDays(userPoints.getTotalDays());
            LocalDate today = LocalDate.now();
            vo.setHasSignedToday(today.equals(userPoints.getLastSigninDate()));
            vo.setLastSigninDate(userPoints.getLastSigninDate() != null ? 
                userPoints.getLastSigninDate().toString() : null);
        }
        return vo;
    }

    @Override
    @Transactional
    public void addPoints(Long userId, Integer points, String type, String description) {
        UserPoints userPoints = this.getOne(
            new LambdaQueryWrapper<UserPoints>().eq(UserPoints::getUserId, userId)
        );

        if (userPoints == null) {
            userPoints = new UserPoints();
            userPoints.setUserId(userId);
            userPoints.setTotalPoints(points);
            userPoints.setContinuousDays(0);
            userPoints.setTotalDays(0);
            this.save(userPoints);
        } else {
            userPoints.setTotalPoints(userPoints.getTotalPoints() + points);
            this.updateById(userPoints);
        }

        PointsLog log = new PointsLog();
        log.setUserId(userId);
        log.setPoints(points);
        log.setType(type);
        log.setDescription(description);
        pointsLogService.save(log);
    }

    private int calculateBonusPoints(int continuousDays) {
        if (continuousDays >= 60) return 600;
        if (continuousDays >= 30) return 260;
        if (continuousDays >= 15) return 120;
        if (continuousDays >= 7) return 50;
        if (continuousDays >= 3) return 20;
        return 0;
    }
}
