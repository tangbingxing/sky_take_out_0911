package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.result.PageResult;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @Author tang
 * @Date 2023/9/1 17:44
 */
public interface SetmealService {
    //新增套餐
    @Transactional
    void save(SetmealDTO setmealDTO);

    //分页查询
    PageResult page(SetmealPageQueryDTO pageQueryDTO);

    //删除套餐
    void delete(List<Long> ids);

    //修改套餐
    void update(SetmealDTO setmealDTO);

    //根据id查询套餐
    SetmealVO getById(Long id);

    //套餐起售、停售
    void enableOrDisable(Integer status, Long id);

    /**
     * 条件查询
     * @param setmeal
     * @return
     */
    List<Setmeal> list(Setmeal setmeal);

    /**
     * 根据id查询菜品选项
     * @param id
     * @return
     */
    List<DishItemVO> getDishItemById(Long id);
}
