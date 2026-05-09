<template>
  <div class="role-manage">
    <el-card>
      <template #header><span>角色权限管理</span></template>

      <el-table :data="roles" stripe border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="角色名称" width="150" />
        <el-table-column prop="code" label="角色标识" width="150" />
        <el-table-column prop="description" label="描述" />
        <el-table-column prop="userCount" label="用户数" width="100">
          <template #default="{ row }"><el-tag size="small">{{ row.userCount || 0 }}</el-tag></template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">编辑权限</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" title="编辑角色权限" width="500px">
      <div v-for="role in roles" :key="role.id" style="margin-bottom: 15px;">
        <h4>{{ role.name }} ({{ role.code }})</h4>
        <el-checkbox-group v-model="role.permissions">
          <el-checkbox label="user:view">查看用户</el-checkbox>
          <el-checkbox label="user:edit">编辑用户</el-checkbox>
          <el-checkbox label="goods:view">查看商品</el-checkbox>
          <el-checkbox label="goods:edit">管理商品</el-checkbox>
          <el-checkbox label="order:view">查看订单</el-checkbox>
          <el-checkbox label="order:edit">管理订单</el-checkbox>
          <el-checkbox label="content:manage">内容管理</el-checkbox>
          <el-checkbox label="system:setting">系统设置</el-checkbox>
        </el-checkbox-group>
      </div>
      <template #footer><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" @click="dialogVisible = false">保存</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const dialogVisible = ref(false)
const roles = ref([
  { id: 1, name: '超级管理员', code: 'admin', description: '拥有所有权限', userCount: 1, permissions: ['user:view','user:edit','goods:view','goods:edit','order:view','order:edit','content:manage','system:setting'] },
  { id: 2, name: '普通管理员', code: 'moderator', description: '可管理内容和商品', userCount: 0, permissions: ['goods:view','goods:edit','content:manage'] },
  { id: 3, name: '普通用户', code: 'user', description: '只能浏览和交易', userCount: 10, permissions: [] }
])

function handleEdit(row) {
  dialogVisible.value = true
}

onMounted(() => {})
</script>
