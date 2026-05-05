-- 系统用户
CREATE TABLE IF NOT EXISTS sys_user (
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
CREATE TABLE IF NOT EXISTS sys_role (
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
CREATE TABLE IF NOT EXISTS sys_user_role (
    id      BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '角色分配时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_role (user_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联';

-- 系统菜单
CREATE TABLE IF NOT EXISTS sys_menu (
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
CREATE TABLE IF NOT EXISTS sys_role_menu (
    id      BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    menu_id BIGINT NOT NULL COMMENT '菜单ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '菜单分配时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_role_menu (role_id, menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联';

-- ============ 初始数据 ============

INSERT IGNORE INTO sys_user (id, username, password, nickname, email, status) VALUES
(1, 'admin', '$2a$10$X8xpexSyIB87fWCsYLToQeHXMx2bolFDRsFOBLm2uEvcUnwg3qJB.', '管理员', 'admin@example.com', 1);

INSERT IGNORE INTO sys_role (id, role_name, role_code, description, sort) VALUES
(1, '超级管理员', 'ADMIN', '拥有所有权限', 1),
(2, '普通用户', 'USER', '普通用户权限', 2);

INSERT IGNORE INTO sys_user_role (id, user_id, role_id) VALUES (1, 1, 1);

INSERT IGNORE INTO sys_menu (id, parent_id, menu_name, menu_type, path, component, permission, icon, sort) VALUES
(1, 0, '系统管理', 1, '/system', NULL, NULL, 'system', 1),
(2, 1, '用户管理', 2, '/system/user', NULL, 'sys:user:list', 'user', 1),
(3, 1, '角色管理', 2, '/system/role', NULL, 'sys:role:list', 'role', 2),
(4, 1, '菜单管理', 2, '/system/menu', NULL, 'sys:menu:list', 'menu', 3),
(5, 2, '新增用户', 3, NULL, NULL, 'sys:user:add', NULL, 1),
(6, 2, '编辑用户', 3, NULL, NULL, 'sys:user:edit', NULL, 2),
(7, 2, '删除用户', 3, NULL, NULL, 'sys:user:delete', NULL, 3);

INSERT IGNORE INTO sys_role_menu (role_id, menu_id) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7);

-- 登录登出日志
CREATE TABLE IF NOT EXISTS sys_login_log (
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
