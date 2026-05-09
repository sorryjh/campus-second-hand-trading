package com.school.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.school.common.Result;
import com.school.post.entity.Post;
import com.school.post.service.PostService;
import com.school.post.service.impl.PostServiceImpl;
import com.school.post.vo.PostListVO;
import com.school.user.entity.User;
import com.school.user.mapper.UserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/posts")
public class AdminPostController {

    @Autowired
    private PostService postService;

    @Autowired
    private UserMapper userMapper;

    @GetMapping("")
    public Result<Page<PostListVO>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) Integer auditStatus) {
        LambdaQueryWrapper<Post> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(Post::getTitle, keyword).or().like(Post::getContent, keyword));
        }
        if (type != null) {
            wrapper.eq(Post::getType, type);
        }
        if (auditStatus != null) {
            wrapper.eq(Post::getAuditStatus, auditStatus);
        }
        wrapper.orderByDesc(Post::getCreateTime);

        Page<Post> postPage = postService.page(new Page<>(page, size), wrapper);
        Page<PostListVO> voPage = new Page<>(postPage.getCurrent(), postPage.getSize(), postPage.getTotal());

        String[] typeNames = PostServiceImpl.TYPE_NAMES;

        List<PostListVO> records = postPage.getRecords().stream().map(post -> {
            PostListVO vo = new PostListVO();
            BeanUtils.copyProperties(post, vo);
            vo.setTypeName(post.getType() > 0 && post.getType() < typeNames.length ? typeNames[post.getType()] : "其他");
            User user = userMapper.selectById(post.getUserId());
            if (user != null) {
                vo.setUsername(user.getNickname());
                vo.setAvatar(user.getAvatar());
            }
            if (post.getImages() != null && !post.getImages().isEmpty()) {
                vo.setMainImage(post.getImages().split(",")[0]);
            }
            return vo;
        }).toList();

        voPage.setRecords(records);
        return Result.success(voPage);
    }

    @PutMapping("/{id}/review")
    public Result<Void> review(@PathVariable Long id, @RequestParam Integer auditStatus) {
        postService.reviewPost(id, auditStatus);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        postService.removeById(id);
        return Result.success();
    }
}
