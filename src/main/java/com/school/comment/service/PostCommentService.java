package com.school.comment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.school.comment.entity.PostComment;

import java.util.List;
import java.util.Map;

public interface PostCommentService extends IService<PostComment> {
    List<Map<String, Object>> getPostComments(Long postId);
    void addComment(Long postId, Long userId, String content, Long parentId);
    void deleteComment(Long id, Long userId);
}
