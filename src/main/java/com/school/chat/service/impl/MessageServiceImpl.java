package com.school.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.chat.entity.Message;
import com.school.chat.mapper.MessageMapper;
import com.school.chat.service.MessageService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {

    @Override
    public List<Message> getConversationMessages(Long conversationId) {
        QueryWrapper<Message> wrapper = new QueryWrapper<>();
        wrapper.eq("conversation_id", conversationId);
        wrapper.orderByAsc("create_time");
        return this.list(wrapper);
    }

    @Override
    public Message sendMessage(Long conversationId, Long senderId, Long receiverId, String content) {
        Message message = new Message();
        message.setConversationId(conversationId);
        message.setSenderId(senderId);
        message.setReceiverId(receiverId);
        message.setContent(content);
        message.setType(0);
        message.setIsRead(0);
        this.save(message);
        return message;
    }

    @Override
    public int getUnreadCount(Long conversationId, Long userId) {
        QueryWrapper<Message> wrapper = new QueryWrapper<>();
        wrapper.eq("conversation_id", conversationId)
                .eq("receiver_id", userId)
                .eq("is_read", 0);
        return (int) this.count(wrapper);
    }

    @Override
    public void markAsRead(Long conversationId, Long userId) {
        UpdateWrapper<Message> wrapper = new UpdateWrapper<>();
        wrapper.eq("conversation_id", conversationId)
                .eq("receiver_id", userId)
                .eq("is_read", 0)
                .set("is_read", 1);
        this.update(wrapper);
    }
}
