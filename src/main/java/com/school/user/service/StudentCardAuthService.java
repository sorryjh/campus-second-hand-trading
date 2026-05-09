package com.school.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.school.user.entity.StudentCardAuth;

public interface StudentCardAuthService extends IService<StudentCardAuth> {
    // 检查用户是否已经提交过认证申请
    boolean hasAuthApplied(String openid);
    
    // 检查用户是否已经认证通过
    boolean isAuthPassed(String openid);
    
    // 提交认证申请
    boolean submitAuth(String userId, String openid, String studentId, String imagePath);
    
    // 审核认证申请
    boolean auditAuth(Long id, Integer status, String remark);
}