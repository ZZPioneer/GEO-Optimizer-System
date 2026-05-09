<template>
  <div class="mgmt-page">
    <div class="mgmt-toolbar">
      <el-input v-model="search" placeholder="搜索工作流..." prefix-icon="Search" style="width: 240px" clearable />
      <el-button type="primary" :icon="Plus">新增工作流</el-button>
    </div>
    <div class="mgmt-card">
      <el-table :data="filtered" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="brand" label="品牌" min-width="140" />
        <el-table-column prop="usp" label="核心卖点" min-width="200" show-overflow-tooltip />
        <el-table-column prop="step" label="当前步骤" width="100">
          <template #default="{ row }">
            <el-tag :type="row.step === 6 ? 'success' : row.step >= 3 ? '' : 'info'" size="small">步骤 {{ row.step }}/6</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="geoScore" label="GEO评分" width="100">
          <template #default="{ row }">
            <span :style="{ color: row.geoScore >= 90 ? '#67c23a' : '#1051c9', fontWeight:700 }">{{ row.geoScore ?? '-' }}</span>
          </template>
        </el-table-column>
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
  { id: 1, brand: 'GEO优化系统', usp: '全流程自动化,AI驱动,多平台分发', step: 6, geoScore: 92, createdAt: '2026-04-01' },
  { id: 2, brand: '星辰科技SaaS平台', usp: '弹性扩展,按需付费,安全可靠', step: 3, geoScore: null, createdAt: '2026-04-15' },
  { id: 3, brand: '云帆网络', usp: '高性能,低延迟,全球覆盖', step: 1, geoScore: null, createdAt: '2026-05-01' }
]);

const filtered = computed(() => {
  return items.value.filter((i) => !search.value || i.brand.includes(search.value) || i.usp.includes(search.value));
});
</script>

<style scoped>
.mgmt-page { display: flex; flex-direction: column; gap: 20px; }
.mgmt-toolbar { display: flex; align-items: center; justify-content: space-between; }
.mgmt-card { background: #fff; padding: 20px; border-radius: 16px; box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06); border: 1px solid rgba(16, 81, 201, 0.06); }
</style>
