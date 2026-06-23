package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.dto.UserDTO;
import com.example.demo.dto.UserQuery;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 【重点】用户 Service 实现 —— LambdaQueryWrapper 条件拼接是机试最高频考点！
 *
 * 核心口诀：
 *   - like(hasText, getter, val) → 模糊
 *   - eq(hasText/getter!=null, getter, val) → 精确
 *   - orderByDesc(getter) → 降序
 *   - StringUtils.hasText(v) 判空，防止 null 拼入 SQL
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    // ==================== 【重点】分页 + 条件查询 ====================
    @Override
    public IPage<User> page(UserQuery query) {
        // 1. 构建分页对象
        Page<User> page = new Page<>(query.getPageNum(), query.getPageSize());

        // 2. 【必手写】LambdaQueryWrapper 条件拼接
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(query.getUsername()), User::getUsername, query.getUsername())
               .like(StringUtils.hasText(query.getRealName()), User::getRealName, query.getRealName())
               .eq(StringUtils.hasText(query.getPhone()),    User::getPhone,    query.getPhone())
               .eq(query.getGender() != null,                User::getGender,   query.getGender())
               .eq(query.getStatus() != null,                User::getStatus,   query.getStatus())
               .orderByDesc(User::getCreateTime);            // 按创建时间倒序

        // 3. 执行分页查询
        return userMapper.selectPage(page, wrapper);
    }


    // ==================== 按ID查 ====================
    @Override
    public User getById(Long id) {
        return userMapper.selectById(id);
    }

    // ==================== 新增 ====================
    @Override
    public void add(UserDTO dto) {
        User user = new User();
        // 【易错】BeanUtils 是 org.springframework.beans.BeanUtils，不是 easycode 那个
        BeanUtils.copyProperties(dto, user);  // DTO → Entity
        userMapper.insert(user);
    }

    // ==================== 修改 ====================
    @Override
    public void update(UserDTO dto) {
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        userMapper.updateById(user);  // 按主键更新
    }

    // ==================== 单个删除（逻辑删除） ====================
    @Override
    public void delete(Long id) {
        // 【重点】配置了 @TableLogic 后，deleteById 实际执行:
        //   UPDATE sys_user SET deleted=1 WHERE id=?
        userMapper.deleteById(id);
    }

    // ==================== 批量删除 ====================
    @Override
    public void deleteBatch(List<Long> ids) {
        userMapper.deleteBatchIds(ids);
    }
}
