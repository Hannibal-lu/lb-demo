package com.example.demo2.service.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo2.dto.UserDTO;
import com.example.demo2.dto.UserQuery;
import com.example.demo2.entity.User;
import com.example.demo2.mapper.UserMapper;
import com.example.demo2.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class UserServiceLmpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public IPage<User> page( UserQuery query) {
        Page<User> page = new Page<>(query.get, query.getSize());
        LambdaQueryChainWrapper<User> wrapper = new LambdaQueryChainWrapper<>(userMapper);
        wrapper.like(StringUtils.hasText(query.getUsername),User::getId,query.getClass())
                .eq(query.getId(),User::getId)
                .OrderByDesc)

        return wrapper.page(page);

    }
@Override
    public User getById(Long id) {
        return userMapper.selectById(id);
    }
    @Override

    public int update(UserDTO userDTO) {
        User user = new User();
        BeanUtils.copyProperties(userDTO,user);
        return userMapper.updateById(user);
    }


}
