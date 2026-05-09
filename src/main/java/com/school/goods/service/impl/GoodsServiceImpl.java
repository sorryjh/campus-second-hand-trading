package com.school.goods.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.goods.entity.Goods;
import com.school.goods.mapper.GoodsMapper;
import com.school.goods.service.GoodsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoodsServiceImpl extends ServiceImpl<GoodsMapper, Goods> implements GoodsService {
    
    @Override
    public IPage<Goods> getGoodsList(Integer page, Integer size, String categoryId, String schoolId, String keyword) {
        Page<Goods> goodsPage = new Page<>(page, size);
        QueryWrapper<Goods> wrapper = new QueryWrapper<>();
        
        if (categoryId != null && !categoryId.isEmpty()) {
            wrapper.eq("category_id", categoryId);
        }
        if (schoolId != null && !schoolId.isEmpty()) {
            wrapper.eq("school_id", schoolId);
        }
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like("name", keyword).or().like("product_description", keyword);
        }
        
        wrapper.eq("status", 1).orderByDesc("create_time");
        
        return this.page(goodsPage, wrapper);
    }
    
    @Override
    public List<Goods> getHotGoods(Integer limit) {
        QueryWrapper<Goods> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1).orderByDesc("view_count").last("LIMIT " + limit);
        return this.list(wrapper);
    }
    
    @Override
    public IPage<Goods> getUserGoods(Long userId, Integer page, Integer size) {
        Page<Goods> goodsPage = new Page<>(page, size);
        QueryWrapper<Goods> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).orderByDesc("create_time");
        return this.page(goodsPage, wrapper);
    }
    
    @Override
    public boolean increaseViewCount(Long goodsId) {
        Goods goods = this.getById(goodsId);
        if (goods != null) {
            goods.setViewCount(goods.getViewCount() != null ? goods.getViewCount() + 1 : 1);
            return this.updateById(goods);
        }
        return false;
    }
    
    @Override
    public Goods getGoodsDetailById(Long goodsId) {
        return this.baseMapper.selectById(goodsId);
    }
}
