package com.sky.mapper;

import com.sky.entity.OrderDetail;
import org.springframework.util.Base64Utils;

import java.util.List;

public interface OrderDetailMapper {
    //批量插入订单明细数据
    void insertBatch(List<OrderDetail> orderDetails);

    List<OrderDetail> selectByOrderId(Long id);

    void insert(OrderDetail orderDetail);
}
