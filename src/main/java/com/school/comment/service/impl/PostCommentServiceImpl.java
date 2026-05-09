package com.school.comment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.comment.entity.PostComment;
import com.school.comment.mapper.PostCommentMapper;
import com.school.comment.service.PostCommentService;
import com.school.post.entity.Post;
import com.school.post.service.PostService;
import com.school.user.entity.User;
import com.school.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PostCommentServiceImpl extends ServiceImpl<PostCommentMapper, PostComment> implements PostCommentService {

    @Autowired
    private UserService userService;

    @Autowired
    private PostService postService;

    @Override
    public List<Map<String, Object>> getPostComments(Long postId) {
        LambdaQueryWrapper<PostComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PostComment::getPostId, postId)
               .eq(PostComment::getStatus, 1)
               .orderByAsc(PostComment::getCreateTime);
        List<PostComment> comments = this.list(wrapper);

        if (comments.isEmpty()) {
            return Collections.emptyList();
        }

        Set<Long> userIds = comments.stream()
                .map(PostComment::getUserId)
                .collect(Collectors.toSet());
        Map<Long, User> userMap = new HashMap<>();
        for (Long uid : userIds) {
            User user = userService.getById(uid);
            if (user != null) {
                userMap.put(uid, user);
            }
        }

        List<Map<String, Object>> result = new ArrayList<>();
        Map<Long, Map<String, Object>> commentMap = new HashMap<>();

        for (PostComment comment : comments) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", comment.getId());
            map.put("postId", comment.getPostId());
            map.put("userId", comment.getUserId());
            map.put("parentId", comment.getParentId());
            map.put("content", comment.getContent());
            map.put("createTime", comment.getCreateTime() != null ? comment.getCreateTime().toString() : null);

            User user = userMap.get(comment.getUserId());
            if (user != null) {
                map.put("nickname", user.getNickname());
                map.put("avatar", user.getAvatar());
            }

            map.put("replies", new ArrayList<>());
            commentMap.put(comment.getId(), map);

            if (comment.getParentId() == null || comment.getParentId() == 0) {
                result.add(map);
            } else {
                Map<String, Object> parent = commentMap.get(comment.getParentId());
                if (parent != null) {
                    @SuppressWarnings("unchecked")
                    List<Map<String, Object>> replies = (List<Map<String, Object>>) parent.get("replies");
                    replies.add(map);
                } else {
                    result.add(map);
                }
            }
        }

        return result;
    }

    @Override
    public void addComment(Long postId, Long userId, String content, Long parentId) {
        Post post = postService.getById(postId);
        if (post == null) {
            throw new RuntimeException("帖子不存在");
        }
        PostComment comment = new PostComment();
        comment.setPostId(postId);
        comment.setUserId(userId);
        comment.setContent(content);
        comment.setParentId(parentId != null ? parentId : 0L);
        comment.setStatus(1);
        this.save(comment);

        post.setCommentCount(post.getCommentCount() + 1);
        postService.updateById(post);
    }

    @Override
    public void deleteComment(Long id, Long userId) {
        PostComment comment = this.getById(id);
        if (comment == null) {
            throw new RuntimeException("评论不存在");
        }
        if (!comment.getUserId().equals(userId)) {
            throw new RuntimeException("只能删除自己的评论");
        }
        this.removeById(id);

        Post post = postService.getById(comment.getPostId());
        if (post != null && post.getCommentCount() > 0) {
            post.setCommentCount(post.getCommentCount() - 1);
            postService.updateById(post);
        }
    }
}
