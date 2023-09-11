package com.sky.service;

import com.sky.dto.*;
import com.sky.result.PageResult;
import com.sky.vo.OrderDetailVO;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;

public interface OrderService {
    //用户下单
    OrderSubmitVO submit(OrdersSubmitDTO ordersSubmitDTO);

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

    PageResult historyOrders(OrdersPageQueryDTO ordersPageQueryDTO);

    OrderVO orderDetail(long id);

    void cancel(long id);

    void repetition(long id);

    /**
     * Result<OrderStatisticsVO>
     * @return OrderStatisticsVO
     */
    OrderStatisticsVO statistics();

    /**
     * 订单搜索
     * @param ordersPageQueryDTO 订单分页搜索条件
     * @return PageResult
     */
    PageResult conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 接单
     *
     * @param ordersConfirmDTO
     */
    void confirm(OrdersConfirmDTO ordersConfirmDTO);

    /**
     * 拒单
     *
     * @param ordersRejectionDTO
     */
    void rejection(OrdersRejectionDTO ordersRejectionDTO) throws Exception;


    /**
     * 商家取消订单
     * @param ordersCancelDTO
     */
    void cancelBy(OrdersCancelDTO ordersCancelDTO)throws Exception;




    /**
     * 完成订单
     *
     * @param id
     */
    void complete(Long id);

    /**
     * 派送订单
     *
     * @param id
     */
    void delivery(Long id);
}
