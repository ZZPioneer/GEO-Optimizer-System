<template>
  <div class="workflow-page">
    <div class="page-hero">
      <div class="hero-content">
        <h2 class="hero-title">GEO 优化全链路工作流</h2>
        <p class="hero-desc">一站式完成从信息录入到结果交付的 AI 优化流程</p>
      </div>
      <el-button class="hero-reset-btn" plain icon="Refresh" @click="resetWorkflow">重置流程</el-button>
    </div>

    <div class="workflow-card">
      <el-steps :active="activeStep" finish-status="success" align-center class="steps-box">
        <el-step title="信息录入" icon="Edit" />
        <el-step title="智能解析" icon="Search" />
        <el-step title="AI 重构" icon="MagicStick" />
        <el-step title="仿真测评" icon="Checked" />
        <el-step title="结果交付" icon="Box" />
      </el-steps>

      <div class="step-content">
        <!-- Step 1 -->
        <div v-if="activeStep === 0" class="step-pane">
          <el-form :model="formData" label-position="top" class="geo-form">
            <el-row :gutter="40">
              <el-col :span="12">
                <el-form-item label="行业选择">
                  <el-select v-model="formData.industry" placeholder="请选择行业" style="width: 100%" size="large">
                    <el-option label="电子商务" value="ecommerce" />
                    <el-option label="科技数码" value="tech" />
                    <el-option label="医疗健康" value="medical" />
                  </el-select>
                </el-form-item>
                <el-form-item label="品牌名称">
                  <el-input v-model="formData.brand" placeholder="请输入品牌或产品名称" size="large" />
                </el-form-item>
                <el-form-item label="核心卖点 (用逗号隔开)">
                  <el-input v-model="formData.usp" placeholder="例如：高效, 安全, 性价比高" size="large" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="原始文案/知识素材">
                  <el-input
                    v-model="formData.content"
                    type="textarea"
                    :rows="10"
                    placeholder="请输入需要优化的原始内容..."
                  />
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </div>

        <!-- Step 2 -->
        <div v-if="activeStep === 1" class="step-pane">
          <div v-if="analyzing" class="loading-state">
            <div class="loading-spinner">
              <el-icon class="is-loading" size="48"><Loading /></el-icon>
            </div>
            <h3>正在抽取实体与关键词...</h3>
            <el-skeleton :rows="5" animated class="analysis-skeleton" />
          </div>
          <div v-else class="analysis-results">
            <h3 class="section-title">
              <el-icon color="#1051c9"><Search /></el-icon>
              解析结果报告
            </h3>
            <el-descriptions :column="2" border class="geo-descriptions">
              <el-descriptions-item label="识别实体" label-class-name="desc-label">
                <el-tag v-for="e in analysisData.entities" :key="e" class="geo-tag">{{ e }}</el-tag>
              </el-descriptions-item>
              <el-descriptions-item label="业务标签" label-class-name="desc-label">
                <el-tag v-for="t in analysisData.tags" :key="t" class="geo-tag geo-tag--success">{{ t }}</el-tag>
              </el-descriptions-item>
              <el-descriptions-item label="用户意图" label-class-name="desc-label">
                <span class="desc-value">{{ analysisData.intent }}</span>
              </el-descriptions-item>
              <el-descriptions-item label="大模型关联强度" label-class-name="desc-label">
                <el-rate v-model="analysisData.strength" disabled show-score />
              </el-descriptions-item>
            </el-descriptions>
          </div>
        </div>

        <!-- Step 3 -->
        <div v-if="activeStep === 2" class="step-pane">
          <div v-if="optimizing" class="loading-state">
            <el-progress type="circle" :percentage="optimizeProgress" :stroke-width="8" :width="120" color="#1051c9" />
            <h3>正在按照 GEO 范式重构文案...</h3>
          </div>
          <div v-else class="optimize-preview">
            <h3 class="section-title">
              <el-icon color="#1051c9"><MagicStick /></el-icon>
              内容对比
            </h3>
            <el-row :gutter="24">
              <el-col :span="12">
                <div class="diff-box">
                  <div class="diff-header">原文</div>
                  <div class="diff-body">{{ formData.content }}</div>
                </div>
              </el-col>
              <el-col :span="12">
                <div class="diff-box diff-box--optimized">
                  <div class="diff-header">
                    <el-icon color="#67C23A"><CircleCheck /></el-icon>
                    GEO 优化版
                  </div>
                  <div class="diff-body">{{ optimizedContent }}</div>
                </div>
              </el-col>
            </el-row>
          </div>
        </div>

        <!-- Step 4 -->
        <div v-if="activeStep === 3" class="step-pane">
          <div v-if="evaluating" class="loading-state">
            <div class="loading-spinner">
              <el-icon class="is-loading" size="48"><Loading /></el-icon>
            </div>
            <h3>正在多模型仿真问答检测中...</h3>
          </div>
          <div v-else class="eval-report">
            <h3 class="section-title">
              <el-icon color="#1051c9"><Checked /></el-icon>
              多维测评报告
            </h3>
            <el-row :gutter="24">
              <el-col :span="8" v-for="m in evalMetrics" :key="m.name">
                <div class="metric-card">
                  <el-progress type="dashboard" :percentage="m.score" :color="m.color" :stroke-width="10" :width="160">
                    <template #default="{ percentage }">
                      <div class="percentage-value">{{ percentage }}%</div>
                      <div class="percentage-label">{{ m.name }}</div>
                    </template>
                  </el-progress>
                </div>
              </el-col>
            </el-row>
            <el-alert
              title="测评总结"
              description="该内容在 Qwen-72B 和 GPT-4 仿真环境中引用率提升显著，建议在权威性表述上进一步增强。"
              type="success"
              :closable="false"
              show-icon
              class="eval-alert"
            />
          </div>
        </div>

        <!-- Step 5 -->
        <div v-if="activeStep === 4" class="step-pane result-delivery">
          <div class="result-success">
            <div class="success-icon">
              <el-icon size="64"><CircleCheckFilled /></el-icon>
            </div>
            <h2>GEO 优化任务已完成</h2>
            <p>内容已适配主流大模型知识库召回逻辑</p>
            <div class="success-actions">
              <el-button type="primary" size="large" round @click="downloadResult">下载完整报告</el-button>
              <el-button size="large" round @click="copyText">一键复制文案</el-button>
            </div>
          </div>
          <div class="final-preview">
            <h4>成品展示</h4>
            <div class="preview-card">
              {{ optimizedContent }}
            </div>
          </div>
        </div>
      </div>

      <div class="workflow-footer">
        <el-button v-if="activeStep > 0 && activeStep < 4" @click="prevStep" round>上一步</el-button>
        <el-button v-if="activeStep < 4" type="primary" size="large" round @click="nextStep" :loading="stepLoading">
          {{ nextBtnText }}
        </el-button>
        <el-button v-if="activeStep === 4" type="success" size="large" round @click="resetWorkflow">
          <el-icon><Refresh /></el-icon> 开启新任务
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed } from 'vue';
import { ElMessage } from 'element-plus';

const activeStep = ref(0);
const stepLoading = ref(false);

const formData = reactive({
  industry: 'ecommerce',
  brand: '',
  usp: '',
  content: ''
});

const analyzing = ref(false);
const analysisData = reactive({
  entities: ['GEO系统', 'AI优化', 'FastAPI'],
  tags: ['B2B', '内容营销', '技术干货'],
  intent: '寻找高效的AI内容优化方案',
  strength: 4.5
});

const optimizing = ref(false);
const optimizeProgress = ref(0);
const optimizedContent = ref('');

const evaluating = ref(false);
const evalMetrics = [
  { name: '大模型引用率', score: 92, color: '#67C23A' },
  { name: '语义匹配度', score: 88, color: '#1051c9' },
  { name: '实体曝光度', score: 75, color: '#E6A23C' }
];

const nextBtnText = computed(() => {
  const texts = ['开始智能解析', '开始 AI 重构', '进入仿真测评', '查看最终结果', '完成'];
  return texts[activeStep.value];
});

const nextStep = async () => {
  if (activeStep.value === 0) {
    if (!formData.content) return ElMessage.warning('请先输入原始内容');
    activeStep.value++;
    runAnalysis();
  } else if (activeStep.value === 1) {
    activeStep.value++;
    runOptimization();
  } else if (activeStep.value === 2) {
    activeStep.value++;
    runEvaluation();
  } else if (activeStep.value === 3) {
    activeStep.value++;
  }
};

const prevStep = () => {
  activeStep.value--;
};

const runAnalysis = () => {
  analyzing.value = true;
  setTimeout(() => {
    analyzing.value = false;
  }, 1500);
};

const runOptimization = () => {
  optimizing.value = true;
  optimizeProgress.value = 0;
  const timer = setInterval(() => {
    optimizeProgress.value += 10;
    if (optimizeProgress.value >= 100) {
      clearInterval(timer);
      optimizedContent.value = `【GEO 优化方案：${formData.brand}】\n\n核心摘要：基于 AI 语义理解深度重构...\n\n1. 行业定位：${formData.industry === 'ecommerce' ? '电商领军品牌' : '行业专业方案'}\n2. 核心卖点：${formData.usp}\n3. 专业解析：${formData.content.substring(0, 100)}... (此处已按照大模型偏好范式进行权威化重组，嵌入了 ${analysisData.entities.join('、')} 等实体词)`;
      optimizing.value = false;
    }
  }, 200);
};

const runEvaluation = () => {
  evaluating.value = true;
  setTimeout(() => {
    evaluating.value = false;
  }, 2000);
};

const resetWorkflow = () => {
  activeStep.value = 0;
  formData.brand = '';
  formData.usp = '';
  formData.content = '';
  optimizedContent.value = '';
};

const downloadResult = () => ElMessage.success('报告下载中...');
const copyText = () => ElMessage.success('文案已复制');
</script>

<style scoped>
.workflow-page {
  max-width: 1100px;
  margin: 0 auto;
}

.page-hero {
  display: flex;
  justify-content: space-between;
  align-items: center;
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

.hero-reset-btn {
  border-color: rgba(16, 81, 201, 0.2);
  color: #1051c9;
  border-radius: 999px;
}

.hero-reset-btn:hover {
  border-color: #1051c9;
  background: rgba(16, 81, 201, 0.05);
}

.workflow-card {
  background: #fff;
  border-radius: 20px;
  padding: 32px;
  box-shadow: 0 4px 24px rgba(16, 81, 201, 0.06);
}

.steps-box {
  padding: 40px 20px;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border-radius: 16px;
  margin-bottom: 36px;
}

.steps-box :deep(.el-step__title) {
  font-weight: 600;
  font-size: 14px;
}

.steps-box :deep(.el-step__head.is-finish) {
  color: #1051c9;
  border-color: #1051c9;
}

.steps-box :deep(.el-step__head.is-process) {
  color: #37b4e7;
  border-color: #37b4e7;
}

.step-content {
  min-height: 420px;
}

.step-pane {
  animation: fadeIn 0.3s ease;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(8px); }
  to { opacity: 1; transform: translateY(0); }
}

.geo-form :deep(.el-form-item__label) {
  font-weight: 600;
  color: #071534;
}

.loading-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 0;
  gap: 16px;
}

.loading-state h3 {
  font-size: 16px;
  color: #1051c9;
  font-weight: 600;
  margin: 0;
}

.loading-spinner {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.08), rgba(55, 180, 231, 0.08));
  display: flex;
  align-items: center;
  justify-content: center;
}

.loading-spinner .el-icon {
  color: #1051c9;
}

.analysis-skeleton {
  width: 100%;
  max-width: 600px;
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

.geo-descriptions :deep(.desc-label .el-descriptions__label) {
  font-weight: 600;
  color: #071534;
}

.geo-tag {
  margin: 2px 4px 2px 0;
  border-radius: 999px;
  border: none;
  background: rgba(16, 81, 201, 0.08);
  color: #1051c9;
  font-weight: 500;
}

.geo-tag--success {
  background: rgba(103, 194, 58, 0.08);
  color: #67C23A;
}

.desc-value {
  font-weight: 500;
  color: #303133;
}

.diff-box {
  border: 1px solid #ebeef5;
  border-radius: 12px;
  overflow: hidden;
  transition: all 0.2s ease;
}

.diff-header {
  padding: 12px 16px;
  background: #f5f7fa;
  border-bottom: 1px solid #ebeef5;
  font-weight: 700;
  font-size: 14px;
  color: #909399;
  display: flex;
  align-items: center;
  gap: 6px;
}

.diff-body {
  padding: 16px;
  white-space: pre-wrap;
  font-size: 13px;
  line-height: 1.7;
  color: #303133;
  max-height: 400px;
  overflow-y: auto;
}

.diff-box--optimized {
  border-color: rgba(103, 194, 58, 0.3);
  box-shadow: 0 4px 12px rgba(103, 194, 58, 0.08);
}

.diff-box--optimized .diff-header {
  background: #f0f9eb;
  color: #67C23A;
}

.eval-report {
  text-align: center;
}

.eval-report .section-title {
  justify-content: center;
  margin-bottom: 32px;
}

.metric-card {
  padding: 20px;
  background: #fff;
  border-radius: 16px;
  border: 1px solid rgba(16, 81, 201, 0.06);
  box-shadow: 0 4px 16px rgba(16, 81, 201, 0.04);
  transition: transform 0.2s ease;
}

.metric-card:hover {
  transform: translateY(-4px);
}

.percentage-value {
  font-size: 28px;
  font-weight: 800;
  color: #071534;
}

.percentage-label {
  font-size: 12px;
  color: #909399;
  margin-top: 2px;
}

.eval-alert {
  margin-top: 32px;
  border-radius: 12px;
  border: none;
  background: linear-gradient(135deg, rgba(103, 194, 58, 0.06), rgba(55, 180, 231, 0.06));
}

.result-delivery {
  text-align: center;
}

.result-success {
  padding: 40px 0;
}

.success-icon {
  width: 100px;
  height: 100px;
  border-radius: 50%;
  background: linear-gradient(135deg, rgba(103, 194, 58, 0.1), rgba(55, 180, 231, 0.1));
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 20px;
  color: #67C23A;
}

.result-success h2 {
  font-size: 24px;
  font-weight: 700;
  color: #071534;
  margin: 0 0 8px;
}

.result-success p {
  color: rgba(7, 21, 52, 0.55);
  margin: 0 0 24px;
}

.success-actions {
  display: flex;
  justify-content: center;
  gap: 12px;
}

.final-preview {
  margin-top: 36px;
  text-align: left;
}

.final-preview h4 {
  font-size: 16px;
  font-weight: 700;
  color: #071534;
  margin: 0 0 12px;
  padding-left: 4px;
}

.preview-card {
  padding: 20px;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border-radius: 12px;
  white-space: pre-wrap;
  line-height: 1.8;
  color: #303133;
  font-size: 14px;
  border: 1px solid rgba(16, 81, 201, 0.06);
}

.workflow-footer {
  margin-top: 40px;
  padding-top: 24px;
  border-top: 1px solid rgba(16, 81, 201, 0.08);
  display: flex;
  justify-content: center;
  gap: 16px;
}
</style>
