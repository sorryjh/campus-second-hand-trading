package com.school.report.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.report.entity.Report;
import com.school.report.mapper.ReportMapper;
import com.school.report.service.ReportService;
import org.springframework.stereotype.Service;

@Service
public class ReportServiceImpl extends ServiceImpl<ReportMapper, Report> implements ReportService {

    @Override
    public void submitReport(Report report) {
        if (report.getStatus() == null) {
            report.setStatus(0);
        }
        this.save(report);
    }
}
