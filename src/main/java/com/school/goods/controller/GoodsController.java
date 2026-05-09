package com.school.goods.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.school.common.Result;
import com.school.common.ResultCodeEnum;
import com.school.goods.entity.Goods;
import com.school.goods.service.GoodsService;
import com.school.goods.vo.GoodsDetailVO;
import com.school.school.entity.School;
import com.school.school.service.SchoolService;
import com.school.goods.entity.Category;
import com.school.goods.service.CategoryService;
import com.school.user.entity.User;
import com.school.user.service.UserService;
import com.school.service.MinioService;
import com.school.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/goods")
public class GoodsController {
    
    @Autowired
    private GoodsService goodsService;
    
    @Autowired
    private SchoolService schoolService;
    
    @Autowired
    private CategoryService categoryService;
    
    @Autowired
    private UserService userService;

    @Autowired
    private MinioService minioService;

    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/publish")
    public Result<?> publish(@RequestBody Goods goods,
            @RequestHeader(value = "Authorization", required = false) String token) {
        if (token != null && !token.isEmpty()) {
            String actualToken = token.replace("Bearer ", "");
            Long userId = jwtUtil.getUserId(actualToken);
            if (userId != null) {
                goods.setUserId(userId);
            }
        }
        if (goods.getUserId() == null) {
            goods.setUserId(1L);
        }
        if (goods.getStatus() == null) {
            goods.setStatus(1);
        }
        if (goods.getViewCount() == null) {
            goods.setViewCount(0);
        }
        boolean success = goodsService.save(goods);
        return success ? Result.success("发布成功") : Result.error(ResultCodeEnum.ERROR);
    }
    
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String categoryId,
            @RequestParam(required = false) String schoolId,
            @RequestParam(required = false) String keyword
    ) {
        IPage<Goods> result = goodsService.getGoodsList(page, size, categoryId, schoolId, keyword);
        return Result.success(result);
    }
    
    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Long id) {
        Goods goods = goodsService.getGoodsDetailById(id);
        if (goods != null && goods.getStatus() != null && goods.getStatus() == 1) {
            goodsService.increaseViewCount(id);
            
            GoodsDetailVO vo = new GoodsDetailVO();
            vo.setId(goods.getId());
            vo.setName(goods.getName());
            vo.setPrice(goods.getPrice());
            vo.setProductDescription(goods.getProductDescription());
            vo.setTradeMethod(goods.getTradeMethod());
            vo.setContactInfo(goods.getContactInfo());
            vo.setItemCondition(goods.getItemCondition());
            vo.setCategoryId(goods.getCategoryId());
            vo.setUserId(goods.getUserId());
            vo.setSchoolId(goods.getSchoolId());
            vo.setImages(goods.getImages());
            vo.setStatus(goods.getStatus());
            vo.setViewCount(goods.getViewCount());
            vo.setCreateTime(goods.getCreateTime());
            vo.setUpdateTime(goods.getUpdateTime());
            
            if (goods.getCategoryId() != null) {
                Category category = categoryService.getById(goods.getCategoryId());
                if (category != null) {
                    vo.setCategoryName(category.getName());
                }
            }
            
            if (goods.getSchoolId() != null) {
                School school = schoolService.getById(goods.getSchoolId());
                if (school != null) {
                    vo.setSchoolName(school.getName());
                }
            }
            
            if (goods.getUserId() != null) {
                User user = userService.getById(goods.getUserId());
                if (user != null) {
                    vo.setSellerNickname(user.getNickname());
                    vo.setSellerAvatar(user.getAvatar());
                }
            }
            
            return Result.success(vo);
        } else {
            return Result.error(ResultCodeEnum.NOT_FOUND);
        }
    }
    
    @GetMapping("/hot")
    public Result<?> hot(@RequestParam(defaultValue = "10") Integer limit) {
        List<Goods> hotGoods = goodsService.getHotGoods(limit);
        return Result.success(hotGoods);
    }
    
    @PutMapping("/update")
    public Result<?> update(@RequestBody Goods goods) {
        boolean success = goodsService.updateById(goods);
        return success ? Result.success("更新成功") : Result.error(ResultCodeEnum.ERROR);
    }
    
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        boolean success = goodsService.removeById(id);
        return success ? Result.success("删除成功") : Result.error(ResultCodeEnum.ERROR);
    }
    
    @GetMapping("/user/{userId}")
    public Result<?> userGoods(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        if (userId == null || userId <= 0) {
            return Result.error(ResultCodeEnum.PARAM_ERROR);
        }
        IPage<Goods> result = goodsService.getUserGoods(userId, page, size);
        return Result.success(result);
    }
    
    @GetMapping("/my")
    public Result<?> myGoods(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestHeader(value = "Authorization", required = false) String token
    ) {
        Long userId = null;
        if (token != null && !token.isEmpty()) {
            String actualToken = token.replace("Bearer ", "");
            userId = jwtUtil.getUserId(actualToken);
        }
        if (userId == null) {
            return Result.success(new Page<>(page, size));
        }
        IPage<Goods> result = goodsService.getUserGoods(userId, page, size);
        return Result.success(result);
    }
    
    @PostMapping("/upload")
    public Result<?> upload(@RequestParam("file") MultipartFile file) {
        try {
            String fileUrl = minioService.uploadFile(file, "images/goods");
            return Result.success(fileUrl);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(ResultCodeEnum.ERROR);
        }
    }
}
