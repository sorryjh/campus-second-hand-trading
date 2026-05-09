package com.school.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.user.entity.User;
import com.school.user.mapper.UserMapper;
import com.school.user.service.UserService;
import com.school.user.vo.UserInfoVO;
import com.school.user.vo.WxLoginVO;
import com.school.util.JwtUtil;
import com.school.school.entity.School;
import com.school.school.service.SchoolService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private SchoolService schoolService;

    private static final String APP_ID = "your_app_id";
    private static final String APP_SECRET = "your_app_secret";
    private static final String JSCODE2SESSION_URL = "https://api.weixin.qq.com/sns/jscode2session?appid={appid}&secret={secret}&js_code={code}&grant_type=authorization_code";
    
    private static final boolean DEV_MODE = true;

    @Override
    public UserInfoVO wxLogin(WxLoginVO wxLoginVO) {
        String openid;
        
        if (DEV_MODE) {
            openid = "dev_openid_" + System.currentTimeMillis();
        } else {
            openid = getOpenidFromWx(wxLoginVO.getCode());
            if (openid == null) {
                throw new RuntimeException("微信登录失败，无法获取openid");
            }
        }

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getOpenid, openid);
        User user = this.getOne(queryWrapper);

        if (user == null) {
            user = new User();
            user.setOpenid(openid);
            user.setNickname(wxLoginVO.getNickname() != null ? wxLoginVO.getNickname() : "用户" + System.currentTimeMillis() % 10000);
            user.setAvatar(wxLoginVO.getAvatar() != null ? wxLoginVO.getAvatar() : "https://placehold.co/100x100");
            user.setRole(0);
            user.setStatus(1);
            user.setUsername("wx_" + System.currentTimeMillis());
            user.setPassword("");
            user.setSchoolId("hbeu");
            this.save(user);
        } else {
            if (wxLoginVO.getNickname() != null && !wxLoginVO.getNickname().isEmpty()) {
                user.setNickname(wxLoginVO.getNickname());
            }
            if (wxLoginVO.getAvatar() != null && !wxLoginVO.getAvatar().isEmpty()) {
                user.setAvatar(wxLoginVO.getAvatar());
            }
            this.updateById(user);
        }

        return buildUserInfoVO(user);
    }

    @Override
    public UserInfoVO login(String username, String password) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        User user = this.getOne(queryWrapper);

        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        String md5Password = md5(password);
        if (!md5Password.equals(user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }

        return buildUserInfoVO(user);
    }

    private String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserInfoVO getUserInfo(Long userId) {
        User user = this.getById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        return buildUserInfoVO(user);
    }

    private String getOpenidFromWx(String code) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            Map<String, String> params = new HashMap<>();
            params.put("appid", APP_ID);
            params.put("secret", APP_SECRET);
            params.put("code", code);

            String result = restTemplate.getForObject(JSCODE2SESSION_URL, String.class, params);
            
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(result);
            
            if (jsonNode.has("openid")) {
                return jsonNode.get("openid").asText();
            }
            
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return "mock_openid_" + System.currentTimeMillis();
        }
    }

    private UserInfoVO buildUserInfoVO(User user) {
        UserInfoVO userInfoVO = new UserInfoVO();
        BeanUtils.copyProperties(user, userInfoVO);
        String token = jwtUtil.generateToken(user.getId(), user.getOpenid());
        userInfoVO.setToken(token);
        if (user.getSchoolId() != null) {
            School school = schoolService.getById(user.getSchoolId());
            if (school != null) {
                userInfoVO.setSchoolName(school.getName());
            }
        }
        return userInfoVO;
    }
    
    @Override
    public boolean updateAuthStatus(String openid, boolean isAuth) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getOpenid, openid);
        User user = getOne(queryWrapper);
        if (user == null) {
            return false;
        }
        user.setIsAuth(isAuth);
        return updateById(user);
    }
}
