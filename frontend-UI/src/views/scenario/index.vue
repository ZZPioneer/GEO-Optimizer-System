<template>
  <div class="scenario-page">
    <div class="page-hero">
      <div class="hero-content">
        <h2 class="hero-title">消费者场景意图分析</h2>
        <p class="hero-desc">基于企业资料自动生成高频场景问题，洞悉消费者搜索意图</p>
      </div>
    </div>

    <div class="content-card">
      <div class="input-section">
        <el-row :gutter="24">
          <el-col :span="16">
            <div class="input-label">公司资料 / 产品详细介绍</div>
            <el-input
              v-model="companyData"
              type="textarea"
              :rows="10"
              placeholder="在此输入公司的详细背景、产品功能、核心优势等资料，AI 将据此分析消费者的潜在疑问..."
              class="company-textarea"
            />
          </el-col>
          <el-col :span="8">
            <div class="input-label">上传相关附件 (PDF/Word/TXT)</div>
            <el-upload
              class="upload-area"
              drag
              action="#"
              :auto-upload="false"
              multiple
            >
              <el-icon class="upload-icon"><UploadFilled /></el-icon>
              <div class="upload-text">
                将文件拖到此处，或<span class="upload-link">点击上传</span>
              </div>
            </el-upload>
          </el-col>
        </el-row>

        <div class="action-bar">
          <el-button
            type="primary"
            size="large"
            round
            icon="ChatDotRound"
            :loading="loading"
            @click="askAI"
          >
            问 AI：生成 15 个消费者核心场景问题
          </el-button>
          <el-button size="large" round icon="Delete" @click="reset">清空资料</el-button>
        </div>
      </div>

      <div v-if="questions.length > 0 || loading" class="result-section">
        <el-divider>
          <div class="divider-content">
            <span class="divider-dot" />
            <el-icon color="#1051c9"><MagicStick /></el-icon>
            <span class="divider-label">AI 生成的核心场景问题</span>
          </div>
        </el-divider>

        <div v-if="!loading && questions.length > 0" class="batch-bar">
          <div class="batch-left">
            <el-checkbox
              v-model="isAllSelected"
              :indeterminate="isIndeterminate"
              @change="handleSelectAll"
            >
              全选
            </el-checkbox>
            <span class="selected-count">已选 {{ selectedCount }} 项</span>
            <el-button
              type="danger"
              plain
              size="small"
              round
              icon="Delete"
              :disabled="selectedCount === 0"
              @click="batchDelete"
            >
              一键删除
            </el-button>
          </div>
          <div class="batch-right">
            <el-button type="success" size="small" round icon="Plus" @click="openAddDialog">
              新增问题
            </el-button>
            <el-button
              type="warning"
              size="small"
              round
              icon="MagicStick"
              :disabled="selectedCount === 0"
              @click="goToContentFeed"
            >
              做内容 AI爱吃的'饲料'
            </el-button>
          </div>
        </div>

        <div v-if="loading" class="loading-grid">
          <el-row :gutter="20">
            <el-col :span="8" v-for="i in 6" :key="i">
              <div class="skeleton-card">
                <el-skeleton animated>
                  <template #template>
                    <el-skeleton-item variant="p" style="width: 100%; height: 80px" />
                  </template>
                </el-skeleton>
              </div>
            </el-col>
          </el-row>
        </div>

        <el-row :gutter="20" class="question-grid" v-else>
          <el-col :span="8" v-for="(q, index) in questions" :key="q.id">
            <div class="question-card" :class="{ 'is-checked': q.checked }" @click="q.checked = !q.checked">
              <div class="card-top">
                <el-checkbox v-model="q.checked" @change="handleSelectChange" @click.stop />
                <span class="q-number">Q{{ index + 1 }}</span>
              </div>
              <div class="q-text">{{ q.text }}</div>
              <div class="card-actions">
                <el-button link type="primary" size="small" icon="Edit" @click.stop="openEditDialog(q)">编辑</el-button>
                <el-button link type="danger" size="small" icon="Delete" @click.stop="deleteSingle(index)">删除</el-button>
                <el-button link type="primary" size="small" icon="Promotion">设为目标</el-button>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>

    <el-dialog
      v-model="dialogVisible"
      :title="dialogType === 'add' ? '新增场景问题' : '编辑场景问题'"
      width="500px"
    >
      <el-form :model="currentQuestion">
        <el-form-item label="问题内容">
          <el-input
            v-model="currentQuestion.text"
            type="textarea"
            :rows="4"
            placeholder="请输入消费者可能关心的场景问题..."
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false" round>取消</el-button>
        <el-button type="primary" @click="saveQuestion" round>确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';
import { useRouter } from 'vue-router';
import { useGeoStore } from '@/store/geo';
import { ElMessage, ElMessageBox } from 'element-plus';

const router = useRouter();
const geoStore = useGeoStore();

const companyData = ref('');
const loading = ref(false);
const questions = ref([]);

const goToContentFeed = () => {
  const selected = questions.value.filter(q => q.checked);
  if (selected.length === 0) {
    return ElMessage.warning('请先勾选问题');
  }
  geoStore.setCompanyData(companyData.value);
  geoStore.setSelectedQuestions(selected);
  router.push('/content-feed');
};

const dialogVisible = ref(false);
const dialogType = ref('add');
const currentQuestion = ref({ id: null, text: '', checked: false });

const isAllSelected = ref(false);
const isIndeterminate = ref(false);

const selectedCount = computed(() => questions.value.filter(q => q.checked).length);

const handleSelectChange = () => {
  const checkedCount = selectedCount.value;
  isAllSelected.value = checkedCount === questions.value.length;
  isIndeterminate.value = checkedCount > 0 && checkedCount < questions.value.length;
};

const handleSelectAll = (val) => {
  questions.value.forEach(q => q.checked = val);
  isIndeterminate.value = false;
};

const batchDelete = () => {
  ElMessageBox.confirm(
    `确定要删除选中的 ${selectedCount.value} 个问题吗？`,
    '提示',
    { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }
  ).then(() => {
    questions.value = questions.value.filter(q => !q.checked);
    handleSelectChange();
    ElMessage.success('删除成功');
  });
};

const deleteSingle = (index) => {
  questions.value.splice(index, 1);
  handleSelectChange();
  ElMessage.success('删除成功');
};

const openAddDialog = () => {
  dialogType.value = 'add';
  currentQuestion.value = { id: Date.now(), text: '', checked: false };
  dialogVisible.value = true;
};

const openEditDialog = (q) => {
  dialogType.value = 'edit';
  currentQuestion.value = { ...q };
  dialogVisible.value = true;
};

const saveQuestion = () => {
  if (!currentQuestion.value.text) {
    return ElMessage.warning('请输入问题内容');
  }
  if (dialogType.value === 'add') {
    questions.value.push({ ...currentQuestion.value });
    ElMessage.success('新增成功');
  } else {
    const index = questions.value.findIndex(q => q.id === currentQuestion.value.id);
    if (index > -1) {
      questions.value[index].text = currentQuestion.value.text;
      ElMessage.success('修改成功');
    }
  }
  dialogVisible.value = false;
  handleSelectChange();
};

const askAI = () => {
  if (!companyData.value && questions.value.length === 0) {
    ElMessage.warning('请先输入公司资料或上传相关文件');
    return;
  }
  loading.value = true;
  questions.value = [];
  setTimeout(() => {
    const rawQuestions = [
      "这款产品真的能显著提升我公司在大模型中的搜索权重吗？",
      "作为中小型企业，GEO 系统的投入产出比（ROI）如何计算？",
      "除了改写文案，你们系统如何保证内容不被大模型判定为 AI 生成的低质内容？",
      "如果我的行业非常冷门，你们的系统还能准确提取实体词吗？",
      "相比于传统的 SEO 外包服务，GEO 系统的核心技术壁垒在哪里？",
      "GEO 优化后的内容可以直接发布在哪些主流社交媒体平台？",
      "系统是否支持对竞品内容的 GEO 表现进行分析和对标？",
      "对于已经存在的旧文案，批量优化功能是否会破坏原有的语义结构？",
      "大模型算法更新非常快，你们的优化逻辑如何保证实时同步？",
      "作为非技术人员，我操作这个系统的学习成本有多高？",
      "系统生成的 FAQ 真的能被通义千问或文心一言等大模型直接引用吗？",
      "GEO 优化对提升网站权重和传统搜索引擎排名是否有副作用？",
      "你们如何保障我们公司上传的核心机密资料不被泄露给第三方大模型？",
      "如果我想做海外市场，系统是否支持多语言（如英语）的 GEO 优化？",
      "购买系统后，是否有专业的 GEO 策略师指导我们进行内容布局？"
    ];
    questions.value = rawQuestions.map((text, index) => ({
      id: index + 1,
      text,
      checked: false
    }));
    loading.value = false;
    isAllSelected.value = false;
    isIndeterminate.value = false;
    ElMessage.success('AI 已成功分析并生成 15 个场景问题');
  }, 2500);
};

const reset = () => {
  companyData.value = '';
  questions.value = [];
  isAllSelected.value = false;
  isIndeterminate.value = false;
};
</script>

<style scoped>
.scenario-page {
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

.input-section {
  margin-bottom: 32px;
}

.input-label {
  font-size: 14px;
  font-weight: 600;
  color: #071534;
  margin-bottom: 10px;
}

.company-textarea :deep(.el-textarea__inner) {
  border-radius: 12px;
  font-size: 14px;
  line-height: 1.7;
}

.upload-area {
  width: 100%;
}

.upload-area :deep(.el-upload-dragger) {
  border-radius: 12px;
  border: 2px dashed rgba(16, 81, 201, 0.15);
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.01), rgba(55, 180, 231, 0.01));
}

.upload-area :deep(.el-upload-dragger:hover) {
  border-color: #1051c9;
}

.upload-icon {
  font-size: 36px;
  color: #1051c9;
  margin-bottom: 8px;
}

.upload-text {
  font-size: 14px;
  color: #606266;
}

.upload-link {
  color: #1051c9;
  font-weight: 600;
}

.action-bar {
  margin-top: 24px;
  display: flex;
  justify-content: center;
  gap: 16px;
}

.result-section {
  margin-top: 36px;
  animation: fadeIn 0.4s ease;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(12px); }
  to { opacity: 1; transform: translateY(0); }
}

.divider-content {
  display: flex;
  align-items: center;
  gap: 8px;
}

.divider-dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #1051c9;
}

.divider-label {
  font-weight: 700;
  color: #1051c9;
  font-size: 15px;
}

.batch-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding: 12px 18px;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border-radius: 12px;
  border: 1px solid rgba(16, 81, 201, 0.06);
}

.batch-left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.selected-count {
  font-size: 13px;
  color: #909399;
}

.question-grid {
  margin-top: 10px;
}

.question-card {
  background: #fff;
  border-radius: 16px;
  padding: 20px;
  margin-bottom: 20px;
  border: 1px solid rgba(16, 81, 201, 0.08);
  border-left: 4px solid #1051c9;
  transition: all 0.3s ease;
  cursor: pointer;
  height: 180px;
  display: flex;
  flex-direction: column;
  box-shadow: 0 2px 8px rgba(16, 81, 201, 0.03);
}

.question-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(16, 81, 201, 0.08);
  border-color: rgba(16, 81, 201, 0.2);
}

.question-card.is-checked {
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border-color: #1051c9;
  box-shadow: 0 4px 16px rgba(16, 81, 201, 0.08);
}

.card-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
}

.q-number {
  font-size: 18px;
  font-weight: 800;
  color: rgba(16, 81, 201, 0.15);
}

.q-text {
  font-size: 14px;
  line-height: 1.65;
  color: #303133;
  flex: 1;
  overflow: hidden;
  display: -webkit-box;
  -webkit-line-clamp: 4;
  -webkit-box-orient: vertical;
}

.card-actions {
  margin-top: auto;
  padding-top: 10px;
  border-top: 1px solid rgba(16, 81, 201, 0.06);
  display: flex;
  justify-content: flex-end;
  gap: 4px;
}

.skeleton-card {
  padding: 16px;
  background: #fff;
  border-radius: 16px;
  border: 1px solid rgba(16, 81, 201, 0.06);
  margin-bottom: 20px;
}

.loading-grid {
  padding: 20px 0;
}
</style>
