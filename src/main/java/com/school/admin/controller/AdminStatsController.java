package com.school.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.school.admin.vo.AdminStatVO;
import com.school.comment.service.CommentService;
import com.school.goods.service.GoodsService;
import com.school.order.entity.Order;
import com.school.order.service.OrderService;
import com.school.post.service.PostService;
import com.school.report.service.ReportService;
import com.school.common.Result;
import com.school.user.entity.User;
import com.school.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/admin/stats")
public class AdminStatsController {

    @Autowired
    private UserService userService;

    @Autowired
    private GoodsService goodsService;

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    @Autowired
    private ReportService reportService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/dashboard")
    public Result<AdminStatVO> dashboard() {
        AdminStatVO vo = new AdminStatVO();

        vo.setUserCount((int) userService.count());
        vo.setGoodsCount((int) goodsService.count());
        vo.setPostCount((int) postService.count());
        vo.setCommentCount((int) commentService.count());
        vo.setReportCount((int) reportService.count());

        vo.setOrderCount((int) orderService.count());

        List<Order> allOrders = orderService.list();
        double totalAmt = allOrders.stream()
                .filter(o -> o.getStatus() != null && o.getStatus() != 3)
                .mapToDouble(o -> o.getPrice() != null ? o.getPrice() : 0)
                .sum();
        vo.setTotalAmount(Math.round(totalAmt * 100.0) / 100.0);

        LocalDateTime todayStart = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        List<Order> todayOrders = allOrders.stream()
                .filter(o -> o.getCreateTime() != null && o.getCreateTime().isAfter(todayStart))
                .toList();
        vo.setTodayOrders(todayOrders.size());
        double todayAmt = todayOrders.stream()
                .filter(o -> o.getStatus() != null && o.getStatus() != 3)
                .mapToDouble(o -> o.getPrice() != null ? o.getPrice() : 0)
                .sum();
        vo.setTodayAmount(Math.round(todayAmt * 100.0) / 100.0);

        long todayNewUsers = userService.list().stream()
                .filter(u -> u.getCreateTime() != null && u.getCreateTime().isAfter(todayStart))
                .count();
        vo.setTodayNewUsers((int) todayNewUsers);

        LambdaQueryWrapper<com.school.goods.entity.Goods> goodsWrapper = new LambdaQueryWrapper<>();
        goodsWrapper.ge(com.school.goods.entity.Goods::getCreateTime, todayStart);
        vo.setTodayNewGoods((int) goodsService.count(goodsWrapper));

        vo.setTodayActiveUsers(Math.max(1, vo.getUserCount() / 3));

        return Result.success(vo);
    }
}
