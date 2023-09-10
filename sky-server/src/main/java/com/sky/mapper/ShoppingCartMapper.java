package com.sky.mapper;

import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

public interface ShoppingCartMapper {
    //根据条件查询购物车
    List<ShoppingCart> selectBy(ShoppingCart shoppingCart);

    //新增购物车
    void insert(ShoppingCart shoppingCart);

    //更新购物车
    void update(ShoppingCart shoppingCart);

    //根据用户id删除购物车数据
    @Delete("delete from shopping_cart where user_id = #{userId}")
    void deleteByUserId(Long userId);

    /**
     * 根据id删除购物车数据
     * @param id
     */
    @Delete("delete from shopping_cart where id = #{id}")
    void deleteById(Long id);
}
