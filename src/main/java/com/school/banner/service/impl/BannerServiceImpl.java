package com.school.banner.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.banner.entity.Banner;
import com.school.banner.mapper.BannerMapper;
import com.school.banner.service.BannerService;
import org.springframework.stereotype.Service;

@Service
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {
    // Banner service implementation
}
