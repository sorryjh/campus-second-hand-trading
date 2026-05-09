package com.school.admin.vo;

import lombok.Data;

@Data
public class AdminStatVO {
    private Integer userCount;
    private Integer goodsCount;
    private Integer postCount;
    private Integer commentCount;
    private Integer reportCount;
    private Integer orderCount;
    private Double totalAmount;
    private Integer todayOrders;
    private Double todayAmount;
    private Integer todayNewUsers;
    private Integer todayNewGoods;
    private Integer todayActiveUsers;
}
