package com.school.goods.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.school.goods.entity.Goods;

import java.util.List;

public interface GoodsService extends IService<Goods> {
    /**
     * 根据条件查询商品列表
     * @param page 页码
     * @param size 每页数量
     * @param categoryId 分类ID
     * @param schoolId 学校ID
     * @param keyword 关键词
     * @return 商品分页列表
     */
    IPage<Goods> getGoodsList(Integer page, Integer size, String categoryId, String schoolId, String keyword);
    
    /**
     * 获取热门商品
     * @param limit 数量限制
     * @return 热门商品列表
     */
    List<Goods> getHotGoods(Integer limit);
    
    /**
     * 获取用户发布的商品
     * @param userId 用户ID
     * @param page 页码
     * @param size 每页数量
     * @return 商品分页列表
     */
    IPage<Goods> getUserGoods(Long userId, Integer page, Integer size);
    
    /**
     * 增加商品浏览量
     * @param goodsId 商品ID
     * @return 是否成功
     */
    boolean increaseViewCount(Long goodsId);
    
    /**
     * 根据ID获取商品详情（不受逻辑删除影响）
     * @param goodsId 商品ID
     * @return 商品信息
     */
    Goods getGoodsDetailById(Long goodsId);
}
