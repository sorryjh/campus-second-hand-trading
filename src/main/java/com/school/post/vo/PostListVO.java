package com.school.post.vo;

import lombok.Data;

@Data
public class PostListVO {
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
    private String mainImage;
    private String images;
    private String location;
    private Integer auditStatus;
    private Integer viewCount;
    private Integer commentCount;
    private java.time.LocalDateTime createTime;
}
