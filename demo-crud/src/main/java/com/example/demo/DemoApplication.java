package com.example.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 【固定模板】启动类
 *
 * 【易错】@MapperScan 的包名必须和实际 Mapper 包一致，写错则所有 Mapper 注入失败！
 */
@SpringBootApplication
@MapperScan("com.example.demo.mapper")  // 【必手写】扫描 Mapper 接口，包名按实际改
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
