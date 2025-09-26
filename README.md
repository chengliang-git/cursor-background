# 部门员工考核系统

基于 Spring Boot 3（后端）与 Vite 4 + Vue 3 + TypeScript + Element Plus（前端）的月度考核系统。支持设置“标准分类/标准内容/参考值/评分值”，评分值支持负数扣分；可导出员工当月评分明细与总分。

## 技术栈
- 后端：Spring Boot 3, Spring Data JPA, Spring Validation, MySQL, OpenAPI, Commons CSV
- 前端：Vite 4, Vue 3, TypeScript, Element Plus, Axios

## 本地运行

### 1) 准备 MySQL
- 创建数据库：`employee_eval`
- 修改 `src/main/resources/application.yml` 中 `spring.datasource.username/password`
- 首次启动会自动建表，`data.sql` 会注入示例数据

### 2) 启动后端
需要本机 Java（17+ 亦可使用 21）。若无 `mvn`，可用 IDE 直接运行 `com.example.eval.EmployeeEvalApplication`。

如安装了 Maven，在项目根目录执行：

```bash
mvn spring-boot:run
```

后端默认端口：`http://localhost:8080`

Swagger 文档：`http://localhost:8080/swagger-ui/index.html`

### 3) 启动前端
确保 Node.js 18+。

```bash
cd frontend
npm install
npm run dev
```

前端默认端口：`http://localhost:5173`

开发环境已配置代理 `/api` -> `http://localhost:8080`

## 主要功能
- 部门管理：增删改查
- 员工管理：增删改查，归属部门
- 标准管理：分类与内容，支持参考值
- 月度考核：选择年月与员工，按标准逐项评分（支持负分扣分），自动汇总总分
- 导出 CSV：每员工当月评分明细 + 总分

## API 速览
- POST `/api/evaluations/periods/ensure` 创建/获取考核周期
- POST `/api/evaluations/records` 保存员工当月评分
- GET `/api/evaluations/periods/{periodId}/employees/{employeeId}/export` 导出员工当月评分 CSV
