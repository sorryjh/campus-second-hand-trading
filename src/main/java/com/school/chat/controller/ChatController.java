package com.school.chat.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.school.chat.entity.Conversation;
import com.school.chat.entity.Message;
import com.school.chat.service.ConversationService;
import com.school.chat.service.MessageService;
import com.school.common.Result;
import com.school.common.ResultCodeEnum;
import com.school.goods.entity.Goods;
import com.school.goods.service.GoodsService;
import com.school.user.entity.User;
import com.school.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ConversationService conversationService;

    @Autowired
    private MessageService messageService;

    @Autowired
    private UserService userService;

    @Autowired
    private GoodsService goodsService;

    @PostMapping("/conversation")
    public Result<?> createConversation(@RequestBody Map<String, Long> params) {
        Long user1Id = params.get("user1Id");
        Long user2Id = params.get("user2Id");
        Long goodsId = params.get("goodsId");

        if (user1Id == null || user2Id == null) {
            return Result.error(ResultCodeEnum.PARAM_ERROR);
        }

        Conversation conv = conversationService.createOrGetConversation(user1Id, user2Id, goodsId);
        return Result.success(conv);
    }

    @GetMapping("/conversations/{userId}")
    public Result<?> getConversations(@PathVariable Long userId) {
        QueryWrapper<Conversation> wrapper = new QueryWrapper<>();
        wrapper.eq("user1_id", userId).or().eq("user2_id", userId);
        wrapper.orderByDesc("last_time");
        List<Conversation> conversations = conversationService.list(wrapper);

        List<Map<String, Object>> result = new ArrayList<>();
        for (Conversation conv : conversations) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", conv.getId());
            item.put("goodsId", conv.getGoodsId());
            item.put("lastMessage", conv.getLastMessage());
            item.put("lastTime", conv.getLastTime());
            item.put("createTime", conv.getCreateTime());

            Long otherUserId = conv.getUser1Id().equals(userId) ? conv.getUser2Id() : conv.getUser1Id();
            User otherUser = userService.getById(otherUserId);
            if (otherUser != null) {
                item.put("otherUserId", otherUser.getId());
                item.put("otherNickname", otherUser.getNickname());
                item.put("otherAvatar", otherUser.getAvatar());
            } else {
                item.put("otherUserId", otherUserId);
                item.put("otherNickname", "用户" + otherUserId);
                item.put("otherAvatar", "https://placehold.co/100x100");
            }

            if (conv.getGoodsId() != null) {
                Goods goods = goodsService.getById(conv.getGoodsId());
                if (goods != null) {
                    item.put("goodsName", goods.getName());
                    item.put("goodsImage", goods.getImages() != null ? goods.getImages().split(",")[0] : null);
                }
            }

            int unreadCount = messageService.getUnreadCount(conv.getId(), userId);
            item.put("unreadCount", unreadCount);

            result.add(item);
        }

        return Result.success(result);
    }

    @GetMapping("/messages/{conversationId}")
    public Result<?> getMessages(@PathVariable Long conversationId) {
        List<Message> messages = messageService.getConversationMessages(conversationId);
        return Result.success(messages);
    }

    @PostMapping("/send")
    public Result<?> sendMessage(@RequestBody Map<String, Object> params) {
        Long conversationId = Long.parseLong(params.get("conversationId").toString());
        Long senderId = Long.parseLong(params.get("senderId").toString());
        Long receiverId = Long.parseLong(params.get("receiverId").toString());
        String content = params.get("content").toString();

        Message message = messageService.sendMessage(conversationId, senderId, receiverId, content);

        Conversation conv = conversationService.getById(conversationId);
        if (conv != null) {
            conv.setLastMessage(content);
            conv.setLastTime(java.time.LocalDateTime.now());
            conversationService.updateById(conv);
        }

        return Result.success(message);
    }

    @PostMapping("/read")
    public Result<?> markAsRead(@RequestBody Map<String, Long> params) {
        Long conversationId = params.get("conversationId");
        Long userId = params.get("userId");

        if (conversationId == null || userId == null) {
            return Result.error(ResultCodeEnum.PARAM_ERROR);
        }

        messageService.markAsRead(conversationId, userId);
        return Result.success("标记已读成功");
    }

    @GetMapping("/unread/{userId}")
    public Result<?> getTotalUnreadCount(@PathVariable Long userId) {
        QueryWrapper<Conversation> wrapper = new QueryWrapper<>();
        wrapper.eq("user1_id", userId).or().eq("user2_id", userId);
        List<Conversation> conversations = conversationService.list(wrapper);

        int totalUnread = 0;
        for (Conversation conv : conversations) {
            totalUnread += messageService.getUnreadCount(conv.getId(), userId);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("totalUnread", totalUnread);
        return Result.success(result);
    }

    @GetMapping("/history")
    public Result<?> getChatHistory(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String otherUserId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer size
    ) {
        if (userId == null || userId.isEmpty() || "undefined".equals(userId) ||
            otherUserId == null || otherUserId.isEmpty() || "undefined".equals(otherUserId)) {
            return Result.success(new HashMap<String, Object>() {{
                put("conversation", null);
                put("messages", List.of());
            }});
        }

        Long userIdLong = Long.parseLong(userId);
        Long otherUserIdLong = Long.parseLong(otherUserId);

        Conversation conv = conversationService.findByUsers(userIdLong, otherUserIdLong);
        if (conv == null) {
            return Result.success(new HashMap<String, Object>() {{
                put("conversation", null);
                put("messages", List.of());
            }});
        }

        List<Message> messages = messageService.getConversationMessages(conv.getId());

        return Result.success(new HashMap<String, Object>() {{
            put("conversation", conv);
            put("messages", messages);
        }});
    }
}
