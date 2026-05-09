package com.school.chat.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.school.chat.entity.Message;

import java.util.List;

public interface MessageService extends IService<Message> {
    List<Message> getConversationMessages(Long conversationId);

    Message sendMessage(Long conversationId, Long senderId, Long receiverId, String content);

    int getUnreadCount(Long conversationId, Long userId);

    void markAsRead(Long conversationId, Long userId);
}
