#!/bin/bash

echo "=== 员工考核系统启动脚本 ==="

# 检查Java环境
if ! command -v java &> /dev/null; then
    echo "错误: 未找到Java环境，请先安装JDK 17+"
    exit 1
fi

# 检查Node.js环境
if ! command -v node &> /dev/null; then
    echo "错误: 未找到Node.js环境，请先安装Node.js 16+"
    exit 1
fi

# 检查MySQL连接
echo "检查MySQL连接..."
if ! mysql -u root -p123456 -e "SELECT 1;" &> /dev/null; then
    echo "警告: 无法连接到MySQL数据库，请确保MySQL服务已启动且密码正确"
    echo "默认连接信息: host=localhost, port=3306, user=root, password=123456"
    echo "如需修改，请编辑 backend/src/main/resources/application.yml"
fi

# 创建数据库和表
echo "初始化数据库..."
mysql -u root -p123456 < database/init.sql

# 启动后端服务
echo "启动后端服务..."
cd backend
mvn clean install -DskipTests
mvn spring-boot:run &
BACKEND_PID=$!

# 等待后端服务启动
echo "等待后端服务启动..."
sleep 10

# 启动前端服务
echo "启动前端服务..."
cd ../frontend
npm install
npm run dev &
FRONTEND_PID=$!

echo "=== 服务启动完成 ==="
echo "后端服务: http://localhost:8080"
echo "前端服务: http://localhost:3000"
echo ""
echo "按 Ctrl+C 停止所有服务"

# 等待用户中断
trap "echo '正在停止服务...'; kill $BACKEND_PID $FRONTEND_PID; exit" INT
wait