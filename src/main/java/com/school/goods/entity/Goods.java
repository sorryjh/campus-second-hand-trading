package com.school.goods.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

@Data
@TableName("goods")
public class Goods {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;
    private String name;
    private Double price;
    private String productDescription;
    private String tradeMethod;
    private String contactInfo;
    private String itemCondition;
    private String categoryId;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long userId;
    private String schoolId;
    private String images;
    @TableLogic(value = "1", delval = "0")
    private Integer status;
    private Integer viewCount;
    private java.time.LocalDateTime createTime;
    private java.time.LocalDateTime updateTime;
}
