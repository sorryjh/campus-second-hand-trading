package com.school.post.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.school.post.entity.Post;
import com.school.post.vo.PostListVO;
import com.school.post.vo.PostVO;

public interface PostService extends IService<Post> {
    Page<PostListVO> getPostList(Integer page, Integer size, Integer type, String keyword);
    PostVO getPostDetail(Long id);
    void publishPost(Post post);
    void deletePost(Long id);
    Page<PostListVO> getUserPosts(Long userId, Integer page, Integer size);
    void reviewPost(Long id, Integer auditStatus);
}
