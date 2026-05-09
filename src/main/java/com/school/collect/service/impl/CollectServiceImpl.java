package com.school.collect.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.collect.entity.Collect;
import com.school.collect.mapper.CollectMapper;
import com.school.collect.service.CollectService;
import org.springframework.stereotype.Service;

@Service
public class CollectServiceImpl extends ServiceImpl<CollectMapper, Collect> implements CollectService {
    // Collect service implementation
}
