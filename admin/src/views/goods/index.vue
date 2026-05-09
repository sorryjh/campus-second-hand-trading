<template>
  <div class="goods-container">
    <div class="page-header">
      <h2>商品管理</h2>
    </div>

    <div class="search-bar">
      <el-input v-model="searchKeyword" placeholder="搜索商品名称" style="width: 250px" clearable @clear="loadGoods">
        <template #append>
          <el-button @click="loadGoods">搜索</el-button>
        </template>
      </el-input>
      <el-select v-model="statusFilter" placeholder="状态筛选" clearable @change="loadGoods" style="width: 120px; margin-left: 10px">
        <el-option label="正常" :value="1" />
        <el-option label="已下架" :value="0" />
      </el-select>
    </div>

    <el-table :data="goodsList" style="width: 100%" v-loading="loading">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="商品名称" min-width="200">
        <template #default="{ row }">
          <el-tooltip :content="row.name" placement="top" :show-after="500">
            <span class="goods-name">{{ row.name }}</span>
          </el-tooltip>
        </template>
      </el-table-column>
      <el-table-column label="图片" width="100">
        <template #default="{ row }">
          <el-image 
            v-if="row.images"
            :src="getImageUrl(row.images)" 
            style="width: 60px; height: 60px; border-radius: 4px"
            fit="cover"
            :preview-src-list="[getImageUrl(row.images)]"
          />
          <span v-else class="no-image">暂无图片</span>
        </template>
      </el-table-column>
      <el-table-column prop="price" label="价格" width="100">
        <template #default="{ row }">
          <span class="price">¥{{ row.price?.toFixed(2) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="categoryId" label="分类" width="120">
        <template #default="{ row }">
          <el-tag size="small">{{ getCategoryName(row.categoryId) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="itemCondition" label="成色" width="80" />
      <el-table-column prop="viewCount" label="浏览" width="80" />
      <el-table-column prop="status" label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
            {{ row.status === 1 ? '正常' : '已下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="发布时间" width="170" />
      <el-table-column label="操作" width="250" fixed="right">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="openEditDialog(row)">编辑</el-button>
          <el-button 
            size="small" 
            :type="row.status === 1 ? 'warning' : 'success'"
            @click="toggleStatus(row)"
          >
            {{ row.status === 1 ? '下架' : '上架' }}
          </el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination">
      <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="[10, 20, 50]"
        layout="total, sizes, prev, pager, next"
        :total="total"
        @size-change="loadGoods"
        @current-change="loadGoods"
      />
    </div>

    <el-dialog v-model="editDialogVisible" title="编辑商品" width="600px" destroy-on-close>
      <el-form :model="editForm" label-width="80px">
        <el-form-item label="商品名称">
          <el-input v-model="editForm.name" placeholder="请输入商品名称" />
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="editForm.price" :min="0" :precision="2" style="width: 100%" />
        </el-form-item>
        <el-form-item label="分类">
          <el-select v-model="editForm.categoryId" placeholder="选择分类" style="width: 100%">
            <el-option v-for="cat in categories" :key="cat.id" :label="cat.name" :value="cat.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="成色">
          <el-select v-model="editForm.itemCondition" placeholder="选择成色" style="width: 100%">
            <el-option label="全新" value="全新" />
            <el-option label="99新" value="99新" />
            <el-option label="95新" value="95新" />
            <el-option label="9成新" value="9成新" />
            <el-option label="85新" value="85新" />
            <el-option label="8成新" value="8成新" />
          </el-select>
        </el-form-item>
        <el-form-item label="交易方式">
          <el-input v-model="editForm.tradeMethod" placeholder="如：当面交易" />
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input v-model="editForm.contactInfo" placeholder="微信号/QQ/手机号" />
        </el-form-item>
        <el-form-item label="商品描述">
          <el-input v-model="editForm.productDescription" type="textarea" :rows="4" placeholder="请输入商品描述" />
        </el-form-item>
        <el-form-item label="商品图片">
          <el-upload
            :action="uploadUrl"
            :headers="uploadHeaders"
            :on-success="handleUploadSuccess"
            :file-list="editForm.fileList"
            list-type="picture-card"
            :limit="5"
          >
            <el-icon><Plus /></el-icon>
          </el-upload>
          <div class="image-tip">支持jpg/png，最多5张</div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="saving" @click="saveEdit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { goodsApi } from '@/api/index'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { fixImageUrl } from '@/utils/request'

const loading = ref(false)
const saving = ref(false)
const goodsList = ref([])
const searchKeyword = ref('')
const statusFilter = ref(null)
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const editDialogVisible = ref(false)
const editForm = ref({
  id: null,
  name: '',
  price: 0,
  categoryId: '',
  itemCondition: '',
  tradeMethod: '',
  contactInfo: '',
  productDescription: '',
  images: '',
  fileList: []
})

const categories = [
  { id: 'electronics', name: '数码产品' },
  { id: 'books', name: '图书文具' },
  { id: 'clothes', name: '服饰鞋包' },
  { id: 'sports', name: '运动户外' },
  { id: 'beauty', name: '美妆护肤' },
  { id: 'furniture', name: '家居日用' },
  { id: 'gameaccounts', name: '游戏账号' },
  { id: 'free', name: '免费赠送' },
  { id: 'other', name: '其他物品' }
]

const uploadUrl = '/api/goods/upload'
const uploadHeaders = computed(() => ({
  token: localStorage.getItem('admin_token') || ''
}))

const getCategoryName = (categoryId) => {
  const category = categories.find(c => c.id === categoryId)
  return category ? category.name : categoryId || '未分类'
}

const getImageUrl = (images) => {
  if (!images) return ''
  const firstImage = images.split(',')[0].trim()
  return fixImageUrl(firstImage)
}

const loadGoods = async () => {
  loading.value = true
  try {
    const res = await goodsApi.getList({
      page: currentPage.value,
      size: pageSize.value,
      keyword: searchKeyword.value,
      status: statusFilter.value
    })
    const pageData = res.data || res
    goodsList.value = pageData.records || []
    total.value = pageData.total || 0
  } catch (error) {
    console.error('加载商品失败', error)
    ElMessage.error('加载商品失败')
  } finally {
    loading.value = false
  }
}

const toggleStatus = async (row) => {
  try {
    await goodsApi.updateStatus(row.id, row.status === 1 ? 0 : 1)
    ElMessage.success('状态更新成功')
    loadGoods()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

const handleDelete = (row) => {
  ElMessageBox.confirm('确定删除该商品？删除后无法恢复', '确认删除', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    try {
      await goodsApi.delete(row.id)
      ElMessage.success('删除成功')
      loadGoods()
    } catch (error) {
      ElMessage.error('删除失败')
    }
  }).catch(() => {})
}

const openEditDialog = (row) => {
  const imageList = row.images ? row.images.split(',').map((url, index) => {
    return { name: `图片${index + 1}`, url: fixImageUrl(url.trim()) }
  }) : []

  editForm.value = {
    id: row.id,
    name: row.name || '',
    price: row.price || 0,
    categoryId: row.categoryId || '',
    itemCondition: row.itemCondition || '',
    tradeMethod: row.tradeMethod || '',
    contactInfo: row.contactInfo || '',
    productDescription: row.productDescription || '',
    images: row.images || '',
    fileList: imageList
  }
  editDialogVisible.value = true
}

const handleUploadSuccess = (response) => {
  if (response.code === 200) {
    const currentImages = editForm.value.images ? editForm.value.images + ',' : ''
    editForm.value.images = currentImages + response.data
    ElMessage.success('上传成功')
  } else {
    ElMessage.error('上传失败')
  }
}

const saveEdit = async () => {
  if (!editForm.value.name) {
    ElMessage.warning('请输入商品名称')
    return
  }
  saving.value = true
  try {
    await goodsApi.update(editForm.value.id, {
      name: editForm.value.name,
      price: editForm.value.price,
      categoryId: editForm.value.categoryId,
      itemCondition: editForm.value.itemCondition,
      tradeMethod: editForm.value.tradeMethod,
      contactInfo: editForm.value.contactInfo,
      productDescription: editForm.value.productDescription,
      images: editForm.value.images
    })
    ElMessage.success('保存成功')
    editDialogVisible.value = false
    loadGoods()
  } catch (error) {
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  loadGoods()
})
</script>

<style scoped>
.goods-container {
  padding: 20px;
}

.page-header {
  margin-bottom: 20px;
}

.page-header h2 {
  margin: 0;
  font-size: 20px;
}

.search-bar {
  margin-bottom: 20px;
  display: flex;
  align-items: center;
}

.goods-name {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  display: block;
  max-width: 200px;
}

.price {
  color: #f56c6c;
  font-weight: bold;
}

.no-image {
  color: #c0c4cc;
  font-size: 12px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.image-tip {
  font-size: 12px;
  color: #999;
  margin-top: 5px;
}
</style>
