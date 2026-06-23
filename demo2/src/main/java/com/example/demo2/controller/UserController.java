package com.example.demo2.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo2.common.Result;
import com.example.demo2.dto.UserDTO;
import com.example.demo2.dto.UserQuery;
import com.example.demo2.entity.User;
import com.example.demo2.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping
    public Result<IPage<User>> list(UserQuery query){
        return Result.success(userService.query(query));
    }

    @PostMapping
    public Result<?> add(@RequestBody @Valid UserDTO dto)
    {

        userService.add(dto);
        return Result.success();
        
    }


}
