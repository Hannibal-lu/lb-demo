package com.example.demo2.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo2.dto.UserDTO;
import com.example.demo2.dto.UserQuery;
import com.example.demo2.entity.User;

import java.util.List;

public interface UserService {
    IPage<User> query(UserQuery query);
    User getById(long id);

    void add(UserDTO dto);
    void update(UserDTO dto);

    void delete(long id);
    void deleteBatch(List<Long> ids);
}
