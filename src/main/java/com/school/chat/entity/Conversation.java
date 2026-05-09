package com.school.chat.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

@Data
@TableName("conversation")
public class Conversation {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long user1Id;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long user2Id;
    @JsonSerialize(using = ToStringSerializer.class)
    private Long goodsId;
    private String lastMessage;
    private java.time.LocalDateTime lastTime;
    private java.time.LocalDateTime createTime;
}
