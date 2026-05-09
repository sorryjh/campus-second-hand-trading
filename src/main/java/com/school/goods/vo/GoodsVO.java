package com.school.goods.vo;

import lombok.Data;

@Data
public class GoodsVO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer categoryId;
    private String categoryName;
    private Long userId;
    private String username;
    private String avatar;
    private Long schoolId;
    private String schoolName;
    private String[] images;
    private Integer status;
    private Integer viewCount;
    private java.time.LocalDateTime createTime;
}
