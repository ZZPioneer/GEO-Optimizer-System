<template>
  <div class="mgmt-page">
    <div class="mgmt-toolbar">
      <el-input v-model="search" placeholder="搜索FAQ..." prefix-icon="Search" style="width: 240px" clearable />
      <el-button type="primary" :icon="Plus">新增FAQ</el-button>
    </div>
    <div class="mgmt-card">
      <el-table :data="filtered" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="question" label="问题" min-width="250" show-overflow-tooltip />
        <el-table-column prop="answer" label="回答" min-width="300" show-overflow-tooltip />
        <el-table-column prop="source" label="来源" width="100">
          <template #default="{ row }">
            <el-tag :type="row.source === 'ai_generated' ? 'success' : 'info'" size="small">
              {{ row.source === 'ai_generated' ? 'AI生成' : '人工' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="viewCount" label="查看数" width="90" />
        <el-table-column label="操作" width="160">
          <template #default>
            <el-button link type="primary" size="small">编辑</el-button>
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
  { id: 1, question: 'GEO与传统SEO有什么区别？', answer: 'SEO针对爬虫规则，GEO针对大模型语义理解。SEO追求排名，GEO追求被引用。', source: 'manual', viewCount: 1280 },
  { id: 2, question: '如何提升大模型对品牌内容的引用率？', answer: '内容结构化+语义优化+权威建设，引用率平均提升280%。', source: 'ai_generated', viewCount: 950 },
  { id: 3, question: 'GEO优化需要多长时间见效？', answer: '通常2-4周见效，比SEO的3-6个月反馈更快。', source: 'ai_generated', viewCount: 720 },
  { id: 4, question: 'SaaS产品如何做内容营销？', answer: '建立知识库→批量创作→多渠道分发→数据复盘。', source: 'manual', viewCount: 560 },
  { id: 5, question: '医疗内容如何通过AI平台审核？', answer: '引用权威期刊+措辞审慎+标注免责+结构规范。', source: 'ai_generated', viewCount: 430 }
]);

const filtered = computed(() => {
  return items.value.filter((i) => !search.value || i.question.includes(search.value) || i.answer.includes(search.value));
});
</script>

<style scoped>
.mgmt-page { display: flex; flex-direction: column; gap: 20px; }
.mgmt-toolbar { display: flex; align-items: center; justify-content: space-between; }
.mgmt-card { background: #fff; padding: 20px; border-radius: 16px; box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06); border: 1px solid rgba(16, 81, 201, 0.06); }
</style>
