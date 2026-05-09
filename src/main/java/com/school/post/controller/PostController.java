package com.school.post.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.school.collect.entity.Collect;
import com.school.collect.service.CollectService;
import com.school.common.Result;
import com.school.post.entity.Post;
import com.school.comment.service.PostCommentService;
import com.school.post.service.PostService;
import com.school.post.vo.PostListVO;
import com.school.post.vo.PostVO;
import com.school.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/post")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private PostCommentService postCommentService;

    @Autowired
    private CollectService collectService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/list")
    public Result<Page<PostListVO>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) String keyword) {
        Page<PostListVO> result = postService.getPostList(page, size, type, keyword);
        return Result.success(result);
    }

    @GetMapping("/detail/{id}")
    public Result<PostVO> detail(@PathVariable Long id) {
        PostVO post = postService.getPostDetail(id);
        return Result.success(post);
    }

    @PostMapping("/publish")
    public Result<Void> publish(@RequestBody Post post, @RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) {
            return Result.error(401, "请先登录");
        }
        String actualToken = token.replace("Bearer ", "");
        Long userId = jwtUtil.getUserId(actualToken);
        if (userId == null) {
            return Result.error(401, "登录已过期，请重新登录");
        }
        post.setUserId(userId);
        postService.publishPost(post);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        postService.deletePost(id);
        return Result.success();
    }

    @GetMapping("/my")
    public Result<Page<PostListVO>> myPosts(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestHeader(value = "Authorization", required = false) String token) {
        Long userId = null;
        if (token != null && !token.isEmpty()) {
            String actualToken = token.replace("Bearer ", "");
            userId = jwtUtil.getUserId(actualToken);
        }
        if (userId == null) {
            return Result.success(new Page<>(page, size));
        }
        Page<PostListVO> result = postService.getUserPosts(userId, page, size);
        return Result.success(result);
    }

    @GetMapping("/comments/{postId}")
    public Result<List<Map<String, Object>>> getComments(@PathVariable Long postId) {
        List<Map<String, Object>> comments = postCommentService.getPostComments(postId);
        return Result.success(comments);
    }

    @PostMapping("/comment")
    public Result<Void> addComment(@RequestBody Map<String, Object> body,
                                   @RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) {
            return Result.error(401, "请先登录");
        }
        String actualToken = token.replace("Bearer ", "");
        Long userId = jwtUtil.getUserId(actualToken);
        if (userId == null) {
            return Result.error(401, "登录已过期");
        }
        Long postId = Long.valueOf(body.get("postId").toString());
        String content = (String) body.get("content");
        Long parentId = body.get("parentId") != null ? Long.valueOf(body.get("parentId").toString()) : null;
        if (content == null || content.trim().isEmpty()) {
            return Result.error(400, "评论内容不能为空");
        }
        postCommentService.addComment(postId, userId, content.trim(), parentId);
        return Result.success();
    }

    @DeleteMapping("/comment/{id}")
    public Result<Void> deleteComment(@PathVariable Long id,
                                      @RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) {
            return Result.error(401, "请先登录");
        }
        String actualToken = token.replace("Bearer ", "");
        Long userId = jwtUtil.getUserId(actualToken);
        if (userId == null) {
            return Result.error(401, "登录已过期");
        }
        postCommentService.deleteComment(id, userId);
        return Result.success();
    }

    @GetMapping("/collect/check")
    public Result<Boolean> checkCollect(@RequestParam Long postId,
                                        @RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) {
            return Result.success(false);
        }
        String actualToken = token.replace("Bearer ", "");
        Long userId = jwtUtil.getUserId(actualToken);
        if (userId == null) {
            return Result.success(false);
        }
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getUserId, userId).eq(Collect::getPostId, postId);
        Collect collect = collectService.getOne(wrapper);
        return Result.success(collect != null);
    }

    @PostMapping("/collect/add")
    public Result<Void> addCollect(@RequestParam Long postId,
                                   @RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) {
            return Result.error(401, "请先登录");
        }
        String actualToken = token.replace("Bearer ", "");
        Long userId = jwtUtil.getUserId(actualToken);
        if (userId == null) {
            return Result.error(401, "登录已过期");
        }
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getUserId, userId).eq(Collect::getPostId, postId);
        Collect exist = collectService.getOne(wrapper);
        if (exist != null) {
            return Result.success();
        }
        Collect collect = new Collect();
        collect.setUserId(userId);
        collect.setPostId(postId);
        collectService.save(collect);
        return Result.success();
    }

    @PostMapping("/collect/cancel")
    public Result<Void> cancelCollect(@RequestParam Long postId,
                                      @RequestHeader(value = "Authorization", required = false) String token) {
        if (token == null || token.isEmpty()) {
            return Result.error(401, "请先登录");
        }
        String actualToken = token.replace("Bearer ", "");
        Long userId = jwtUtil.getUserId(actualToken);
        if (userId == null) {
            return Result.error(401, "登录已过期");
        }
        LambdaQueryWrapper<Collect> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Collect::getUserId, userId).eq(Collect::getPostId, postId);
        collectService.remove(wrapper);
        return Result.success();
    }
}
