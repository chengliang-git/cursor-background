<template>
  <el-config-provider>
    <el-container style="height: 100vh">
      <el-aside width="220px">
        <el-menu router>
          <el-menu-item index="/">仪表盘</el-menu-item>
          <el-menu-item index="/departments">部门管理</el-menu-item>
          <el-menu-item index="/employees">员工管理</el-menu-item>
          <el-menu-item index="/standards">评分标准</el-menu-item>
          <el-menu-item index="/evaluations">月度考核</el-menu-item>
        </el-menu>
      </el-aside>
      <el-container>
        <el-header>部门员工考核系统</el-header>
        <el-main>
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </el-config-provider>
  
</template>

<script setup lang="ts">
</script>

<style>
html, body, #app { height: 100%; margin: 0; }
</style>

