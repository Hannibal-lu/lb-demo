package com.example.demo.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.common.Result;
import com.example.demo.dto.UserDTO;
import com.example.demo.dto.UserQuery;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 【必手写】用户管理 Controller —— 增删改查标准模板，6 个接口必须能默写
 *
 * RESTful 规范：
 *   GET     /api/users          → 分页查询
 *   GET     /api/users/{id}     → 按ID查
 *   POST    /api/users          → 新增
 *   PUT     /api/users          → 修改
 *   DELETE  /api/users/{id}     → 单个删除
 *   POST    /api/users/batchDelete → 批量删除
 *
 * 【易错】POST/PUT 记得加 @RequestBody，否则收不到 JSON 参数！
 * 【易错】需要校验的参数记得加 @Valid，否则校验注解不生效！
 */
@RestController
@RequestMapping("/api/users")  // 【必手写】
public class UserController {

    @Autowired
    private UserService userService;

    // ==================== 【必手写】查 ====================

    /** 分页 + 条件查询 —— GET 请求参数自动绑定到 UserQuery */
    @GetMapping
    public Result<IPage<User>> list(UserQuery query) {
        return Result.ok(userService.page(query));
    }

    /** 按ID查单个 —— {id} 对应 @PathVariable */
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        return Result.ok(userService.getById(id));
    }

    // ==================== 【必手写】增 ====================

    /** 新增用户 —— @RequestBody + @Valid 缺一不可 */
    @PostMapping
    public Result<?> add(@RequestBody @Valid UserDTO dto) {
        userService.add(dto);
        return Result.ok();
    }

    // ==================== 【必手写】改 ====================

    /** 修改用户 */
    @PutMapping
    public Result<?> update(@RequestBody @Valid UserDTO dto) {
        userService.update(dto);
        return Result.ok();
    }

    // ==================== 【必手写】删 ====================

    /** 单个删除 */
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.ok();
    }

    /** 批量删除 —— POST /api/users/batchDelete  body: [1,2,3] */
    @PostMapping("/batchDelete")
    public Result<?> deleteBatch(@RequestBody List<Long> ids) {
        userService.deleteBatch(ids);
        return Result.ok();
    }
}
