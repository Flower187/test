package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.vo.SetmealVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SetmealService {
//新增套餐包含菜品
    void saveWithDish(SetmealDTO setmealDTO);
//分页查询套餐
    PageResult pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    void deleteBatch(List<Long> ids);

    SetmealVO getByIdWithDish(Long id);
//修改套餐
    void update(SetmealDTO setmealDTO);

    void startOrStop(Integer status, Long id);
}
