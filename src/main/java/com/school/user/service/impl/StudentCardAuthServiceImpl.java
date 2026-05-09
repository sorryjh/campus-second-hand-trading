package com.school.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.user.entity.StudentCardAuth;
import com.school.user.mapper.StudentCardAuthMapper;
import com.school.user.service.StudentCardAuthService;
import com.school.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentCardAuthServiceImpl extends ServiceImpl<StudentCardAuthMapper, StudentCardAuth> implements StudentCardAuthService {
    
    @Autowired
    private UserService userService;
    
    @Override
    public boolean hasAuthApplied(String openid) {
        LambdaQueryWrapper<StudentCardAuth> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StudentCardAuth::getOpenid, openid);
        return baseMapper.selectCount(queryWrapper) > 0;
    }
    
    @Override
    public boolean isAuthPassed(String openid) {
        LambdaQueryWrapper<StudentCardAuth> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StudentCardAuth::getOpenid, openid)
                   .eq(StudentCardAuth::getStatus, 1);
        return baseMapper.selectCount(queryWrapper) > 0;
    }
    
    @Override
    public boolean submitAuth(String userId, String openid, String studentId, String imagePath) {
        // 检查是否已经提交过认证申请
        if (hasAuthApplied(openid)) {
            return false;
        }
        
        // 创建认证记录
        StudentCardAuth auth = new StudentCardAuth();
        auth.setUserId(userId);
        auth.setOpenid(openid);
        auth.setStudentId(studentId);
        auth.setImagePath(imagePath);
        auth.setStatus(0); // 待审核
        
        return save(auth);
    }
    
    @Override
    public boolean auditAuth(Long id, Integer status, String remark) {
        StudentCardAuth auth = getById(id);
        if (auth == null) {
            return false;
        }
        
        // 更新认证状态
        auth.setStatus(status);
        auth.setRemark(remark);
        
        boolean result = updateById(auth);
        
        // 如果审核通过，更新用户的认证状态
        if (result && status == 1) {
            userService.updateAuthStatus(auth.getOpenid(), true);
        }
        
        return result;
    }
}