package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

import java.util.List;

public interface DishService {
    //新增菜品(包含口味)
    void saveWithFlavor(DishDTO dishDTO);

    //分页查询
    PageResult page(DishPageQueryDTO dishPageQueryDTO);

    //菜品删除(批量)
    void delete(List<Long> ids);

    //根据id查询菜品包含口味信息
    DishVO getById(Long id);

    //修改菜品及口味信息
    void updateWithFlavor(DishDTO dishDTO);

    //菜品启售停售
    void enableOrDisable(Integer status, Long id);

    //根据分类id查询菜品列表
    List<Dish> getByCategoryId(Long categoryId, String name);

    /**
     * 条件查询菜品和口味
     * @param dish
     * @return
     */
    List<DishVO> listWithFlavor(Dish dish);
}
