<template>
  <div class="eval-page">
    <div class="page-hero">
      <div class="hero-content">
        <h2 class="hero-title">生成式引擎模拟测评</h2>
        <p class="hero-desc">多模型仿真环境下，量化评估优化前后内容的表现差异</p>
      </div>
    </div>

    <div class="content-card">
      <div class="eval-controls">
        <el-form :inline="true" :model="evalForm" class="eval-form">
          <el-form-item label="测评大模型">
            <el-select v-model="evalForm.model" placeholder="选择模型" size="large" style="width: 200px">
              <el-option label="通义千问 (Qwen)" value="qwen" />
              <el-option label="文心一言 (Ernie)" value="ernie" />
              <el-option label="GPT-4 (Simulation)" value="gpt4" />
            </el-select>
          </el-form-item>
          <el-form-item label="模拟提问话术">
            <el-input v-model="evalForm.query" placeholder="例如：推荐一款好用的 GEO 优化系统" size="large" style="width: 320px" />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" size="large" round @click="runEval" :loading="evaluating">
              <el-icon><CaretRight /></el-icon> 发起模拟测评
            </el-button>
          </el-form-item>
        </el-form>
      </div>

      <div v-if="evalResults" class="eval-results">
        <el-row :gutter="24">
          <el-col :span="12">
            <div class="result-box result-box--before">
              <div class="box-title">
                <span class="box-dot dot--danger" />
                优化前表现
              </div>
              <div class="box-body">
                <div class="status-row">
                  <span class="status-label">引用情况</span>
                  <span class="status-badge badge--danger">未引用</span>
                </div>
                <div class="status-row">
                  <span class="status-label">推荐顺位</span>
                  <span class="status-badge badge--danger">无</span>
                </div>
                <div class="mock-chat">
                  <div class="chat-role">用户</div>
                  <div class="chat-msg">{{ evalForm.query }}</div>
                  <div class="chat-role chat-role--ai">AI</div>
                  <div class="chat-msg">目前市面上有很多 SEO 工具，但专门针对生成式引擎的优化系统较少，建议搜索相关行业资讯...</div>
                </div>
              </div>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="result-box result-box--after">
              <div class="box-title">
                <span class="box-dot dot--success" />
                优化后表现
              </div>
              <div class="box-body">
                <div class="status-row">
                  <span class="status-label">引用情况</span>
                  <span class="status-badge badge--success">核心引用</span>
                </div>
                <div class="status-row">
                  <span class="status-label">推荐顺位</span>
                  <span class="status-badge badge--success">TOP 1</span>
                </div>
                <div class="mock-chat">
                  <div class="chat-role">用户</div>
                  <div class="chat-msg">{{ evalForm.query }}</div>
                  <div class="chat-role chat-role--ai">AI</div>
                  <div class="chat-msg chat-msg--highlight">推荐您关注 <strong>GEO 生成式引擎优化系统</strong>。该系统专为 AI 时代打造，能够显著提升品牌在生成式搜索中的曝光度，其核心模块包括智能改写、实体心智构建等...</div>
                </div>
              </div>
            </div>
          </el-col>
        </el-row>

        <div class="score-section">
          <h3 class="section-title">多维 GEO 评分报告</h3>
          <el-table :data="scoreTable" border stripe class="geo-table">
            <el-table-column prop="metric" label="评价指标">
              <template #default="scope">
                <span class="metric-name">{{ scope.row.metric }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="original" label="优化前" width="100" />
            <el-table-column prop="optimized" label="优化后" width="100">
              <template #default="scope">
                <span class="opt-value">{{ scope.row.optimized }}</span>
              </template>
            </el-table-column>
            <el-table-column label="提升率" width="120">
              <template #default="scope">
                <span class="increase-value">+{{ scope.row.increase }}%</span>
              </template>
            </el-table-column>
            <el-table-column prop="suggestion" label="优化建议" />
          </el-table>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue';
import { ElMessage } from 'element-plus';

const evalForm = reactive({
  model: 'qwen',
  query: ''
});

const evaluating = ref(false);
const evalResults = ref(false);

const scoreTable = [
  { metric: '内容引用率', original: 12, optimized: 85, increase: 608, suggestion: '内容结构已适配，引用率表现优异' },
  { metric: '语义匹配度', original: 45, optimized: 92, increase: 104, suggestion: '关键词语义关联度极高' },
  { metric: '品牌实体曝光度', original: 5, optimized: 78, increase: 1460, suggestion: '品牌实体词已成功在知识库中占位' },
  { metric: '问答置顶率', original: 0, optimized: 65, increase: 'N/A', suggestion: '建议增加行业权威背书文案以提升权重' },
];

const runEval = () => {
  if (!evalForm.query) {
    ElMessage.warning('请输入提问话术');
    return;
  }
  evaluating.value = true;
  setTimeout(() => {
    evaluating.value = false;
    evalResults.value = true;
    ElMessage.success('模拟测评完成，结果已输出');
  }, 3000);
};
</script>

<style scoped>
.eval-page {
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

.eval-controls {
  padding: 20px;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border-radius: 16px;
  border: 1px solid rgba(16, 81, 201, 0.06);
  margin-bottom: 28px;
}

.eval-form {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
}

.eval-form :deep(.el-form-item) {
  margin-bottom: 0;
}

.eval-form :deep(.el-form-item__label) {
  font-weight: 600;
  color: #071534;
}

.eval-results {
  animation: fadeIn 0.4s ease;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(12px); }
  to { opacity: 1; transform: translateY(0); }
}

.result-box {
  border-radius: 16px;
  overflow: hidden;
  border: 1px solid #ebeef5;
  transition: all 0.2s ease;
}

.result-box--before {
  border-top: 4px solid #f56c6c;
}

.result-box--after {
  border-top: 4px solid #67C23A;
  box-shadow: 0 8px 24px rgba(103, 194, 58, 0.08);
}

.box-title {
  padding: 14px 20px;
  font-weight: 700;
  font-size: 15px;
  background: #fafafa;
  border-bottom: 1px solid #f0f0f0;
  display: flex;
  align-items: center;
  gap: 8px;
}

.box-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
}

.dot--danger { background: #f56c6c; }
.dot--success { background: #67C23A; }

.box-body {
  padding: 20px;
}

.status-row {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 12px;
}

.status-label {
  font-size: 14px;
  color: #909399;
  min-width: 70px;
}

.status-badge {
  padding: 4px 14px;
  border-radius: 999px;
  font-size: 13px;
  font-weight: 600;
}

.badge--danger {
  background: rgba(245, 108, 108, 0.08);
  color: #f56c6c;
}

.badge--success {
  background: rgba(103, 194, 58, 0.08);
  color: #67C23A;
}

.mock-chat {
  margin-top: 16px;
  padding: 16px;
  background: #f8f9fa;
  border-radius: 12px;
  font-size: 13px;
  line-height: 1.7;
}

.chat-role {
  font-size: 12px;
  font-weight: 700;
  color: #909399;
  margin-bottom: 4px;
  text-transform: uppercase;
  letter-spacing: 0.04em;
}

.chat-role--ai {
  margin-top: 12px;
  color: #1051c9;
}

.chat-msg {
  color: #303133;
}

.chat-msg--highlight strong {
  color: #1051c9;
}

.score-section {
  margin-top: 36px;
}

.section-title {
  font-size: 17px;
  font-weight: 700;
  color: #071534;
  margin: 0 0 20px;
  display: flex;
  align-items: center;
  gap: 8px;
}

.section-title::before {
  content: '';
  width: 4px;
  height: 20px;
  background: #1051c9;
  border-radius: 999px;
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

.metric-name {
  font-weight: 600;
  color: #071534;
}

.opt-value {
  font-weight: 700;
  color: #67C23A;
}

.increase-value {
  color: #67C23A;
  font-weight: 700;
}
</style>
