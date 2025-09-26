<template>
  <el-container class="app-container">
    <el-header class="app-header">
      <div class="header-content">
        <h1>员工考核系统</h1>
        <el-menu
          :default-active="$route.path"
          mode="horizontal"
          router
          class="header-menu"
        >
          <el-menu-item index="/departments">部门管理</el-menu-item>
          <el-menu-item index="/employees">员工管理</el-menu-item>
          <el-menu-item index="/standards">考核标准</el-menu-item>
          <el-menu-item index="/evaluations">考核评分</el-menu-item>
        </el-menu>
      </div>
    </el-header>
    <el-main class="app-main">
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'

onMounted(() => {
  console.log('员工考核系统已启动')
})
</script>

<style scoped>
.app-container {
  height: 100vh;
}

.app-header {
  background-color: #409eff;
  color: white;
  padding: 0;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.header-content {
  display: flex;
  align-items: center;
  height: 100%;
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.header-content h1 {
  margin: 0 40px 0 0;
  font-size: 24px;
  font-weight: bold;
}

.header-menu {
  background-color: transparent;
  border-bottom: none;
}

.header-menu .el-menu-item {
  color: white;
  border-bottom: 2px solid transparent;
}

.header-menu .el-menu-item:hover,
.header-menu .el-menu-item.is-active {
  background-color: rgba(255, 255, 255, 0.1);
  border-bottom-color: white;
}

.app-main {
  background-color: #f5f5f5;
  padding: 20px;
}
</style>