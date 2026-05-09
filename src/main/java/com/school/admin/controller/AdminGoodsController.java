package com.school.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.school.common.Result;
import com.school.goods.entity.Goods;
import com.school.goods.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/goods")
public class AdminGoodsController {

    @Autowired
    private GoodsService goodsService;

    @GetMapping("")
    public Result<Page<Goods>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String categoryId) {
        LambdaQueryWrapper<Goods> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(Goods::getName, keyword);
        }
        if (status != null) {
            wrapper.eq(Goods::getStatus, status);
        }
        if (categoryId != null && !categoryId.isEmpty()) {
            wrapper.eq(Goods::getCategoryId, categoryId);
        }
        wrapper.orderByDesc(Goods::getCreateTime);
        Page<Goods> result = goodsService.page(new Page<>(page, size), wrapper);
        return Result.success(result);
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestBody Goods goods) {
        Goods updateGoods = new Goods();
        updateGoods.setId(id);
        updateGoods.setStatus(goods.getStatus());
        goodsService.updateById(updateGoods);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Goods goods) {
        goods.setId(id);
        goodsService.updateById(goods);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        goodsService.removeById(id);
        return Result.success();
    }
}
