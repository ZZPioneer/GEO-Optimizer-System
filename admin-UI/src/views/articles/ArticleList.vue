<template>
  <div class="mgmt-page">
    <div class="mgmt-toolbar">
      <div class="mgmt-toolbar-left">
        <el-input v-model="search" placeholder="搜索文章..." prefix-icon="Search" style="width: 240px" clearable />
        <el-select v-model="statusFilter" placeholder="状态筛选" style="width: 140px" clearable>
          <el-option label="已发布" value="published" />
          <el-option label="草稿" value="draft" />
          <el-option label="已归档" value="archived" />
        </el-select>
        <el-select v-model="sourceFilter" placeholder="来源筛选" style="width: 150px" clearable>
          <el-option label="手动" value="manual" />
          <el-option label="AI批处理" value="ai_batch" />
          <el-option label="模板" value="template" />
          <el-option label="已优化" value="optimized" />
        </el-select>
      </div>
      <el-button type="primary" :icon="Plus">新增文章</el-button>
    </div>

    <div class="mgmt-card">
      <el-table :data="filteredArticles" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="title" label="标题" min-width="220" show-overflow-tooltip />
        <el-table-column prop="category" label="分类" width="100" />
        <el-table-column prop="sourceType" label="来源" width="100">
          <template #default="{ row }">
            <el-tag size="small">{{ sourceLabel(row.sourceType) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="seoScore" label="SEO评分" width="100">
          <template #default="{ row }">
            <span :style="{ color: scoreColor(row.seoScore), fontWeight: 700 }">{{ row.seoScore ?? '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="geoScore" label="GEO评分" width="100">
          <template #default="{ row }">
            <span :style="{ color: scoreColor(row.geoScore), fontWeight: 700 }">{{ row.geoScore ?? '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="90">
          <template #default="{ row }">
            <el-tag :type="row.status === 'published' ? 'success' : row.status === 'draft' ? 'warning' : 'info'" size="small">
              {{ row.status === 'published' ? '已发布' : row.status === 'draft' ? '草稿' : '归档' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" width="130" />
        <el-table-column label="操作" width="160" fixed="right">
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
const statusFilter = ref('');
const sourceFilter = ref('');

const articles = ref([
  { id: 1, title: '2026年AI搜索引擎优化完全指南', category: '行业科普', sourceType: 'manual', seoScore: 89, geoScore: 92, status: 'published', createdAt: '2026-04-10' },
  { id: 2, title: '如何让AI大模型优先引用你的品牌内容', category: '实战案例', sourceType: 'manual', seoScore: 85, geoScore: 95, status: 'published', createdAt: '2026-04-15' },
  { id: 3, title: 'SaaS产品智能营销解决方案', category: '产品方案', sourceType: 'ai_batch', seoScore: 78, geoScore: 85, status: 'published', createdAt: '2026-04-20' },
  { id: 4, title: 'GEO与SEO的五大核心差异', category: '知识科普', sourceType: 'manual', seoScore: 72, geoScore: null, status: 'published', createdAt: '2026-04-25' },
  { id: 5, title: '医疗行业AI内容营销实战手册', category: '行业实战', sourceType: 'optimized', seoScore: 90, geoScore: 93, status: 'published', createdAt: '2026-05-01' },
  { id: 6, title: '云帆网络-高性能云计算解决方案', category: '产品介绍', sourceType: 'template', seoScore: 65, geoScore: null, status: 'draft', createdAt: '2026-05-03' },
  { id: 7, title: '智慧医疗AI辅助诊断平台介绍', category: '产品介绍', sourceType: 'manual', seoScore: 88, geoScore: 91, status: 'published', createdAt: '2026-05-05' }
]);

const filteredArticles = computed(() => {
  return articles.value.filter((a) => {
    const matchSearch = !search.value || a.title.includes(search.value);
    const matchStatus = !statusFilter.value || a.status === statusFilter.value;
    const matchSource = !sourceFilter.value || a.sourceType === sourceFilter.value;
    return matchSearch && matchStatus && matchSource;
  });
});

const sourceLabel = (type) => {
  const map = { manual: '手动', ai_batch: 'AI批处理', template: '模板', optimized: '已优化' };
  return map[type] || type;
};

const scoreColor = (score) => {
  if (!score) return '#bbb';
  if (score >= 90) return '#67c23a';
  if (score >= 75) return '#1051c9';
  return '#f39c12';
};
</script>

<style scoped>
.mgmt-page { display: flex; flex-direction: column; gap: 20px; }
.mgmt-toolbar { display: flex; align-items: center; justify-content: space-between; }
.mgmt-toolbar-left { display: flex; align-items: center; gap: 12px; }
.mgmt-card { background: #fff; padding: 20px; border-radius: 16px; box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06); border: 1px solid rgba(16, 81, 201, 0.06); }
</style>
