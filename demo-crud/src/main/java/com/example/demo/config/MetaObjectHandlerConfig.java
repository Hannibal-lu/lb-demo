package com.example.demo.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 【固定模板】自动填充 createTime 和 updateTime —— 照搬即可，字段名按实际表改
 *
 * 配合 Entity 上的 @TableField(fill = FieldFill.INSERT) 使用
 */
@Component
public class MetaObjectHandlerConfig implements MetaObjectHandler {

    // 【固定模板】新增时自动填入当前时间
    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
    }

    // 【固定模板】修改时自动更新 updateTime
    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
    }
}
