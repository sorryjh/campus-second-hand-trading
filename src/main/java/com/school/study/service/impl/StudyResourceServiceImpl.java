package com.school.study.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.study.entity.StudyResource;
import com.school.study.mapper.StudyResourceMapper;
import com.school.study.service.StudyResourceService;
import org.springframework.stereotype.Service;

@Service
public class StudyResourceServiceImpl extends ServiceImpl<StudyResourceMapper, StudyResource> implements StudyResourceService {
}
