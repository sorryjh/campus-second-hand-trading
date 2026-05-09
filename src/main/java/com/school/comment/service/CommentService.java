package com.school.comment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.school.comment.entity.Comment;

import java.util.List;
import java.util.Map;

public interface CommentService extends IService<Comment> {
    List<Map<String, Object>> getGoodsComments(Long goodsId);
    void addGoodsComment(Long goodsId, Long userId, String content);
}
