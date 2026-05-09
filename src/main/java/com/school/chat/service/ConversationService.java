package com.school.chat.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.school.chat.entity.Conversation;

public interface ConversationService extends IService<Conversation> {
    Conversation findByUsers(Long user1Id, Long user2Id);
    
    Conversation createOrGetConversation(Long user1Id, Long user2Id, Long goodsId);
}
