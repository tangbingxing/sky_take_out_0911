package com.sky.mapper;

import com.sky.entity.SetmealDish;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

public interface SetmealDishMapper {

    //根据菜品id统计套餐菜品关系数量
    Integer countByDishId(List<Long> dishIds);

    /**
     * 批量插入套餐菜品关系数据
     * @param setmealDishes
     */
    void insertBatch(List<SetmealDish> setmealDishes);

    /**
     * 根据套餐id批量删除套餐菜品关系数据
     * @param setmealIds
     */
    void deleteBatach(List<Long> setmealIds);

    /**
     * 删除套餐菜品关系数据
     * @param setmealId
     */
    @Delete("delete from setmeal_dish where setmeal_id = #{setmealId}")
    void deleteBySetmealId(Long setmealId);
}
