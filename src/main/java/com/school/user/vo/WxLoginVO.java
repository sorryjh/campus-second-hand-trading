package com.school.user.vo;

import lombok.Data;

@Data
public class WxLoginVO {
    private String code;
    private String nickname;
    private String avatar;
    private Integer gender;
}
