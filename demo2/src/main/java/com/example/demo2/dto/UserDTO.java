package com.example.demo2.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserDTO {
    private Long id;

    @NotNull(message = "用户名不能为空")
    @Size(min = 1, max = 20, message = "用户名长度不能超过20个字符")
    private String username;



}
