package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.time.LocalDateTime;

/**
 * 【必手写】用户实体 —— 对应 sys_user 表
 *
 * 机试要点：
 *   - @TableName           → 表名映射（表名 ≠ 类名时必须写）
 *   - @TableId(type = AUTO)→ 主键自增
 *   - @TableLogic          → 逻辑删除（配合 yml 的 logic-delete-field）
 *   - @TableField(fill=...)→ 自动填充时间（配合 MetaObjectHandlerConfig）
 *   - 所有 getter/setter   → 必须手写！机试通常禁用 Lombok
 */
@TableName("sys_user")  // 【必手写】表名映射
public class User {

    @TableId(type = IdType.AUTO)  // 【必手写】主键自增
    private Long id;
    private String username;
    private String realName;
    private String phone;
    private String email;
    private Integer gender;
    private Integer status;

    @TableLogic  // 【重点】逻辑删除：deleteById 实际执行 UPDATE SET deleted=1
    private Integer deleted;

    @TableField(fill = FieldFill.INSERT)  // 【固定模板】新增时自动填入
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)  // 【固定模板】新增和修改时自动填入
    private LocalDateTime updateTime;

    // ========== getter / setter（【必手写】机试必须能手写）==========

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getGender() { return gender; }
    public void setGender(Integer gender) { this.gender = gender; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Integer getDeleted() { return deleted; }
    public void setDeleted(Integer deleted) { this.deleted = deleted; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }

    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}
