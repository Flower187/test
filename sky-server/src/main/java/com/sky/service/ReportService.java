package com.sky.service;

import com.sky.vo.OrderReportVO;
import com.sky.vo.SalesTop10ReportVO;
import com.sky.vo.TurnoverReportVO;
import com.sky.vo.UserReportVO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public interface ReportService {
//营业额数据统计
    TurnoverReportVO getTurnover(LocalDate begin, LocalDate end);


    //用户数据统计
    UserReportVO getUserStatistics(LocalDate begin, LocalDate end);
//订单数据统计
    OrderReportVO getOrderStatistics(LocalDate begin, LocalDate end);
//销量排名统计表
    SalesTop10ReportVO getSalesTop10(LocalDate begin, LocalDate end);
}
