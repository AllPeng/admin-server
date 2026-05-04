# admin-server

后台管理系统后端服务，基于 Spring Boot 2.7.18 构建。

## 技术栈

| 技术 | 版本 |
|------|------|
| Spring Boot | 2.7.18 |
| Spring Security | 5.3.31 |
| MyBatis-Plus | 3.5.3.1 |
| JWT (jjwt) | 0.9.1 |
| MySQL | 8.x |

## 快速启动

```bash
# 1. 创建数据库
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS dba DEFAULT CHARSET utf8mb4 DEFAULT COLLATE utf8mb4_general_ci;"

# 2. 执行建表
# SQL 语句见 docs/db-changelog.md

# 3. 修改 application.yml 中数据库连接信息（密码等）

# 4. 启动
mvn spring-boot:run
```

启动后访问 http://localhost:8080/api/auth/health 验证服务是否正常。

## 项目结构

```
src/main/java/org/example/admin/
├── AdminApplication.java       # 启动类
├── common/                     # 通用模块
│   ├── BusinessException.java  # 业务异常
│   ├── GlobalExceptionHandler.java  # 全局异常处理
│   └── Result.java             # 统一响应体
├── config/                     # 配置类
│   ├── CorsConfig.java         # 跨域配置
│   ├── MybatisPlusConfig.java  # MyBatis-Plus 配置
│   └── SecurityConfig.java     # Spring Security 配置
├── controller/                 # 控制器
│   └── HealthController.java   # 健康检查
├── security/                   # 安全模块
│   ├── JwtAuthenticationFilter.java  # JWT 过滤器
│   └── JwtUtils.java           # JWT 工具类
├── entity/                     # 实体类
├── mapper/                     # Mapper 接口
└── service/                    # 服务层
```

## API 响应格式

```json
{
  "code": 200,
  "message": "成功",
  "data": {}
}
```

## 数据库表

| 表名 | 说明 |
|------|------|
| sys_user | 系统用户 |
| sys_role | 系统角色 |
| sys_user_role | 用户角色关联 |
| sys_menu | 系统菜单/权限 |
| sys_role_menu | 角色菜单关联 |

详见 `docs/db-changelog.md`