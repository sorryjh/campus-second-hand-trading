package com.school.post.vo;

import lombok.Data;

@Data
public class PostVO {
    private Long id;
    private String title;
    private String content;
    private Integer type;
    private String typeName;
    private Long userId;
    private String username;
    private String avatar;
    private Long schoolId;
    private String schoolName;
    private String[] images;
    private String location;
    private Double latitude;
    private Double longitude;
    private Integer auditStatus;
    private Integer viewCount;
    private Integer commentCount;
    private java.time.LocalDateTime createTime;
}
