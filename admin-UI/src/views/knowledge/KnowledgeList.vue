<template>
  <div class="mgmt-page">
    <div class="mgmt-toolbar">
      <el-input v-model="search" placeholder="搜索知识条目..." prefix-icon="Search" style="width: 240px" clearable />
      <el-button type="primary" :icon="Plus">新增知识条目</el-button>
    </div>
    <div class="mgmt-card">
      <el-table :data="filtered" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="title" label="标题" min-width="220" show-overflow-tooltip />
        <el-table-column prop="category" label="分类" width="120" />
        <el-table-column prop="isActive" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.isActive ? 'success' : 'info'" size="small">{{ row.isActive ? '启用' : '禁用' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="120" />
        <el-table-column label="操作" width="200">
          <template #default>
            <el-button link type="primary" size="small">查看</el-button>
            <el-button link type="warning" size="small">编辑</el-button>
            <el-button link type="danger" size="small">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';

const search = ref('');

const items = ref([
  { id: 1, title: 'GEO优化核心方法论', category: '方法论', isActive: true, createdAt: '2026-03-15' },
  { id: 2, title: 'SEO Schema 标记指南', category: '技术文档', isActive: true, createdAt: '2026-03-20' },
  { id: 3, title: 'SaaS内容营销最佳实践', category: '行业知识', isActive: true, createdAt: '2026-04-10' },
  { id: 4, title: '医疗健康内容合规指南', category: '合规文档', isActive: true, createdAt: '2026-04-25' }
]);

const filtered = computed(() => {
  return items.value.filter((i) => !search.value || i.title.includes(search.value));
});
</script>

<style scoped>
.mgmt-page { display: flex; flex-direction: column; gap: 20px; }
.mgmt-toolbar { display: flex; align-items: center; justify-content: space-between; }
.mgmt-card { background: #fff; padding: 20px; border-radius: 16px; box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06); border: 1px solid rgba(16, 81, 201, 0.06); }
</style>
