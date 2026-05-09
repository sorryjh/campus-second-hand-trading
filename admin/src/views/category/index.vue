<template>
  <div class="category-manage">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>分类管理</span>
          <el-button type="primary" @click="handleAdd"><el-icon><Plus /></el-icon> 新增分类</el-button>
        </div>
      </template>

      <el-table :data="tableData" v-loading="loading" stripe border row-key="id" default-expand-all :tree-props="{ children: 'children' }">
        <el-table-column prop="name" label="分类名称" min-width="200" />
        <el-table-column prop="id" label="ID" width="100" />
        <el-table-column prop="sort" label="排序" width="80" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">{{ row.status === 1 ? '启用' : '禁用' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button
              :type="row.status === 1 ? 'warning' : 'success'"
              link size="small"
              @click="handleToggleStatus(row)"
            >{{ row.status === 1 ? '禁用' : '启用' }}</el-button>
            <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)">
              <template #reference><el-button type="danger" link size="small">删除</el-button></template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="450px" @close="resetForm">
      <el-form ref="formRef" :model="form" :rules="formRules" label-width="80px">
        <el-form-item label="分类名" prop="name"><el-input v-model="form.name" placeholder="请输入分类名称" /></el-form-item>
        <el-form-item label="父级分类"><el-select v-model="form.parentId" placeholder="选择父级分类（可选）" clearable><el-option v-for="cat in tableData" :key="cat.id" :label="cat.name" :value="cat.id" /></el-select></el-form-item>
        <el-form-item label="排序" prop="sort"><el-input-number v-model="form.sort" :min="0" :max="999" /></el-form-item>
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
const dialogTitle = ref('新增分类')
const submitLoading = ref(false)
const formRef = ref(null)
const form = reactive({ id: null, name: '', parentId: null, sort: 0 })
const formRules = { name: [{ required: true, message: '请输入分类名称', trigger: 'blur' }] }

async function loadData() {
  loading.value = true
  try {
    const res = await request.get('/api/category/list')
    if (res.data) tableData.value = res.data
  } catch (e) { console.error(e) }
  finally { loading.value = false }
}

function handleAdd() {
  dialogTitle.value = '新增分类'; dialogVisible.value = true
}

function handleEdit(row) {
  dialogTitle.value = '编辑分类'; Object.assign(form, { id: row.id, name: row.name, parentId: row.parentId, sort: row.sort }); dialogVisible.value = true
}

async function handleToggleStatus(row) {
  try {
    await request.put(`/api/category/update`, { id: row.id, status: row.status === 1 ? 0 : 1 })
    ElMessage.success('操作成功'); loadData()
  } catch (e) { ElMessage.error('操作失败') }
}

async function handleDelete(id) {
  try {
    await request.delete(`/api/category/delete/${id}`)
    ElMessage.success('删除成功'); loadData()
  } catch (e) { ElMessage.error('删除失败') }
}

function resetForm() {
  formRef.value?.resetFields(); Object.assign(form, { id: null, name: '', parentId: null, sort: 0 })
}

async function handleSubmit() {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        if (form.id) await request.put('/api/category/update', form)
        else await request.post('/api/category/add', form)
        ElMessage.success(form.id ? '更新成功' : '创建成功'); dialogVisible.value = false; loadData()
      } catch (e) { ElMessage.error('操作失败') }
      finally { submitLoading.value = false }
    }
  })
}

onMounted(() => { loadData() })
</script>

<style scoped>
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>
