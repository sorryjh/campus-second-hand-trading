package com.school.user.controller;

import com.school.common.Result;
import com.school.user.service.UserService;
import com.school.user.vo.LoginRequestVO;
import com.school.user.vo.UserInfoVO;
import com.school.user.vo.WxLoginVO;
import com.school.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<UserInfoVO> login(@RequestBody LoginRequestVO loginRequestVO) {
        try {
            UserInfoVO userInfo = userService.login(loginRequestVO.getUsername(), loginRequestVO.getPassword());
            return Result.success(userInfo);
        } catch (Exception e) {
            return Result.error(500, e.getMessage());
        }
    }

    @PostMapping("/wxLogin")
    public Result<UserInfoVO> wxLogin(@RequestBody WxLoginVO wxLoginVO) {
        try {
            UserInfoVO userInfo = userService.wxLogin(wxLoginVO);
            return Result.success(userInfo);
        } catch (Exception e) {
            return Result.error(500, "登录失败：" + e.getMessage());
        }
    }

    @GetMapping("/info")
    public Result<UserInfoVO> getUserInfo(@RequestHeader(value = "Authorization", required = false) String token) {
        try {
            if (token == null || token.isEmpty()) {
                return Result.error(401, "未登录");
            }
            
            String actualToken = token.replace("Bearer ", "");
            Long userId = jwtUtil.getUserId(actualToken);
            
            if (userId == null) {
                return Result.error(401, "token无效");
            }
            
            UserInfoVO userInfo = userService.getUserInfo(userId);
            return Result.success(userInfo);
        } catch (Exception e) {
            return Result.error(500, "获取用户信息失败：" + e.getMessage());
        }
    }

    @GetMapping("/info/{userId}")
    public Result<UserInfoVO> getUserInfoById(@PathVariable Long userId) {
        try {
            UserInfoVO userInfo = userService.getUserInfo(userId);
            return Result.success(userInfo);
        } catch (Exception e) {
            return Result.error(500, "获取用户信息失败：" + e.getMessage());
        }
    }
}
