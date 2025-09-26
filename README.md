# 员工考核系统

基于SpringBoot3 + Vue3 + TypeScript + Element Plus的部门员工考核系统

## 功能特性

- **部门管理**: 支持部门的增删改查操作
- **员工管理**: 支持员工的增删改查，按部门筛选
- **考核标准管理**: 支持考核标准的分类管理，支持正负分
- **考核评分**: 支持员工月度考核评分录入
- **报表导出**: 支持导出员工考核明细和总分Excel报表

## 技术栈

### 后端
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL 8.0
- Apache POI (Excel导出)
- Maven

### 前端
- Vue 3.3.8
- TypeScript 5.2.2
- Vite 5.0.0
- Element Plus 2.4.4
- Vue Router 4.2.5
- Pinia 2.1.7
- Axios 1.6.2

## 数据库设计

### 表结构

1. **departments** - 部门表
   - id: 主键
   - name: 部门名称
   - description: 部门描述

2. **employees** - 员工表
   - id: 主键
   - name: 员工姓名
   - employee_number: 工号
   - email: 邮箱
   - phone: 手机号
   - department_id: 部门ID
   - is_active: 是否在职

3. **evaluation_standards** - 考核标准表
   - id: 主键
   - category: 标准分类
   - content: 标准内容
   - reference_value: 评分参考值
   - score_value: 评分值（正数为加分，负数为扣分）
   - is_active: 是否启用

4. **evaluation_records** - 评分记录表
   - id: 主键
   - employee_id: 员工ID
   - standard_id: 标准ID
   - score: 评分值
   - remark: 备注
   - evaluation_month: 考核月份
   - created_at: 创建时间
   - updated_at: 更新时间

## 快速开始

### 环境要求

- JDK 17+
- Node.js 16+
- MySQL 8.0+

### 数据库配置

1. 创建数据库
```sql
CREATE DATABASE employee_evaluation CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 修改后端配置文件 `backend/src/main/resources/application.yml` 中的数据库连接信息

### 后端启动

1. 进入后端目录
```bash
cd backend
```

2. 安装依赖并启动
```bash
mvn clean install
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 前端启动

1. 进入前端目录
```bash
cd frontend
```

2. 安装依赖
```bash
npm install
```

3. 启动开发服务器
```bash
npm run dev
```

前端应用将在 http://localhost:3000 启动

## API接口

### 部门管理
- GET `/api/departments` - 获取所有部门
- POST `/api/departments` - 创建部门
- PUT `/api/departments/{id}` - 更新部门
- DELETE `/api/departments/{id}` - 删除部门
- GET `/api/departments/search?name={name}` - 搜索部门

### 员工管理
- GET `/api/employees` - 获取所有员工
- POST `/api/employees` - 创建员工
- PUT `/api/employees/{id}` - 更新员工
- DELETE `/api/employees/{id}` - 删除员工
- GET `/api/employees/department/{departmentId}` - 获取部门员工
- GET `/api/employees/search?name={name}` - 搜索员工

### 考核标准管理
- GET `/api/standards` - 获取所有标准
- GET `/api/standards/active` - 获取启用的标准
- POST `/api/standards` - 创建标准
- PUT `/api/standards/{id}` - 更新标准
- DELETE `/api/standards/{id}` - 删除标准
- GET `/api/standards/categories` - 获取所有分类

### 评分记录管理
- GET `/api/records` - 获取所有记录
- POST `/api/records` - 创建记录
- PUT `/api/records/{id}` - 更新记录
- DELETE `/api/records/{id}` - 删除记录
- GET `/api/records/employee/{employeeId}/month?evaluationMonth={month}` - 获取员工月度记录
- GET `/api/records/department/{departmentId}/month?evaluationMonth={month}` - 获取部门月度记录

### 导出功能
- GET `/api/export/employee/{employeeId}/evaluation?evaluationMonth={month}` - 导出员工考核报表

## 使用说明

1. **部门管理**: 在部门管理页面可以添加、编辑、删除部门信息
2. **员工管理**: 在员工管理页面可以添加、编辑、删除员工信息，支持按部门筛选
3. **考核标准管理**: 在考核标准管理页面可以设置考核标准，支持正负分
4. **考核评分**: 在考核评分页面可以录入员工月度考核评分
5. **报表导出**: 支持导出员工考核明细和总分Excel报表

## 注意事项

- 评分值为正数表示加分，负数表示扣分
- 员工必须关联到部门才能进行考核
- 考核标准需要启用状态才能使用
- 导出功能需要选择具体的员工和考核月份

## 开发说明

### 后端开发
- 使用Spring Boot 3.2.0
- 数据库操作使用Spring Data JPA
- 使用Hibernate自动建表
- Excel导出使用Apache POI

### 前端开发
- 使用Vue 3 Composition API
- 状态管理使用Pinia
- UI组件使用Element Plus
- 构建工具使用Vite

## 许可证

MIT License