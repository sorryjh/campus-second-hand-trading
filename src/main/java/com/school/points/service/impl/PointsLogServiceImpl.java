package com.school.points.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.points.entity.PointsLog;
import com.school.points.mapper.PointsLogMapper;
import com.school.points.service.PointsLogService;
import org.springframework.stereotype.Service;

@Service
public class PointsLogServiceImpl extends ServiceImpl<PointsLogMapper, PointsLog> implements PointsLogService {
}
