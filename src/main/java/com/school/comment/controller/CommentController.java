package com.school.comment.controller;

import com.school.comment.service.CommentService;
import com.school.common.Result;
import com.school.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> list(@RequestParam Long goodsId) {
        List<Map<String, Object>> comments = commentService.getGoodsComments(goodsId);
        return Result.success(comments);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Map<String, Object> body,
                            @RequestHeader(value = "Authorization", required = false) String token) {
        Long goodsId = Long.valueOf(body.get("goodsId").toString());
        String content = body.get("content").toString();

        Long userId = null;
        if (token != null && !token.isEmpty()) {
            String actualToken = token.replace("Bearer ", "");
            userId = jwtUtil.getUserId(actualToken);
        }
        if (userId == null) {
            return Result.error(401, "请先登录");
        }

        commentService.addGoodsComment(goodsId, userId, content);
        return Result.success();
    }
}
