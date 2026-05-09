package com.school.user.vo;

import lombok.Data;

@Data
public class UserInfoVO {
    private Long id;
    private String nickname;
    private String avatar;
    private String phone;
    private Integer role;
    private String schoolId;
    private String schoolName;
    private String token;
}
