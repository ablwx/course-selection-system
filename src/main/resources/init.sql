CREATE DATABASE IF NOT EXISTS course_system DEFAULT CHARACTER SET utf8 COLLATE utf8_general_ci;
USE course_system;

CREATE TABLE IF NOT EXISTS `user` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT,
    `username`    VARCHAR(50)  NOT NULL COMMENT '用户名',
    `password`    VARCHAR(255) NOT NULL COMMENT '密码',
    `nickname`    VARCHAR(50)  DEFAULT NULL,
    `phone`       VARCHAR(20)  DEFAULT NULL,
    `email`       VARCHAR(100) DEFAULT NULL,
    `avatar`      VARCHAR(255) DEFAULT NULL,
    `status`      TINYINT      NOT NULL DEFAULT 1,
    `deleted`     TINYINT      NOT NULL DEFAULT 0,
    `create_time` DATETIME     DEFAULT NULL,
    `update_time` DATETIME     DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='用户表';

CREATE TABLE IF NOT EXISTS `role` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT,
    `name`        VARCHAR(50)  NOT NULL COMMENT '角色名',
    `description` VARCHAR(100) DEFAULT NULL,
    `deleted`     TINYINT      NOT NULL DEFAULT 0,
    `create_time` DATETIME     DEFAULT NULL,
    `update_time` DATETIME     DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='角色表';

CREATE TABLE IF NOT EXISTS `permission` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT,
    `name`        VARCHAR(100) NOT NULL COMMENT '权限标识',
    `description` VARCHAR(100) DEFAULT NULL,
    `deleted`     TINYINT      NOT NULL DEFAULT 0,
    `create_time` DATETIME     DEFAULT NULL,
    `update_time` DATETIME     DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='权限表';

CREATE TABLE IF NOT EXISTS `user_role` (
    `id`      BIGINT NOT NULL AUTO_INCREMENT,
    `user_id` BIGINT NOT NULL,
    `role_id` BIGINT NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_role` (`user_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='用户角色关联表';

CREATE TABLE IF NOT EXISTS `role_permission` (
    `id`            BIGINT NOT NULL AUTO_INCREMENT,
    `role_id`       BIGINT NOT NULL,
    `permission_id` BIGINT NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_role_perm` (`role_id`, `permission_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='角色权限关联表';

CREATE TABLE IF NOT EXISTS `category` (
    `id`          BIGINT      NOT NULL AUTO_INCREMENT,
    `name`        VARCHAR(50) NOT NULL,
    `parent_id`   BIGINT      DEFAULT 0,
    `sort`        INT         DEFAULT 0,
    `deleted`     TINYINT     NOT NULL DEFAULT 0,
    `create_time` DATETIME    DEFAULT NULL,
    `update_time` DATETIME    DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='课程分类表';

CREATE TABLE IF NOT EXISTS `course` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT,
    `category_id` BIGINT       NOT NULL,
    `name`        VARCHAR(100) NOT NULL,
    `cover`       VARCHAR(255) DEFAULT NULL,
    `description` TEXT,
    `difficulty`  VARCHAR(20)  DEFAULT NULL,
    `status`      TINYINT      NOT NULL DEFAULT 1,
    `deleted`     TINYINT      NOT NULL DEFAULT 0,
    `create_time` DATETIME     DEFAULT NULL,
    `update_time` DATETIME     DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='课程表';

CREATE TABLE IF NOT EXISTS `course_session` (
    `id`             BIGINT       NOT NULL AUTO_INCREMENT,
    `course_id`      BIGINT       NOT NULL,
    `teacher_id`     BIGINT       NOT NULL,
    `session_name`   VARCHAR(100) NOT NULL,
    `course_type`    VARCHAR(20)  DEFAULT NULL,
    `capacity`       INT          NOT NULL DEFAULT 30,
    `selected_count` INT          NOT NULL DEFAULT 0,
    `weekday`        TINYINT      NOT NULL,
    `start_time`     TIME         NOT NULL,
    `end_time`       TIME         NOT NULL,
    `start_date`     DATE         NOT NULL,
    `end_date`       DATE         NOT NULL,
    `version`        INT          NOT NULL DEFAULT 0,
    `deleted`        TINYINT      NOT NULL DEFAULT 0,
    `create_time`    DATETIME     DEFAULT NULL,
    `update_time`    DATETIME     DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='开课计划表';

CREATE TABLE IF NOT EXISTS `chapter` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT,
    `course_id`   BIGINT       NOT NULL,
    `title`       VARCHAR(100) NOT NULL,
    `sort`        INT          DEFAULT 0,
    `deleted`     TINYINT      NOT NULL DEFAULT 0,
    `create_time` DATETIME     DEFAULT NULL,
    `update_time` DATETIME     DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='章节表';

CREATE TABLE IF NOT EXISTS `lesson` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT,
    `chapter_id`  BIGINT       NOT NULL,
    `title`       VARCHAR(100) NOT NULL,
    `video_url`   VARCHAR(255) DEFAULT NULL,
    `duration`    INT          DEFAULT NULL,
    `sort`        INT          DEFAULT 0,
    `is_free`     TINYINT      NOT NULL DEFAULT 0,
    `deleted`     TINYINT      NOT NULL DEFAULT 0,
    `create_time` DATETIME     DEFAULT NULL,
    `update_time` DATETIME     DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='课时表';

CREATE TABLE IF NOT EXISTS `enrollment` (
    `id`          BIGINT   NOT NULL AUTO_INCREMENT,
    `student_id`  BIGINT   NOT NULL,
    `session_id`  BIGINT   NOT NULL,
    `status`      TINYINT  NOT NULL DEFAULT 1,
    `create_time` DATETIME DEFAULT NULL,
    `update_time` DATETIME DEFAULT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_student_session` (`student_id`, `session_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='选课记录表';

CREATE TABLE IF NOT EXISTS `operation_log` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT,
    `user_id`     BIGINT       DEFAULT NULL,
    `username`    VARCHAR(50)  DEFAULT NULL,
    `operation`   VARCHAR(100) DEFAULT NULL,
    `method`      VARCHAR(200) DEFAULT NULL,
    `params`      TEXT,
    `ip`          VARCHAR(50)  DEFAULT NULL,
    `spend_time`  INT          DEFAULT NULL,
    `create_time` DATETIME     DEFAULT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='操作日志表';

-- ============================
-- 初始化数据
-- ============================

INSERT INTO `role` (`name`, `description`) VALUES
('ROLE_ADMIN',   '管理员'),
('ROLE_TEACHER', '教师'),
('ROLE_STUDENT', '学生');

INSERT INTO `permission` (`name`, `description`) VALUES
('course:list',    '查看课程列表'),
('course:add',     '新增课程'),
('course:edit',    '编辑课程'),
('course:delete',  '删除课程'),
('session:add',    '新增开课计划'),
('session:edit',   '编辑开课计划'),
('enrollment:add', '选课'),
('enrollment:drop','退课'),
('user:list',      '查看用户列表'),
('user:edit',      '编辑用户');

INSERT INTO `role_permission` (`role_id`, `permission_id`)
SELECT 1, id FROM `permission`;

INSERT INTO `role_permission` (`role_id`, `permission_id`)
SELECT 2, id FROM `permission` WHERE `name` IN ('course:list','session:add','session:edit');

INSERT INTO `role_permission` (`role_id`, `permission_id`)
SELECT 3, id FROM `permission` WHERE `name` IN ('course:list','enrollment:add','enrollment:drop');

-- 管理员账号（密码: admin123）
INSERT INTO `user` (`username`, `password`, `nickname`, `status`) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKVZo4MWgDwC5JKN1xKLz9.4YBWy', '管理员', 1);

INSERT INTO `user_role` (`user_id`, `role_id`) VALUES (1, 1);

INSERT INTO `category` (`name`, `parent_id`, `sort`) VALUES
('编程开发', 0, 1),
('数据科学', 0, 2),
('设计创意', 0, 3),
('Java',     1, 1),
('Python',   1, 2),
('前端开发', 1, 3),
('机器学习', 2, 1),
('数据分析', 2, 2);
