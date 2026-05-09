package com.school.order.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

@Data
@TableName("`orders`")
public class Order {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;
    private String orderNo;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long goodsId;
    private String goodsName;
    private String goodsImage;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long buyerId;
    private String buyerName;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long sellerId;
    private String sellerName;
    private Double price;
    private Integer status;
    private String remark;
    private String contactInfo;
    private java.time.LocalDateTime createTime;
    private java.time.LocalDateTime updateTime;
}
