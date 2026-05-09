package com.school.collect.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.school.collect.entity.Collect;
import com.school.collect.service.CollectService;
import com.school.common.Result;
import com.school.common.ResultCodeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/collect")
public class CollectController {
    
    @Autowired
    private CollectService collectService;
    
    @GetMapping("/check")
    public Result<Boolean> check(@RequestParam Long goodsId) {
        if (goodsId == null || goodsId <= 0) {
            return Result.error(ResultCodeEnum.PARAM_ERROR);
        }
        
        Long userId = getCurrentUserId();
        if (userId == null) {
            return Result.error(ResultCodeEnum.UNAUTHORIZED);
        }
        
        QueryWrapper<Collect> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).eq("goods_id", goodsId);
        Collect collect = collectService.getOne(wrapper);
        
        return Result.success(collect != null);
    }
    
    @PostMapping("/add")
    public Result<Void> add(@RequestParam Long goodsId) {
        if (goodsId == null || goodsId <= 0) {
            return Result.error(ResultCodeEnum.PARAM_ERROR);
        }
        
        Long userId = getCurrentUserId();
        if (userId == null) {
            return Result.error(ResultCodeEnum.UNAUTHORIZED);
        }
        
        QueryWrapper<Collect> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).eq("goods_id", goodsId);
        Collect exist = collectService.getOne(wrapper);
        
        if (exist != null) {
            return Result.success();
        }
        
        Collect collect = new Collect();
        collect.setUserId(userId);
        collect.setGoodsId(goodsId);
        boolean success = collectService.save(collect);
        
        return success ? Result.success() : Result.error(ResultCodeEnum.ERROR);
    }
    
    @PostMapping("/cancel")
    public Result<Void> cancel(@RequestParam Long goodsId) {
        if (goodsId == null || goodsId <= 0) {
            return Result.error(ResultCodeEnum.PARAM_ERROR);
        }
        
        Long userId = getCurrentUserId();
        if (userId == null) {
            return Result.error(ResultCodeEnum.UNAUTHORIZED);
        }
        
        QueryWrapper<Collect> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).eq("goods_id", goodsId);
        boolean success = collectService.remove(wrapper);
        
        return success ? Result.success() : Result.error(ResultCodeEnum.ERROR);
    }
    
    @GetMapping("/list")
    public Result<List<Collect>> list() {
        Long userId = getCurrentUserId();
        if (userId == null) {
            return Result.error(ResultCodeEnum.UNAUTHORIZED);
        }
        
        QueryWrapper<Collect> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        List<Collect> collects = collectService.list(wrapper);
        
        return Result.success(collects);
    }
    
    private Long getCurrentUserId() {
        return 1L;
    }
}
