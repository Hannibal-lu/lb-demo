package com.example.demo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.dto.UserDTO;
import com.example.demo.dto.UserQuery;
import com.example.demo.entity.User;

import java.util.List;

/**
 * 【必手写】用户 Service 接口 —— 定义 6 个标准方法
 *
 * 标准 CRUD 方法清单：
 *   1. page(query)    → 分页+条件
 *   2. getById(id)    → 按ID查
 *   3. add(dto)       → 新增
 *   4. update(dto)    → 修改
 *   5. delete(id)     → 单个删除
 *   6. deleteBatch(ids)→ 批量删除
 */
public interface UserService {

    /** 分页 + 条件查询 */
    IPage<User> page(UserQuery query);

    /** 按ID查 */
    User getById(Long id);

    /** 新增 */
    void add(UserDTO dto);

    /** 修改 */
    void update(UserDTO dto);

    /** 单个删除（逻辑删除） */
    void delete(Long id);

    /** 批量删除 */
    void deleteBatch(List<Long> ids);
}
