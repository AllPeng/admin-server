# 数据库变更记录

## 2026-05-04 — 初始化表结构

```sql
-- 系统用户
CREATE TABLE sys_user (
    id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    username     VARCHAR(64)  NOT NULL COMMENT '用户名',
    password     VARCHAR(256) NOT NULL COMMENT 'BCrypt加密密码',
    nickname     VARCHAR(64)  DEFAULT NULL COMMENT '昵称',
    email        VARCHAR(128) DEFAULT NULL COMMENT '邮箱',
    phone        VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    avatar       VARCHAR(256) DEFAULT NULL COMMENT '头像URL',
    status       TINYINT      DEFAULT 1 COMMENT '状态: 0禁用 1启用',
    deleted      TINYINT      DEFAULT 0 COMMENT '逻辑删除: 0未删除 1已删除',
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户';

-- 系统角色
CREATE TABLE sys_role (
    id           BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键',
    role_name    VARCHAR(64) NOT NULL COMMENT '角色名称',
    role_code    VARCHAR(64) NOT NULL COMMENT '角色编码, 如 ADMIN',
    description  VARCHAR(256) DEFAULT NULL COMMENT '角色描述',
    sort         INT          DEFAULT 0 COMMENT '排序',
    deleted      TINYINT      DEFAULT 0 COMMENT '逻辑删除',
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_role_code (role_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统角色';

-- 用户角色关联
CREATE TABLE sys_user_role (
    id      BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_role (user_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联';

-- 系统菜单
CREATE TABLE sys_menu (
    id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    parent_id    BIGINT       DEFAULT 0 COMMENT '父菜单ID, 0为顶级',
    menu_name    VARCHAR(64)  NOT NULL COMMENT '菜单名称',
    menu_type    TINYINT      DEFAULT 1 COMMENT '类型: 1目录 2菜单 3按钮',
    path         VARCHAR(256) DEFAULT NULL COMMENT '路由路径',
    component    VARCHAR(256) DEFAULT NULL COMMENT '组件路径',
    permission   VARCHAR(128) DEFAULT NULL COMMENT '权限标识, 如 sys:user:list',
    icon         VARCHAR(64)  DEFAULT NULL COMMENT '图标',
    sort         INT          DEFAULT 0 COMMENT '排序',
    visible      TINYINT      DEFAULT 1 COMMENT '是否可见: 0隐藏 1可见',
    deleted      TINYINT      DEFAULT 0 COMMENT '逻辑删除',
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统菜单';

-- 角色菜单关联
CREATE TABLE sys_role_menu (
    id      BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    menu_id BIGINT NOT NULL COMMENT '菜单ID',
    PRIMARY KEY (id),
    UNIQUE KEY uk_role_menu (role_id, menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联';
```

---

## 2026-05-04 — 登录日志表

```sql
-- 登录登出日志
CREATE TABLE sys_login_log (
    id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    user_id      BIGINT       NOT NULL COMMENT '用户ID',
    username     VARCHAR(64)  NOT NULL COMMENT '用户名',
    login_type   VARCHAR(32)  NOT NULL COMMENT '登录方式: caas/password/other',
    ip           VARCHAR(64)  DEFAULT NULL COMMENT 'IP地址',
    user_agent   VARCHAR(256) DEFAULT NULL COMMENT '浏览器UA',
    status       TINYINT      DEFAULT 1 COMMENT '1登录 0登出',
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY idx_user_id (user_id),
    KEY idx_username (username),
    KEY idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='登录登出日志';
```

---

## 2026-05-04 — 关联表补充时间字段

```sql
ALTER TABLE sys_user_role ADD COLUMN create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '角色分配时间';
ALTER TABLE sys_role_menu ADD COLUMN create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '菜单分配时间';
```