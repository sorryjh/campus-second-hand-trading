package com.school.post.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("post")
public class Post {
    private Long id;
    private String title;
    private String content;
    private Integer type;
    private Long userId;
    private String schoolId;
    private String images;
    private String location;
    private Double latitude;
    private Double longitude;
    private Integer auditStatus;
    private Integer status;
    private Integer viewCount;
    private Integer commentCount;
    private java.time.LocalDateTime createTime;
    private java.time.LocalDateTime updateTime;
}
