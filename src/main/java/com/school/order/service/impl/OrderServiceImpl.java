package com.school.order.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.school.order.entity.Order;
import com.school.order.mapper.OrderMapper;
import com.school.order.service.OrderService;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
}
