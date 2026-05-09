<template>
  <div class="mgmt-page">
    <div class="mgmt-toolbar">
      <el-input v-model="search" placeholder="搜索场景分析..." prefix-icon="Search" style="width: 240px" clearable />
      <el-button type="primary" :icon="Plus">新增场景分析</el-button>
    </div>
    <div class="mgmt-card">
      <el-table :data="filtered" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="companyData" label="企业资料" min-width="280" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 'done' ? 'success' : 'warning'" size="small">
              {{ row.status === 'done' ? '已完成' : '分析中' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="selectedCount" label="选中问题数" width="110" />
        <el-table-column prop="totalCount" label="总问题数" width="100" />
        <el-table-column prop="createdAt" label="创建时间" width="120" />
        <el-table-column label="操作" width="160">
          <template #default>
            <el-button link type="primary" size="small">查看</el-button>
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
  { id: 1, companyData: 'GEO优化系统是一款面向AI时代的生成式引擎优化工具...', status: 'done', selectedCount: 3, totalCount: 4, createdAt: '2026-04-05' },
  { id: 2, companyData: '星辰科技专注于企业级SaaS和云计算服务...', status: 'done', selectedCount: 2, totalCount: 3, createdAt: '2026-04-18' },
  { id: 3, companyData: '智慧医疗科技研发AI辅助诊断系统...', status: 'analyzing', selectedCount: 0, totalCount: 3, createdAt: '2026-05-05' }
]);

const filtered = computed(() => {
  return items.value.filter((i) => !search.value || i.companyData.includes(search.value));
});
</script>

<style scoped>
.mgmt-page { display: flex; flex-direction: column; gap: 20px; }
.mgmt-toolbar { display: flex; align-items: center; justify-content: space-between; }
.mgmt-card { background: #fff; padding: 20px; border-radius: 16px; box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06); border: 1px solid rgba(16, 81, 201, 0.06); }
</style>
