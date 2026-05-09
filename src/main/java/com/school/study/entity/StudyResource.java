package com.school.study.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

@Data
@TableName("study_resource")
public class StudyResource {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;
    private String title;
    private String description;
    private String category;
    private String schoolId;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long userId;
    private Double price;
    private String images;
    private String fileUrl;
    private Integer viewCount;
    private Integer downloadCount;
    @TableLogic(value = "1", delval = "0")
    private Integer status;
    private java.time.LocalDateTime createTime;
    private java.time.LocalDateTime updateTime;
}
