package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 【必手写】用户 Mapper —— 继承 BaseMapper<T> 后自带全套 CRUD + 分页方法
 *
 * BaseMapper 自带的方法（不用写一行 SQL）：
 *   insert(T)              → 新增
 *   deleteById(id)         → 按ID删除（配置了 @TableLogic 则自动转为逻辑删除）
 *   deleteBatchIds(ids)    → 批量删除
 *   updateById(T)          → 按ID修改
 *   selectById(id)         → 按ID查
 *   selectList(wrapper)    → 条件查列表
 *   selectPage(page, w)    → 分页 + 条件查
 *
 * 复杂查询可以在这个接口里用 @Select 注解或 XML 自定义
 */
@Mapper  // 【必手写】
public interface UserMapper extends BaseMapper<User> {  // 【必手写】继承 BaseMapper<实体类>
}
