package com.school.user.vo;

import lombok.Data;

@Data
public class RegisterVO {
    private String username;
    private String password;
    private String nickname;
    private String phone;
    private Long schoolId;
}
