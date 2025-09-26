-- 创建数据库
CREATE DATABASE IF NOT EXISTS employee_evaluation CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE employee_evaluation;

-- 创建部门表
CREATE TABLE IF NOT EXISTS departments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '部门名称',
    description VARCHAR(500) COMMENT '部门描述',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='部门表';

-- 创建员工表
CREATE TABLE IF NOT EXISTS employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL COMMENT '员工姓名',
    employee_number VARCHAR(20) NOT NULL UNIQUE COMMENT '工号',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '手机号',
    department_id BIGINT NOT NULL COMMENT '部门ID',
    is_active BOOLEAN DEFAULT TRUE COMMENT '是否在职',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (department_id) REFERENCES departments(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='员工表';

-- 创建考核标准表
CREATE TABLE IF NOT EXISTS evaluation_standards (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    category VARCHAR(100) NOT NULL COMMENT '标准分类',
    content VARCHAR(500) NOT NULL COMMENT '标准内容',
    reference_value VARCHAR(1000) COMMENT '评分参考值',
    score_value DOUBLE NOT NULL COMMENT '评分值',
    is_active BOOLEAN DEFAULT TRUE COMMENT '是否启用',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='考核标准表';

-- 创建评分记录表
CREATE TABLE IF NOT EXISTS evaluation_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT NOT NULL COMMENT '员工ID',
    standard_id BIGINT NOT NULL COMMENT '标准ID',
    score DOUBLE NOT NULL COMMENT '评分值',
    remark VARCHAR(500) COMMENT '备注',
    evaluation_month DATE NOT NULL COMMENT '考核月份',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE,
    FOREIGN KEY (standard_id) REFERENCES evaluation_standards(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='评分记录表';

-- 插入示例数据
-- 插入部门数据
INSERT INTO departments (name, description) VALUES
('技术部', '负责产品研发和技术支持'),
('销售部', '负责产品销售和客户维护'),
('人事部', '负责人力资源管理'),
('财务部', '负责财务管理和会计核算');

-- 插入员工数据
INSERT INTO employees (name, employee_number, email, phone, department_id) VALUES
('张三', 'E001', 'zhangsan@company.com', '13800138001', 1),
('李四', 'E002', 'lisi@company.com', '13800138002', 1),
('王五', 'E003', 'wangwu@company.com', '13800138003', 2),
('赵六', 'E004', 'zhaoliu@company.com', '13800138004', 2),
('钱七', 'E005', 'qianqi@company.com', '13800138005', 3),
('孙八', 'E006', 'sunba@company.com', '13800138006', 4);

-- 插入考核标准数据
INSERT INTO evaluation_standards (category, content, reference_value, score_value) VALUES
('工作态度', '按时上下班，不迟到早退', '每月迟到早退不超过2次', 5.0),
('工作态度', '工作积极主动，配合度高', '主动承担工作，积极配合团队', 3.0),
('工作态度', '违反公司规章制度', '每违反一次', -2.0),
('工作能力', '按时完成工作任务', '按质按量完成分配的工作', 8.0),
('工作能力', '工作质量优秀', '工作质量超出预期', 5.0),
('工作能力', '工作出现重大失误', '造成公司损失或影响', -10.0),
('团队协作', '积极参与团队活动', '主动参与团队建设和活动', 3.0),
('团队协作', '与同事关系融洽', '与同事相处和谐，无冲突', 2.0),
('团队协作', '影响团队和谐', '与同事发生冲突或矛盾', -5.0),
('创新改进', '提出合理化建议', '提出有价值的改进建议', 5.0),
('创新改进', '参与项目创新', '积极参与创新项目', 8.0);

-- 插入评分记录数据（示例：2024年1月的评分）
INSERT INTO evaluation_records (employee_id, standard_id, score, remark, evaluation_month) VALUES
(1, 1, 5.0, '表现良好', '2024-01-01'),
(1, 4, 8.0, '按时完成任务', '2024-01-01'),
(1, 7, 3.0, '积极参与', '2024-01-01'),
(2, 1, 5.0, '表现良好', '2024-01-01'),
(2, 4, 6.0, '基本完成任务', '2024-01-01'),
(2, 7, 2.0, '一般参与', '2024-01-01'),
(3, 1, 3.0, '有迟到现象', '2024-01-01'),
(3, 4, 8.0, '工作能力强', '2024-01-01'),
(3, 7, 3.0, '积极参与', '2024-01-01');