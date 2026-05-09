<template>
  <div class="school-manage">
    <el-card>
      <template #header>
        <div class="card-header"><span>学校管理</span><el-button type="primary" @click="handleAdd"><el-icon><Plus /></el-icon> 新增学校</el-button></div>
      </template>

      <el-table :data="tableData" v-loading="loading" stripe border>
        <el-table-column prop="id" label="ID" width="100" />
        <el-table-column prop="name" label="学校名称" min-width="200" />
        <el-table-column prop="code" label="学校代码" width="120" />
        <el-table-column prop="address" label="地址" min-width="200" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }"><el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">{{ row.status === 1 ? '启用' : '禁用' }}</el-tag></template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">编辑</el-button>
            <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)"><template #reference><el-button type="danger" link size="small">删除</el-button></template></el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="450px" @close="resetForm">
      <el-form ref="formRef" :model="form" :rules="formRules" label-width="80px">
        <el-form-item label="学校名" prop="name"><el-input v-model="form.name" placeholder="请输入学校名称" /></el-form-item>
        <el-form-item label="学校代码" prop="code"><el-input v-model="form.code" placeholder="如：hbeu" /></el-form-item>
        <el-form-item label="地址"><el-input v-model="form.address" placeholder="请输入地址" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('新增学校')
const submitLoading = ref(false)
const formRef = ref(null)
const form = reactive({ id: null, name: '', code: '', address: '' })
const formRules = { name: [{ required: true, message: '请输入学校名称', trigger: 'blur' }], code: [{ required: true, message: '请输入学校代码', trigger: 'blur' }] }

async function loadData() {
  loading.value = true
  try { const res = await request.get('/api/school/list'); if (res.data) tableData.value = res.data }
  catch (e) { console.error(e) }
  finally { loading.value = false }
}

function handleAdd() { dialogTitle.value = '新增学校'; dialogVisible.value = true }

function handleEdit(row) {
  dialogTitle.value = '编辑学校'; Object.assign(form, { id: row.id, name: row.name, code: row.code, address: row.address }); dialogVisible.value = true
}

async function handleDelete(id) {
  try { await request.delete(`/api/school/delete/${id}`); ElMessage.success('删除成功'); loadData() }
  catch (e) { ElMessage.error('删除失败') }
}

function resetForm() { formRef.value?.resetFields(); Object.assign(form, { id: null, name: '', code: '', address: '' }) }

async function handleSubmit() {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        if (form.id) await request.put('/api/school/update', form)
        else await request.post('/api/school/add', form)
        ElMessage.success(form.id ? '更新成功' : '创建成功'); dialogVisible.value = false; loadData()
      } catch (e) { ElMessage.error('操作失败') }
      finally { submitLoading.value = false }
    }
  })
}

onMounted(() => loadData())
</script>

<style scoped>.card-header{display:flex;justify-content:space-between;align-items:center;}</style>
