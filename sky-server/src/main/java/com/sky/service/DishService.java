package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface DishService {
//增加菜品，包括口味表
    void saveWithFlavor(DishDTO dishDTO);
//分页查询菜品
    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);
//根据id批量删除菜品
    void deleteBatch(List<Long> ids);
//根据id查询菜品和对应的口味数据
DishVO getByIdWithFlavor(Long id);
//修改菜品信息
    void update(DishDTO dishDTO);
//根据分类id返回菜品集合
    List<Dish> list(Long categoryId);

    /**
     * 条件查询菜品和口味
     * @param dish
     * @return
     */
    List<DishVO> listWithFlavor(Dish dish);

    /**
     * 菜品起售停售
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

}
