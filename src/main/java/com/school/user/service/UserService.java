package com.school.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.school.user.entity.User;
import com.school.user.vo.UserInfoVO;
import com.school.user.vo.WxLoginVO;

public interface UserService extends IService<User> {
    UserInfoVO wxLogin(WxLoginVO wxLoginVO);
    UserInfoVO login(String username, String password);
    UserInfoVO getUserInfo(Long userId);
    boolean updateAuthStatus(String openid, boolean isAuth);
}
