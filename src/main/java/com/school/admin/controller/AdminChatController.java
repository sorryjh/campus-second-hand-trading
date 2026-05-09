package com.school.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.school.chat.entity.Conversation;
import com.school.chat.entity.Message;
import com.school.chat.service.ConversationService;
import com.school.chat.service.MessageService;
import com.school.common.Result;
import com.school.user.entity.User;
import com.school.user.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminChatController {

    @Autowired
    private ConversationService conversationService;

    @Autowired
    private MessageService messageService;

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/chats")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<Conversation> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Conversation::getLastTime);

        Page<Conversation> convPage = conversationService.page(new Page<>(page, size), wrapper);

        Page<Map<String, Object>> voPage = new Page<>(convPage.getCurrent(), convPage.getSize(), convPage.getTotal());
        List<Map<String, Object>> records = convPage.getRecords().stream().map(conv -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", conv.getId());
            map.put("user1Id", conv.getUser1Id());
            map.put("user2Id", conv.getUser2Id());
            map.put("goodsId", conv.getGoodsId());
            map.put("lastMessage", conv.getLastMessage());
            map.put("lastTime", conv.getLastTime());
            map.put("createTime", conv.getCreateTime());

            User user1 = userMapper.selectById(conv.getUser1Id());
            if (user1 != null) {
                map.put("user1Name", user1.getNickname());
                map.put("user1Avatar", user1.getAvatar());
            }
            User user2 = userMapper.selectById(conv.getUser2Id());
            if (user2 != null) {
                map.put("user2Name", user2.getNickname());
                map.put("user2Avatar", user2.getAvatar());
            }
            return map;
        }).toList();
        voPage.setRecords(records);

        return Result.success(voPage);
    }

    @GetMapping("/chat/messages/{id}")
    public Result<List<Message>> messages(@PathVariable Long id) {
        List<Message> messages = messageService.getConversationMessages(id);
        return Result.success(messages);
    }
}
