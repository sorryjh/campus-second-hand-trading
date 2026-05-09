package com.school.post.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.post.entity.Post;
import com.school.post.mapper.PostMapper;
import com.school.post.service.PostService;
import com.school.post.vo.PostListVO;
import com.school.post.vo.PostVO;
import com.school.user.entity.User;
import com.school.user.mapper.UserMapper;
import com.school.school.entity.School;
import com.school.school.mapper.SchoolMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class PostServiceImpl extends ServiceImpl<PostMapper, Post> implements PostService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private SchoolMapper schoolMapper;

    public static final String[] TYPE_NAMES = {"", "失物招领", "表白墙", "兼职信息", "社团招新", "拼车回家", "附近租房", "学习搭子", "其他"};

    @Override
    public Page<PostListVO> getPostList(Integer page, Integer size, Integer type, String keyword) {
        LambdaQueryWrapper<Post> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Post::getAuditStatus, 1);
        if (type != null) {
            wrapper.eq(Post::getType, type);
        }
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(Post::getTitle, keyword).or().like(Post::getContent, keyword));
        }
        wrapper.orderByDesc(Post::getCreateTime);

        Page<Post> postPage = this.page(new Page<>(page, size), wrapper);
        Page<PostListVO> voPage = new Page<>(postPage.getCurrent(), postPage.getSize(), postPage.getTotal());

        voPage.setRecords(postPage.getRecords().stream().map(post -> {
            PostListVO vo = new PostListVO();
            BeanUtils.copyProperties(post, vo);
            vo.setTypeName(post.getType() > 0 && post.getType() < TYPE_NAMES.length ? TYPE_NAMES[post.getType()] : "其他");
            User user = userMapper.selectById(post.getUserId());
            if (user != null) {
                vo.setUsername(user.getNickname());
                vo.setAvatar(user.getAvatar());
            }
            if (post.getImages() != null && !post.getImages().isEmpty()) {
                vo.setMainImage(post.getImages().split(",")[0]);
            }
            return vo;
        }).toList());

        return voPage;
    }

    @Override
    public PostVO getPostDetail(Long id) {
        Post post = this.getById(id);
        if (post == null) {
            throw new RuntimeException("帖子不存在");
        }
        post.setViewCount(post.getViewCount() + 1);
        this.updateById(post);

        PostVO vo = new PostVO();
        BeanUtils.copyProperties(post, vo);
        vo.setTypeName(post.getType() > 0 && post.getType() < TYPE_NAMES.length ? TYPE_NAMES[post.getType()] : "其他");

        User user = userMapper.selectById(post.getUserId());
        if (user != null) {
            vo.setUsername(user.getNickname());
            vo.setAvatar(user.getAvatar());
        }

        if (post.getImages() != null && !post.getImages().isEmpty()) {
            vo.setImages(post.getImages().split(","));
        }

        if (post.getSchoolId() != null) {
            School school = schoolMapper.selectById(post.getSchoolId());
            if (school != null) {
                vo.setSchoolName(school.getName());
            }
        }

        return vo;
    }

    @Override
    public void publishPost(Post post) {
        if (post.getViewCount() == null) post.setViewCount(0);
        if (post.getCommentCount() == null) post.setCommentCount(0);
        if (post.getAuditStatus() == null) post.setAuditStatus(0);
        if (post.getStatus() == null) post.setStatus(1);
        this.save(post);
    }

    @Override
    public void deletePost(Long id) {
        Post post = this.getById(id);
        if (post == null) {
            throw new RuntimeException("帖子不存在");
        }
        this.removeById(id);
    }

    @Override
    public Page<PostListVO> getUserPosts(Long userId, Integer page, Integer size) {
        LambdaQueryWrapper<Post> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Post::getUserId, userId);
        wrapper.orderByDesc(Post::getCreateTime);

        Page<Post> postPage = this.page(new Page<>(page, size), wrapper);
        Page<PostListVO> voPage = new Page<>(postPage.getCurrent(), postPage.getSize(), postPage.getTotal());

        voPage.setRecords(postPage.getRecords().stream().map(post -> {
            PostListVO vo = new PostListVO();
            BeanUtils.copyProperties(post, vo);
            vo.setTypeName(post.getType() > 0 && post.getType() < TYPE_NAMES.length ? TYPE_NAMES[post.getType()] : "其他");
            User user = userMapper.selectById(post.getUserId());
            if (user != null) {
                vo.setUsername(user.getNickname());
                vo.setAvatar(user.getAvatar());
            }
            if (post.getImages() != null && !post.getImages().isEmpty()) {
                vo.setMainImage(post.getImages().split(",")[0]);
            }
            return vo;
        }).toList());

        return voPage;
    }

    @Override
    public void reviewPost(Long id, Integer auditStatus) {
        Post post = this.getById(id);
        if (post == null) {
            throw new RuntimeException("帖子不存在");
        }
        post.setAuditStatus(auditStatus);
        this.updateById(post);
    }
}
