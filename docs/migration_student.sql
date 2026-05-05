-- 学生表
CREATE TABLE IF NOT EXISTS student (
    id           BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键',
    student_no   VARCHAR(32) NOT NULL COMMENT '学号',
    name         VARCHAR(64) NOT NULL COMMENT '姓名',
    gender       VARCHAR(4)  DEFAULT '男' COMMENT '性别: 男/女',
    age          TINYINT     DEFAULT NULL COMMENT '年龄',
    class_name   VARCHAR(64) DEFAULT NULL COMMENT '班级',
    phone        VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    create_time  DATETIME    DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time  DATETIME    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_student_no (student_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生';
