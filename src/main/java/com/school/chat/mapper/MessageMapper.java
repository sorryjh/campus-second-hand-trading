package com.school.chat.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.school.chat.entity.Message;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}
