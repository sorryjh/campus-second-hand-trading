package com.school.user.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("student_card_auth")
public class StudentCardAuth {
    private Long id;
    private String userId;
    private String openid;
    private String studentId;
    private String imagePath;
    private Integer status; // 0: 待审核, 1: 审核通过, 2: 审核拒绝
    private String remark;
    private java.time.LocalDateTime createTime;
    private java.time.LocalDateTime updateTime;
}