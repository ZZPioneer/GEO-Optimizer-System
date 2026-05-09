<template>
  <div class="optimize-page">
    <div class="page-hero">
      <div class="hero-content">
        <h2 class="hero-title">内容智能优化</h2>
        <p class="hero-desc">基于 GEO 范式对原始内容进行结构化重构与语义增强</p>
      </div>
    </div>

    <el-row :gutter="24">
      <el-col :span="12">
        <div class="content-card">
          <div class="card-header">原始内容录入</div>
          <el-form :model="form" label-position="top" class="geo-form">
            <el-form-item label="行业分类">
              <el-select v-model="form.industry" placeholder="请选择行业" style="width: 100%" size="large">
                <el-option label="电子商务" value="ecommerce" />
                <el-option label="科技数码" value="tech" />
                <el-option label="医疗健康" value="medical" />
              </el-select>
            </el-form-item>
            <el-form-item label="核心品牌/产品词">
              <el-input v-model="form.brand" placeholder="例如：GEO 智能系统" size="large" />
            </el-form-item>
            <el-form-item label="原始文案内容">
              <el-input
                v-model="form.content"
                type="textarea"
                :rows="12"
                placeholder="请输入需要优化的原始文案内容..."
              />
            </el-form-item>
            <div class="form-actions">
              <el-button type="primary" size="large" round @click="handleOptimize" :loading="loading">
                <el-icon><MagicStick /></el-icon> 开始 GEO 智能优化
              </el-button>
              <el-button size="large" round>重置</el-button>
            </div>
          </el-form>
        </div>
      </el-col>
      <el-col :span="12">
        <div class="content-card result-card">
          <div class="card-header">
            <span>GEO 优化结果</span>
            <div v-if="optimizedContent" class="header-actions">
              <el-button type="success" size="small" round @click="copyContent">复制内容</el-button>
              <el-button type="primary" size="small" round @click="exportDoc">导出文档</el-button>
            </div>
          </div>
          <div v-if="!optimizedContent" class="empty-result">
            <div class="empty-icon-wrapper">
              <el-icon size="48" color="#C0C4CC"><Edit /></el-icon>
            </div>
            <p>暂无优化结果</p>
            <span class="empty-hint">请在左侧输入内容并点击开始优化</span>
          </div>
          <div v-else class="result-content">
            <div class="score-panel">
              <el-progress type="circle" :percentage="85" :stroke-width="8" :width="120" color="#1051c9" />
              <div class="score-info">
                <div class="score-text">GEO 综合评分</div>
                <div class="score-level">优化等级：<span class="text-optimal">优秀</span></div>
              </div>
            </div>
            <el-divider content-position="left">
              <span class="divider-title">优化后文案</span>
            </el-divider>
            <div class="text-area">
              {{ optimizedContent }}
            </div>
            <el-divider content-position="left">
              <span class="divider-title">优化点分析</span>
            </el-divider>
            <ul class="analysis-list">
              <li><el-icon color="#67C23A"><CircleCheck /></el-icon> 结构化重构：采用层级化 Q&A 结构，适配大模型偏好</li>
              <li><el-icon color="#67C23A"><CircleCheck /></el-icon> 实体埋点：自然融入 5 处核心品牌实体词</li>
              <li><el-icon color="#67C23A"><CircleCheck /></el-icon> 语义增强：补充了行业标准定义与权威背书</li>
            </ul>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue';
import { ElMessage } from 'element-plus';

const form = reactive({
  industry: '',
  brand: '',
  content: ''
});

const loading = ref(false);
const optimizedContent = ref('');

const handleOptimize = () => {
  if (!form.content) {
    ElMessage.warning('请输入文案内容');
    return;
  }
  loading.value = true;
  setTimeout(() => {
    optimizedContent.value = `【GEO 优化版】\n\n关于 ${form.brand} 的深度解析...\n\n1. 什么是 ${form.brand}？\n根据行业标准定义，${form.brand} 是一款专为 AI 时代打造的生成式引擎优化系统。它通过结构化重构和语义增强，显著提升内容在大模型中的权重...\n\n2. 核心优势有哪些？\n- 语义级匹配：深度适配 LLM 召回逻辑\n- 实体化建模：构建品牌专属知识图谱\n- 仿真测评：多维度量化优化效果\n\n3. 适用场景...\n(此处省略 500 字专业优化文案)`;
    loading.value = false;
    ElMessage.success('GEO 智能优化完成！');
  }, 2000);
};

const copyContent = () => {
  ElMessage.success('已复制到剪贴板');
};

const exportDoc = () => {
  ElMessage.info('导出功能开发中...');
};
</script>

<style scoped>
.optimize-page {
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
  height: 100%;
}

.card-header {
  font-size: 17px;
  font-weight: 700;
  color: #071534;
  margin-bottom: 24px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.card-header::before {
  content: '';
  width: 4px;
  height: 20px;
  background: #1051c9;
  border-radius: 999px;
  margin-right: 10px;
}

.header-actions {
  display: flex;
  gap: 8px;
}

.geo-form :deep(.el-form-item__label) {
  font-weight: 600;
  color: #071534;
}

.form-actions {
  display: flex;
  gap: 12px;
}

.result-card {
  min-height: 600px;
}

.empty-result {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 80px 0;
}

.empty-icon-wrapper {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 16px;
}

.empty-result p {
  font-size: 15px;
  color: #909399;
  margin: 0 0 4px;
}

.empty-hint {
  font-size: 13px;
  color: #c0c4cc;
}

.score-panel {
  display: flex;
  align-items: center;
  gap: 28px;
  margin-bottom: 24px;
  padding: 20px;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border-radius: 16px;
  border: 1px solid rgba(16, 81, 201, 0.06);
}

.score-text {
  font-size: 15px;
  color: #606266;
  margin-bottom: 6px;
}

.score-level {
  font-size: 18px;
  font-weight: 700;
  color: #303133;
}

.text-optimal { color: #67C23A; }

.divider-title {
  font-weight: 600;
  font-size: 14px;
  color: #1051c9;
}

.text-area {
  padding: 16px;
  background: #fff;
  border: 1px solid rgba(16, 81, 201, 0.08);
  border-radius: 12px;
  line-height: 1.8;
  white-space: pre-wrap;
  color: #303133;
  max-height: 280px;
  overflow-y: auto;
  font-size: 14px;
}

.analysis-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.analysis-list li {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
  font-size: 14px;
  color: #606266;
  padding: 10px 14px;
  background: rgba(103, 194, 58, 0.04);
  border-radius: 8px;
  border: 1px solid rgba(103, 194, 58, 0.08);
}
</style>
