package com.school.goods.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.goods.entity.Category;
import com.school.goods.mapper.CategoryMapper;
import com.school.goods.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {
    // Category service implementation
}
