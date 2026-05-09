package com.school.report.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.school.report.entity.Report;

public interface ReportService extends IService<Report> {
    void submitReport(Report report);
}
