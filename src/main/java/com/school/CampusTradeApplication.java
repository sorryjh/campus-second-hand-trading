package com.school;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan({
    "com.school.banner.mapper",
    "com.school.user.mapper",
    "com.school.school.mapper",
    "com.school.goods.mapper",
    "com.school.collect.mapper",
    "com.school.comment.mapper",
    "com.school.post.mapper",
    "com.school.report.mapper",
    "com.school.points.mapper",
    "com.school.chat.mapper",
    "com.school.study.mapper",
    "com.school.order.mapper"
})
public class CampusTradeApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampusTradeApplication.class, args);
    }
}
