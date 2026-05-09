package com.school.user.controller;

import com.school.common.Result;
import com.school.service.MinioService;
import com.school.user.entity.StudentCardAuth;
import com.school.user.service.StudentCardAuthService;
import com.school.points.service.UserPointsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/student-card-auth")
public class StudentCardAuthController {
    
    @Autowired
    private StudentCardAuthService studentCardAuthService;
    
    @Autowired
    private UserPointsService userPointsService;

    @Autowired
    private MinioService minioService;

    @PostMapping("/upload")
    public Result uploadImage(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        try {
            String fileUrl = minioService.uploadFile(file, "images/student-card");
            return Result.success(fileUrl);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(500, "图片上传失败");
        }
    }
    
    // 提交认证申请
    @PostMapping("/submit")
    public Result submitAuth(@RequestParam("userId") String userId,
                           @RequestParam("openid") String openid,
                           @RequestParam("studentId") String studentId,
                           @RequestParam("imagePath") String imagePath) {
        // 检查是否已经提交过认证申请
        if (studentCardAuthService.hasAuthApplied(openid)) {
            return Result.error(500, "您已经提交过认证申请，请勿重复提交");
        }
        
        // 检查是否已经认证通过
        if (studentCardAuthService.isAuthPassed(openid)) {
            return Result.error(500, "您已经认证通过，请勿重复认证");
        }
        
        // 提交认证申请
        boolean result = studentCardAuthService.submitAuth(userId, openid, studentId, imagePath);
        if (result) {
            return Result.success("认证申请提交成功，请等待审核");
        } else {
            return Result.error(500, "认证申请提交失败");
        }
    }
    
    // OCR 自动识别学号
    @PostMapping("/ocr")
    public Result ocrStudentId(@RequestParam(value = "imagePath", required = false) String imagePath) {
        // 这里需要集成 OCR 服务，暂时返回模拟数据
        // 实际项目中需要调用 OCR API 来识别图片中的学号
        String studentId = "2022010101";
        return Result.success(studentId);
    }
    
    // 管理员审核通过 → 发积分
    @PostMapping("/audit")
    public Result auditAuth(@RequestParam("id") Long id,
                          @RequestParam("status") Integer status,
                          @RequestParam("remark") String remark) {
        // 审核认证申请
        boolean result = studentCardAuthService.auditAuth(id, status, remark);
        if (result) {
            if (status == 1) { // 审核通过
                // 发放积分
                StudentCardAuth auth = studentCardAuthService.getById(id);
                if (auth != null) {
                    // 发放 100 积分
                    userPointsService.addPoints(Long.parseLong(auth.getUserId()), 100, "认证奖励", "学生证认证通过奖励");
                }
                return Result.success("审核通过，已发放积分");
            } else {
                return Result.success("审核完成");
            }
        } else {
            return Result.error(500, "审核失败");
        }
    }
    
    // 获取用户认证状态
    @GetMapping("/status")
    public Result getAuthStatus(@RequestParam("openid") String openid) {
        boolean hasApplied = studentCardAuthService.hasAuthApplied(openid);
        boolean isPassed = studentCardAuthService.isAuthPassed(openid);
        
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("hasApplied", hasApplied);
        data.put("isPassed", isPassed);
        
        return Result.success(data);
    }
}