package com.school.comment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.comment.entity.Comment;
import com.school.comment.mapper.CommentMapper;
import com.school.comment.service.CommentService;
import com.school.user.entity.User;
import com.school.user.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Map<String, Object>> getGoodsComments(Long goodsId) {
        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getGoodsId, goodsId).orderByDesc(Comment::getCreateTime);
        List<Comment> comments = this.list(wrapper);

        return comments.stream().map(comment -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", comment.getId());
            map.put("goodsId", comment.getGoodsId());
            map.put("userId", comment.getUserId());
            map.put("content", comment.getContent());
            map.put("createTime", comment.getCreateTime());
            User user = userMapper.selectById(comment.getUserId());
            if (user != null) {
                map.put("username", user.getNickname());
                map.put("avatar", user.getAvatar());
            }
            return map;
        }).toList();
    }

    @Override
    public void addGoodsComment(Long goodsId, Long userId, String content) {
        Comment comment = new Comment();
        comment.setGoodsId(goodsId);
        comment.setUserId(userId);
        comment.setContent(content);
        comment.setStatus(1);
        this.save(comment);
    }
}
