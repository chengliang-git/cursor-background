INSERT INTO departments (id, name, description, created_at, updated_at) VALUES
  (1, '人事部', '招聘与员工关系', NOW(), NOW()),
  (2, '研发部', '产品研发', NOW(), NOW())
ON DUPLICATE KEY UPDATE name = VALUES(name), description = VALUES(description);

INSERT INTO employees (id, name, job_title, department_id, created_at, updated_at) VALUES
  (1, '张三', '工程师', 2, NOW(), NOW()),
  (2, '李四', '工程师', 2, NOW(), NOW()),
  (3, '王五', 'HR', 1, NOW(), NOW())
ON DUPLICATE KEY UPDATE name = VALUES(name), job_title = VALUES(job_title), department_id = VALUES(department_id);

INSERT INTO standard_categories (id, name, description, created_at, updated_at) VALUES
  (1, '出勤', '考勤情况', NOW(), NOW()),
  (2, '质量', '工作质量', NOW(), NOW())
ON DUPLICATE KEY UPDATE name = VALUES(name), description = VALUES(description);

INSERT INTO standard_items (id, content, reference_value, category_id, created_at, updated_at) VALUES
  (1, '迟到/早退', -1, 1, NOW(), NOW()),
  (2, '请假', -2, 1, NOW(), NOW()),
  (3, 'Bug 修复及时性', 2, 2, NOW(), NOW()),
  (4, '代码规范', 1, 2, NOW(), NOW())
ON DUPLICATE KEY UPDATE content = VALUES(content), reference_value = VALUES(reference_value), category_id = VALUES(category_id);

