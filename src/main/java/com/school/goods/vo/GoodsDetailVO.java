package com.school.goods.vo;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GoodsDetailVO {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;
    private String name;
    private Double price;
    private String productDescription;
    private String tradeMethod;
    private String contactInfo;
    private String itemCondition;
    private String categoryId;
    private String categoryName;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long userId;
    private String schoolId;
    private String schoolName;
    private String images;
    private Integer status;
    private Integer viewCount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String sellerNickname;
    private String sellerAvatar;
}
