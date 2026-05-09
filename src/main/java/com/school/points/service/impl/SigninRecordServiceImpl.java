package com.school.points.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.points.entity.SigninRecord;
import com.school.points.mapper.SigninRecordMapper;
import com.school.points.service.SigninRecordService;
import org.springframework.stereotype.Service;

@Service
public class SigninRecordServiceImpl extends ServiceImpl<SigninRecordMapper, SigninRecord> implements SigninRecordService {
}
