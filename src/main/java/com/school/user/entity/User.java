package com.school.user.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user")
public class User {
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String avatar;
    private String phone;
    private Integer role;
    private String schoolId;
    private Integer status;
    private String openid;
    private Boolean isAuth;
    private java.time.LocalDateTime createTime;
    private java.time.LocalDateTime updateTime;
}
