package com.example.demo.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 【必手写】MyBatis-Plus 配置 —— 分页插件是机试最高频易错点！
 *
 * 【易错】忘记配这个类的后果：分页查询 total 永远 = 0，查不出总条数
 * 【口诀】MybatisPlusInterceptor → addInnerInterceptor → PaginationInnerInterceptor(DbType.MYSQL)
 */
@Configuration
public class MyBatisPlusConfig {

    // 【必手写】这个方法名、内容都要能默写
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 【重点】分页插件 —— 机试最容易忘的一行！
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}
