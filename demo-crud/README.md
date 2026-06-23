# Java 机试训练项目 —— Spring Boot CRUD 标准模板

## 项目结构（14 个文件）

```
demo-crud/
├── pom.xml                          # Maven 依赖（4个核心依赖）
└── src/main/
    ├── resources/
    │   ├── application.yml          # 数据库配置 + 逻辑删除 + SQL日志
    │   ├── schema.sql               # 建表 DDL
    │   └── data.sql                 # 测试数据
    └── java/com/example/demo/
        ├── DemoApplication.java     # 启动类 + @MapperScan
        ├── common/
        │   ├── Result.java          # 【必手写】统一返回格式
        │   └── GlobalExceptionHandler.java  # 【固定模板】全局异常处理
        ├── config/
        │   ├── MyBatisPlusConfig.java       # 【必手写】分页插件配置
        │   └── MetaObjectHandlerConfig.java # 【固定模板】自动填充时间
        ├── entity/
        │   └── User.java            # 【必手写】实体类
        ├── dto/
        │   ├── UserDTO.java         # 【必手写】新增/修改参数（带校验）
        │   └── UserQuery.java       # 【必手写】分页查询参数
        ├── mapper/
        │   └── UserMapper.java      # 【必手写】数据访问层
        ├── service/
        │   ├── UserService.java     # 业务接口
        │   └── impl/
        │       └── UserServiceImpl.java  # 【重点】LambdaQueryWrapper 条件拼接
        └── controller/
            └── UserController.java  # 【必手写】REST 接口
```

---

## 数据库准备（MySQL）

**机试前务必确认 MySQL 已装好并建库：**

```sql
CREATE DATABASE demo_db DEFAULT CHARACTER SET utf8mb4;
```

修改 `application.yml` 中的数据库密码为你自己的密码，然后启动项目即可自动建表并插入测试数据。

---

## 运行 & 测试

```bash
# 启动项目
cd demo-crud
mvn spring-boot:run

# 另开一个终端，用 curl 测试（或用 Postman/Apipost 图形化测试）
# 分页查询
curl http://localhost:8080/api/users?pageNum=1&pageSize=10

# 按ID查
curl http://localhost:8080/api/users/1

# 新增
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"username":"test","realName":"Test","phone":"13900001111","email":"test@test.com","gender":1,"status":1}'

# 修改
curl -X PUT http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"id":1,"username":"updated","realName":"Updated","phone":"13800000001","email":"new@test.com","gender":1,"status":1}'

# 删除
curl -X DELETE http://localhost:8080/api/users/4

# 批量删除
curl -X POST http://localhost:8080/api/users/batchDelete \
  -H "Content-Type: application/json" \
  -d '[2,3]'
```

---

## 机试速查表（考前半小时反复看）

```
注解:
@RestController    @RequestMapping("/api/xxx")    @Autowired
@GetMapping        @PostMapping                    @PutMapping
@DeleteMapping     @PathVariable                   @RequestBody
@RequestParam      @Valid                          @Service
@Mapper            @TableName("表名")              @TableId(type = IdType.AUTO)
@TableLogic        @TableField(fill = ...)         @RestControllerAdvice
@ExceptionHandler  @NotBlank  @NotNull  @Size  @Pattern  @Email

核心类:
Result<T>          统一返回 {code, msg, data}
Page<T>            分页对象 new Page<>(pageNum, pageSize)
IPage<T>           分页结果
LambdaQueryWrapper<T>  条件构造器
  .like(条件, 字段getter, 值)    模糊
  .eq(条件, 字段getter, 值)      精确
  .orderByDesc(字段getter)       降序
  StringUtils.hasText(str)       判空（避免 null 拼入 SQL）
BaseMapper<T>      insert / deleteById / updateById / selectById / selectPage
BeanUtils.copyProperties(src, dest)  属性拷贝

必备配置:
MybatisPlusInterceptor + PaginationInnerInterceptor  分页插件
MetaObjectHandler  自动填充时间

包名速记:
jakarta.validation.constraints.*  (Spring Boot 3 是 jakarta，不是 javax!)
com.baomidou.mybatisplus.core.metadata.IPage
com.baomidou.mybatisplus.extension.plugins.pagination.Page
```

---

## 常见坑（机试时容易犯）

| 问题 | 原因 | 解决 |
|------|------|------|
| 分页 total=0 | 没配 PaginationInnerInterceptor | 必须写 MyBatisPlusConfig |
| 新增返回 400 | 忘了 @Valid 或校验注解写错 | 检查 DTO 的校验注解 |
| 中文乱码 | 请求没设 Content-Type | `-H "Content-Type: application/json"` |
| 逻辑删除不生效 | 没加 @TableLogic | 实体 deleted 字段上加 @TableLogic |
| 表名不对 | 没加 @TableName | 实体上加 @TableName("表名") |
| import javax 报错 | Spring Boot 3 改用 jakarta | javax.validation → jakarta.validation |
