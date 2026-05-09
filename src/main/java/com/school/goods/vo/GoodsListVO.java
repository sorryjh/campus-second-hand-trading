package com.school.goods.vo;

import lombok.Data;

@Data
public class GoodsListVO {
    private Long id;
    private String name;
    private Double price;
    private String mainImage;
    private Integer categoryId;
    private String categoryName;
    private Long userId;
    private String username;
    private String avatar;
    private Long schoolId;
    private String schoolName;
    private Integer viewCount;
    private java.time.LocalDateTime createTime;
}
