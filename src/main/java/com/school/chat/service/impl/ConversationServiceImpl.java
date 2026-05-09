package com.school.chat.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.chat.entity.Conversation;
import com.school.chat.mapper.ConversationMapper;
import com.school.chat.service.ConversationService;
import org.springframework.stereotype.Service;

@Service
public class ConversationServiceImpl extends ServiceImpl<ConversationMapper, Conversation> implements ConversationService {

    @Override
    public Conversation findByUsers(Long user1Id, Long user2Id) {
        QueryWrapper<Conversation> wrapper = new QueryWrapper<>();
        wrapper.and(w -> w
                .and(inner -> inner.eq("user1_id", user1Id).eq("user2_id", user2Id))
                .or(inner -> inner.eq("user1_id", user2Id).eq("user2_id", user1Id))
        );
        return this.getOne(wrapper);
    }

    @Override
    public Conversation createOrGetConversation(Long user1Id, Long user2Id, Long goodsId) {
        Conversation conv = findByUsers(user1Id, user2Id);
        if (conv == null) {
            conv = new Conversation();
            Long smaller = Math.min(user1Id, user2Id);
            Long larger = Math.max(user1Id, user2Id);
            conv.setUser1Id(smaller);
            conv.setUser2Id(larger);
            conv.setGoodsId(goodsId);
            this.save(conv);
        }
        return conv;
    }
}
