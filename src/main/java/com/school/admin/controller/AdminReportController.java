package com.school.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.school.common.Result;
import com.school.report.entity.Report;
import com.school.report.service.ReportService;
import com.school.user.entity.User;
import com.school.user.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/reports")
public class AdminReportController {

    @Autowired
    private ReportService reportService;

    @Autowired
    private UserMapper userMapper;

    @GetMapping("")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Integer status) {
        LambdaQueryWrapper<Report> wrapper = new LambdaQueryWrapper<>();
        if (status != null) {
            wrapper.eq(Report::getStatus, status);
        }
        wrapper.orderByDesc(Report::getCreateTime);

        Page<Report> reportPage = reportService.page(new Page<>(page, size), wrapper);

        Page<Map<String, Object>> voPage = new Page<>(reportPage.getCurrent(), reportPage.getSize(), reportPage.getTotal());
        List<Map<String, Object>> records = reportPage.getRecords().stream().map(report -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", report.getId());
            map.put("type", report.getType());
            map.put("targetId", report.getTargetId());
            map.put("userId", report.getUserId());
            map.put("content", report.getContent());
            map.put("status", report.getStatus());
            map.put("createTime", report.getCreateTime());
            map.put("handleTime", report.getHandleTime());
            User user = userMapper.selectById(report.getUserId());
            if (user != null) {
                map.put("username", user.getNickname());
                map.put("avatar", user.getAvatar());
            }
            return map;
        }).toList();
        voPage.setRecords(records);

        return Result.success(voPage);
    }

    @PutMapping("/{id}/handle")
    public Result<Void> handle(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        Report report = reportService.getById(id);
        if (report == null) {
            return Result.error(500, "举报不存在");
        }
        Integer status = (Integer) body.get("status");
        report.setStatus(status);
        report.setHandleTime(LocalDateTime.now());
        reportService.updateById(report);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        reportService.removeById(id);
        return Result.success();
    }
}
