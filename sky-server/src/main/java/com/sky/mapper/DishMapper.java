package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishMapper {
    /**
     * 根据分类id查询菜品数量
     * @param categoryId
     * @return
     */
    @Select("select count(*) from dish where category_id=#{categoryId}")
    Integer countByCategoryId(Long categoryId);


    /**
     * 新增菜品和对应的口味
     *
     * @param dish
     */
    @Insert("insert into dish (name,category_id,price,image,description,status,create_time,update_time,create_user,update_user) " +
            "values(#{name}, #{categoryId}, #{price}, #{image}, #{description}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser}, #{status})")
    void insert(Dish dish);

    /**
     * 分页查询
     * @param dishPageQueryDTO
     * @return
     */

    Page<DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO);


    //根据id查询菜品
    @Select("select * from dish where id=#{id}")
    Dish getById(Long id);


    void deleteByIds(List<Long> ids);
//更新菜品
@AutoFill(value = OperationType.UPDATE)
    void update(Dish dish);
//根据分类id查询菜品
    List<Dish> list(Dish dish);

    //根据id查询菜品
    @Select("select d.* from dish d left join setmeal_dish sd on " +
            "d.id=sd.dish_id where sd.setmeal_id=#{setmealId}")
    List<Dish> getBySetmealId(Long setmealId);
}
