package com.example.demo.dto;

import jakarta.validation.constraints.*;

/**
 * 【必手写】新增/修改用户时接收的参数 —— DTO 与 Entity 分离是标准做法
 *
 * 校验注解速查（Spring Boot 3 用 jakarta.validation，不是 javax！）：
 *   @NotBlank  → 字符串非空非空格
 *   @NotNull   → 对象非 null（Integer 等包装类型用这个）
 *   @Size      → 字符串长度范围
 *   @Pattern   → 正则匹配
 *   @Email     → 邮箱格式
 *   @Min/@Max  → 数值范围
 */
public class UserDTO {

    // 【注意】修改时传 id，新增时不传
    private Long id;

    @NotBlank(message = "用户名不能为空")  // 【必手写】必填校验
    @Size(min = 2, max = 50, message = "用户名长度2-50")
    private String username;

    private String realName;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")  // 【必手写】正则校验
    private String phone;

    @Email(message = "邮箱格式不正确")  // 【必手写】邮箱校验
    private String email;

    @Min(value = 0, message = "性别取值0/1/2")  // 【必手写】数值范围
    @Max(value = 2, message = "性别取值0/1/2")
    private Integer gender;

    private Integer status;

    // ========== getter / setter（【必手写】）==========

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
}
