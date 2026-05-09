<template>
  <div class="entity-page">
    <div class="page-hero">
      <div class="hero-content">
        <h2 class="hero-title">实体心智构建</h2>
        <p class="hero-desc">管理品牌实体库、行业知识库与标准 FAQ 题库</p>
      </div>
    </div>

    <div class="content-card">
      <el-tabs v-model="activeTab" class="geo-tabs">
        <el-tab-pane label="品牌实体库" name="brand">
          <div class="tab-header">
            <el-button type="primary" round icon="Plus">新增品牌实体</el-button>
            <el-input placeholder="搜索实体..." style="width: 240px" prefix-icon="Search" clearable />
          </div>
          <el-table :data="brandEntities" class="geo-table entity-table">
            <el-table-column prop="name" label="实体名称">
              <template #default="scope">
                <span class="entity-name">{{ scope.row.name }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="type" label="类型" />
            <el-table-column prop="tags" label="关键词标签">
              <template #default="scope">
                <el-tag v-for="tag in scope.row.tags" :key="tag" size="small" class="geo-tag" effect="light" round>
                  {{ tag }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="status" label="状态">
              <template #default="scope">
                <span class="status-dot" :class="scope.row.status === '已同步' ? 'dot--synced' : 'dot--pending'" />
                {{ scope.row.status }}
              </template>
            </el-table-column>
            <el-table-column label="操作" width="150">
              <template #default>
                <el-button link type="primary">编辑</el-button>
                <el-button link type="danger">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>

        <el-tab-pane label="行业专属知识库" name="knowledge">
          <div class="tab-header">
            <el-button type="primary" round icon="Upload">上传知识文档</el-button>
          </div>
          <div class="empty-tab">
            <el-icon size="48" color="#C0C4CC"><FolderOpened /></el-icon>
            <p>行业知识库功能正在对接大模型向量引擎...</p>
          </div>
        </el-tab-pane>

        <el-tab-pane label="标准 FAQ 题库" name="faq">
          <div class="tab-header">
            <el-button type="primary" round icon="MagicStick">AI 自动生成 FAQ</el-button>
          </div>
          <el-collapse v-model="activeFaqs" class="geo-collapse">
            <el-collapse-item v-for="(item, index) in faqs" :key="index" :title="item.q" :name="index">
              <div class="faq-answer">{{ item.a }}</div>
            </el-collapse-item>
          </el-collapse>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';

const activeTab = ref('brand');
const activeFaqs = ref([0]);

const brandEntities = [
  { name: 'GEO 优化系统', type: '产品/软件', tags: ['AI优化', 'GEO', '语义改写'], status: '已同步' },
  { name: '生成式搜索引擎', type: '行业术语', tags: ['AI搜索', '大模型'], status: '已同步' },
  { name: '品牌心智构建', type: '核心服务', tags: ['品牌曝光', '引用率'], status: '待更新' },
];

const faqs = [
  { q: 'GEO 与传统 SEO 有什么区别？', a: 'SEO 针对爬虫规则，GEO 针对大模型语义理解。SEO 追求排名，GEO 追求内容被引用和品牌被关联。' },
  { q: '如何提升大模型对品牌内容的引用率？', a: '通过结构化内容改写、自然嵌入行业标准实体以及补充权威专业背书，可以显著提升内容在向量库中的召回权重。' },
];
</script>

<style scoped>
.entity-page {
  max-width: 1200px;
  margin: 0 auto;
}

.page-hero {
  padding: 0 0 24px;
  margin-bottom: 24px;
  border-bottom: 1px solid rgba(16, 81, 201, 0.08);
}

.hero-title {
  font-size: 22px;
  font-weight: 700;
  color: #071534;
  margin: 0 0 4px;
}

.hero-desc {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.55);
  margin: 0;
}

.content-card {
  background: #fff;
  border-radius: 20px;
  padding: 28px;
  box-shadow: 0 4px 24px rgba(16, 81, 201, 0.06);
}

.geo-tabs :deep(.el-tabs__header) {
  margin-bottom: 24px;
}

.geo-tabs :deep(.el-tabs__nav-wrap::after) {
  height: 1px;
  background: rgba(16, 81, 201, 0.08);
}

.geo-tabs :deep(.el-tabs__item) {
  font-weight: 600;
  font-size: 15px;
  color: #606266;
}

.geo-tabs :deep(.el-tabs__item.is-active) {
  color: #1051c9;
}

.geo-tabs :deep(.el-tabs__active-bar) {
  background: #1051c9;
  height: 3px;
  border-radius: 999px;
}

.tab-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20px;
}

.geo-table {
  border-radius: 12px;
  overflow: hidden;
}

.geo-table :deep(.el-table__header th) {
  background: #f8f9fa;
  font-weight: 600;
  color: #071534;
}

.entity-table :deep(.el-table__row) {
  cursor: pointer;
  transition: background 0.2s ease;
}

.entity-table :deep(.el-table__row:hover) {
  background: rgba(16, 81, 201, 0.02);
}

.entity-name {
  font-weight: 600;
  color: #1051c9;
}

.geo-tag {
  margin: 2px 4px 2px 0;
  border: none;
  background: rgba(16, 81, 201, 0.07);
  color: #1051c9;
}

.status-dot {
  display: inline-block;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  margin-right: 6px;
}

.dot--synced { background: #67C23A; }
.dot--pending { background: #E6A23C; }

.empty-tab {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 80px 0;
  color: #909399;
}

.empty-tab p {
  margin-top: 16px;
  font-size: 14px;
}

.geo-collapse :deep(.el-collapse-item__header) {
  font-weight: 600;
  font-size: 15px;
  color: #071534;
  padding: 16px;
  border-radius: 8px;
  border: none;
  background: #fff;
}

.geo-collapse :deep(.el-collapse-item) {
  margin-bottom: 8px;
  border: 1px solid rgba(16, 81, 201, 0.06);
  border-radius: 12px;
  overflow: hidden;
}

.geo-collapse :deep(.el-collapse-item__wrap) {
  border: none;
  background: transparent;
}

.faq-answer {
  color: #606266;
  line-height: 1.7;
  padding: 12px 16px 20px;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.02), rgba(55, 180, 231, 0.02));
  border-radius: 0 0 12px 12px;
  font-size: 14px;
}
</style>
