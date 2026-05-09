<template>
  <div class="banner-manage">
    <el-card>
      <template #header>
        <div class="card-header"><span>轮播图管理</span><el-button type="primary" @click="handleAdd"><el-icon><Plus /></el-icon> 新增轮播图</el-button></div>
      </template>

      <el-table :data="tableData" v-loading="loading" stripe border>
        <el-table-column label="图片" width="150">
          <template #default="{ row }"><el-image :src="fixImageUrl(row.imageUrl)" style="width:120px;height:60px" fit="cover" :preview-src-list="[fixImageUrl(row.imageUrl)]" /></template>
        </el-table-column>
        <el-table-column prop="title" label="标题" min-width="200" />
        <el-table-column prop="linkUrl" label="链接地址" min-width="200" show-overflow-tooltip />
        <el-table-column prop="sort" label="排序" width="80" />
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }"><el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">{{ row.status === 1 ? '启用' : '禁用' }}</el-tag></template>
        </el-table-column>
        <el-table-column label="操作" width="220">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button :type="row.status === 1 ? 'warning' : 'success'" link size="small" @click="handleToggleStatus(row)">{{ row.status === 1 ? '禁用' : '启用' }}</el-button>
            <el-popconfirm title="确定删除？" @confirm="handleDelete(row.id)"><template #reference><el-button type="danger" link size="small">删除</el-button></template></el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px" @close="resetForm">
      <el-form ref="formRef" :model="form" :rules="formRules" label-width="80px">
        <el-form-item label="标题" prop="title"><el-input v-model="form.title" placeholder="请输入标题" /></el-form-item>
        <el-form-item label="图片URL" prop="imageUrl"><el-input v-model="form.imageUrl" placeholder="请输入图片URL" /></el-form-item>
        <el-form-item label="链接"><el-input v-model="form.linkUrl" placeholder="点击跳转链接（可选）" /></el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sort" :min="0" :max="999" /></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { fixImageUrl } from '@/utils/request'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('新增轮播图')
const submitLoading = ref(false)
const formRef = ref(null)
const form = reactive({ id: null, title: '', imageUrl: '', linkUrl: '', sort: 0 })
const formRules = { title: [{ required: true, message: '请输入标题', trigger: 'blur' }], imageUrl: [{ required: true, message: '请输入图片URL', trigger: 'blur' }] }

async function loadData() {
  loading.value = true
  try { const res = await request.get('/api/banner/list'); if (res.data) tableData.value = res.data }
  catch (e) { console.error(e) }
  finally { loading.value = false }
}

function handleAdd() { dialogTitle.value = '新增轮播图'; dialogVisible.value = true }

function handleEdit(row) {
  dialogTitle.value = '编辑轮播图'; Object.assign(form, { id: row.id, title: row.title, imageUrl: row.imageUrl, linkUrl: row.linkUrl, sort: row.sort }); dialogVisible.value = true
}

async function handleToggleStatus(row) {
  try { await request.put('/api/banner/update', { id: row.id, status: row.status === 1 ? 0 : 1 }); ElMessage.success('操作成功'); loadData() }
  catch (e) { ElMessage.error('操作失败') }
}

async function handleDelete(id) {
  try { await request.delete(`/api/banner/delete/${id}`); ElMessage.success('删除成功'); loadData() }
  catch (e) { ElMessage.error('删除失败') }
}

function resetForm() { formRef.value?.resetFields(); Object.assign(form, { id: null, title: '', imageUrl: '', linkUrl: '', sort: 0 }) }

async function handleSubmit() {
  if (!formRef.value) return
  await formRef.value.validate(async (valid) => {
    if (valid) {
      submitLoading.value = true
      try {
        if (form.id) await request.put('/api/banner/update', form)
        else await request.post('/api/banner/add', form)
        ElMessage.success(form.id ? '更新成功' : '创建成功'); dialogVisible.value = false; loadData()
      } catch (e) { ElMessage.error('操作失败') }
      finally { submitLoading.value = false }
    }
  })
}

onMounted(() => loadData())
</script>

<style scoped>.card-header{display:flex;justify-content:space-between;align-items:center;}</style>
