package com.sky.service;

import com.sky.dto.*;
import com.sky.result.PageResult;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import org.springframework.stereotype.Service;

@Service
public interface OrderService {

    OrderSubmitVO submitOrder(OrdersSubmitDTO ordersSubmitDTO);

    /**
     * 订单支付
     * @param ordersPaymentDTO
     * @return
     */
    OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) throws Exception;

    /**
     * 支付成功，修改订单状态
     * @param outTradeNo
     */
    void paySuccess(String outTradeNo);

//分页查询订单
    PageResult pageQuery4User(int page, int pageSize, Integer status);
//查询订单详情
    OrderVO detail(long id);
//取消订单
    void userCancelById(long id)  throws Exception;
//再来一单
    void repetition(Long id);
//商家端订单查询分页（模糊查询）
    PageResult conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO);
//各个状态的订单数量统计
    OrderStatisticsVO statistics();
//商家接单
    void confirm(OrdersConfirmDTO ordersConfirmDTO);
//商家拒单
    void rejection(OrdersRejectionDTO ordersRejectionDTO)  throws Exception;;
//商家取消订单
    void cancel(OrdersCancelDTO ordersCancelDTO)throws Exception ;
//派送订单
    void delivery(Long id);
// 完成订单
    void complete(Long id);
//用户催单
    void reminder(Long id);
}
