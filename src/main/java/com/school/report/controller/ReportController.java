package com.school.report.controller;

import com.school.common.Result;
import com.school.report.entity.Report;
import com.school.report.service.ReportService;
import com.school.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Report report,
                            @RequestHeader(value = "Authorization", required = false) String token) {
        if (token != null && !token.isEmpty()) {
            String actualToken = token.replace("Bearer ", "");
            Long userId = jwtUtil.getUserId(actualToken);
            if (userId != null) {
                report.setUserId(userId);
            }
        }
        reportService.submitReport(report);
        return Result.success();
    }
}
