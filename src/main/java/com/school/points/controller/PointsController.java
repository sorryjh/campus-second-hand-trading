package com.school.points.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.school.common.Result;
import com.school.points.entity.PointsLog;
import com.school.points.entity.UserPoints;
import com.school.points.service.PointsLogService;
import com.school.points.service.UserPointsService;
import com.school.points.vo.PointsInfoVO;
import com.school.points.vo.SigninResultVO;
import com.school.user.entity.User;
import com.school.user.mapper.UserMapper;
import com.school.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/points")
public class PointsController {

    @Autowired
    private UserPointsService userPointsService;

    @Autowired
    private PointsLogService pointsLogService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/signin")
    public Result<SigninResultVO> signin(@RequestHeader(value = "Authorization", required = false) String token) {
        try {
            Long userId = 1L;
            if (token != null && !token.isEmpty()) {
                String actualToken = token.replace("Bearer ", "");
                Long tokenUserId = jwtUtil.getUserId(actualToken);
                if (tokenUserId != null) {
                    userId = tokenUserId;
                }
            }
            SigninResultVO result = userPointsService.signin(userId);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(500, "签到失败：" + e.getMessage());
        }
    }

    @GetMapping("/info")
    public Result<PointsInfoVO> getPointsInfo(@RequestHeader(value = "Authorization", required = false) String token) {
        try {
            Long userId = 1L;
            if (token != null && !token.isEmpty()) {
                String actualToken = token.replace("Bearer ", "");
                Long tokenUserId = jwtUtil.getUserId(actualToken);
                if (tokenUserId != null) {
                    userId = tokenUserId;
                }
            }
            PointsInfoVO info = userPointsService.getPointsInfo(userId);
            return Result.success(info);
        } catch (Exception e) {
            return Result.error(500, "获取积分信息失败：" + e.getMessage());
        }
    }

    @GetMapping("/rank")
    public Result<List<Map<String, Object>>> rank() {
        LambdaQueryWrapper<UserPoints> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(UserPoints::getTotalPoints);
        wrapper.last("LIMIT 10");
        List<UserPoints> topList = userPointsService.list(wrapper);

        List<Map<String, Object>> result = topList.stream().map(up -> {
            Map<String, Object> map = new HashMap<>();
            map.put("userId", up.getUserId());
            map.put("totalPoints", up.getTotalPoints());
            map.put("continuousDays", up.getContinuousDays());
            map.put("totalDays", up.getTotalDays());
            map.put("lastSigninDate", up.getLastSigninDate() != null ? up.getLastSigninDate().toString() : null);
            User user = userMapper.selectById(up.getUserId());
            if (user != null) {
                map.put("nickname", user.getNickname());
                map.put("avatar", user.getAvatar());
            }
            return map;
        }).toList();

        return Result.success(result);
    }

    @GetMapping("/logs/{userId}")
    public Result<List<PointsLog>> logs(@PathVariable Long userId) {
        LambdaQueryWrapper<PointsLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PointsLog::getUserId, userId).orderByDesc(PointsLog::getCreateTime);
        List<PointsLog> logs = pointsLogService.list(wrapper);
        return Result.success(logs);
    }
}
