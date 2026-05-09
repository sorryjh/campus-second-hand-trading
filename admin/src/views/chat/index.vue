<template>
  <div class="chat-manage">
    <el-card>
      <template #header><span>聊天记录管理</span></template>

      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="关键词"><el-input v-model="searchForm.keyword" placeholder="搜索用户/消息内容" clearable /></el-form-item>
        <el-form-item><el-button type="primary" @click="loadData">查询</el-button></el-form-item>
      </el-form>

      <el-table :data="tableData" v-loading="loading" stripe border>
        <el-table-column prop="id" label="会话ID" width="100" />
        <el-table-column prop="user1Name" label="用户A" width="100" />
        <el-table-column prop="user2Name" label="用户B" width="100" />
        <el-table-column prop="goodsName" label="关联商品" min-width="150" show-overflow-tooltip />
        <el-table-column prop="lastMessage" label="最后消息" min-width="200" show-overflow-tooltip />
        <el-table-column prop="messageCount" label="消息数" width="80" />
        <el-table-column prop="lastTime" label="最后时间" width="170" />
        <el-table-column label="操作" width="120">
          <template #default="{ row }"><el-button type="primary" link size="small" @click="handleView(row)">查看聊天</el-button></template>
        </el-table-column>
      </el-table>

      <el-pagination v-model:current-page="pagination.page" v-model:page-size="pagination.size" :total="pagination.total" :page-sizes="[10,20,50]" layout="total,sizes,prev,pager,next,jumper" class="pagination" @change="loadData" />
    </el-card>

    <el-dialog v-model="dialogVisible" title="聊天记录" width="600px">
      <div style="margin-bottom:10px;color:#666;">{{ currentChat.user1Name }} ↔ {{ currentChat.user2Name }}</div>
      <div class="chat-container" ref="chatContainer">
        <div v-for="msg in messages" :key="msg.id" :class="['chat-msg', msg.isSelf ? 'self' : 'other']">
          <div class="msg-avatar"><el-avatar :size="36" :src="fixImageUrl(msg.avatar) || ''" /></div>
          <div class="msg-content">{{ msg.content }}</div>
          <div class="msg-time">{{ msg.createTime?.substring(11,16) }}</div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import request from '@/utils/request'
import { fixImageUrl } from '@/utils/request'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const currentChat = ref({})
const messages = ref([])
const searchForm = reactive({ keyword: '' })
const pagination = reactive({ page: 1, size: 10, total: 0 })

async function loadData() {
  loading.value = true
  try {
    const res = await request.get('/api/admin/chats', { params: { page: pagination.page, size: pagination.size, ...searchForm } })
    if (res.data) { tableData.value = res.data.records || []; pagination.total = res.data.total || 0 }
  } catch (e) { console.error(e) }
  finally { loading.value = false }
}

async function handleView(row) {
  currentChat.value = row
  try {
    const res = await request.get(`/api/admin/chat/messages/${row.id}`)
    if (res.data) messages.value = res.data
  } catch (e) {}
  dialogVisible.value = true
}

onMounted(() => loadData())
</script>

<style scoped>.search-form{margin-bottom:20px}.pagination{margin-top:20px;display:flex;justify-content:flex-end}.chat-container{height:400px;overflow-y:auto;border:1px solid #eee;padding:15px;background:#f9f9f9}.chat-msg{display:flex;margin-bottom:12px;align-items:flex-start}.chat-msg.self{flex-direction:row-reverse}.msg-avatar{flex-shrink:0}.msg-content{max-width:60%;padding:8px 12px;border-radius:8px;background:#fff;margin:0 8px;font-size:14px;line-height:1.5}.chat-msg.self .msg-content{background:#409EFF;color:#fff}.msg-time{font-size:11px;color:#999;margin-top:4px}</style>
