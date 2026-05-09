<template>
  <div class="content-page">
    <div class="page-hero">
      <el-page-header @back="goBack" class="page-header">
        <template #content>
          <span class="hero-title">AI 内容'饲料'生成与优化</span>
        </template>
      </el-page-header>
      <p class="hero-desc">基于场景问题智能生成结构化文章，并通过 EEA-P 原则持续优化</p>
    </div>

    <el-row :gutter="24" class="main-content">
      <el-col :span="6">
        <div class="content-card sidebar-card">
          <div class="card-heading">源数据概览</div>
          <div class="source-item">
            <div class="item-label">选中的场景问题 ({{ geoStore.selectedQuestions.length }})</div>
            <ul class="question-list-mini">
              <li v-for="(q, idx) in geoStore.selectedQuestions" :key="idx">
                {{ q.text }}
              </li>
            </ul>
          </div>
          <el-divider />
          <div class="source-item">
            <div class="item-label">公司资料长度</div>
            <div class="item-value">{{ geoStore.companyData.length }} 字符</div>
          </div>
          <div class="action-buttons">
            <el-button type="primary" round class="w-full" size="large" :loading="generating" @click="generateInitialContent">
              <el-icon><MagicStick /></el-icon> 生成初始'饲料'文章
            </el-button>
          </div>
        </div>
      </el-col>

      <el-col :span="18">
        <div class="batch-actions-bar" v-if="articles.length > 0">
          <div class="batch-left">
            <el-checkbox
              v-model="isAllSelected"
              :indeterminate="isIndeterminate"
              @change="handleSelectAll"
            >
              全选文章
            </el-checkbox>
            <el-button type="danger" plain size="small" round icon="Delete" :disabled="!hasSelected" @click="batchDelete">
              批量删除
            </el-button>
            <el-button type="success" size="small" round icon="MagicStick" :disabled="!hasSelected" @click="batchOptimize">
              批量再投喂
            </el-button>
            <el-button type="warning" size="small" round icon="Connection" :disabled="selectedCount < 2" @click="batchMerge">
              合并优化
            </el-button>
            <el-button type="danger" size="small" round icon="VideoCamera" :disabled="!hasSelected" @click="generateVideoScript">
              生成视频脚本
            </el-button>
            <el-button type="info" size="small" round icon="FolderAdd" :disabled="!hasSelected" @click="addToCanteenLibrary">
              添加至食堂
            </el-button>
          </div>
          <div class="batch-right">
            <el-input v-model="searchQuery" placeholder="搜索文章标题或内容..." prefix-icon="Search" style="width: 250px" clearable size="small" />
          </div>
        </div>

        <div v-if="generating" class="loading-box">
          <el-skeleton :rows="10" animated />
          <p class="loading-text">AI 正在撰写深度干货文章...</p>
        </div>

        <div v-else-if="filteredArticles.length === 0" class="empty-box">
          <div class="empty-content">
            <div class="empty-icon-wrap">
              <el-icon size="48" color="#C0C4CC"><Document /></el-icon>
            </div>
            <p>{{ articles.length === 0 ? "点击左侧按钮，让 AI 为您生产'AI爱吃的饲料'内容" : '未找到匹配的文章' }}</p>
          </div>
        </div>

        <div v-else class="article-grid">
          <div
            v-for="(article, index) in filteredArticles"
            :key="article.id"
            class="article-card"
            :class="{ 'is-selected': article.checked }"
          >
            <div class="article-top">
              <div class="article-meta">
                <el-checkbox v-model="article.checked" @change="handleSelectChange" />
                <span class="article-title">{{ article.title }}</span>
              </div>
              <div class="article-status">
                <el-tag size="small" :type="article.optimized ? 'success' : 'info'" effect="light" round>
                  {{ article.optimized ? 'EEA-P 已优化' : '初始版' }}
                </el-tag>
                <el-button link type="primary" size="small" icon="Edit" @click="editArticle(article)">编辑</el-button>
                <el-button link type="danger" size="small" icon="Delete" @click="deleteArticle(index)">删除</el-button>
              </div>
            </div>

            <div class="article-body">
              <div class="content-text">{{ article.content }}</div>
            </div>

            <div class="article-footer">
              <el-button type="success" plain size="small" round icon="Bowl" @click="reFeed(article)">
                再投喂 (EEA-P原则优化)
              </el-button>
              <el-button type="primary" plain size="small" round icon="CopyDocument" @click="copyContent(article.content)">
                复制全文
              </el-button>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-dialog v-model="editVisible" title="编辑文章内容" width="800px">
      <el-form :model="currentEdit">
        <el-form-item label="标题">
          <el-input v-model="currentEdit.title" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="currentEdit.content" type="textarea" :rows="15" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editVisible = false" round>取消</el-button>
        <el-button type="primary" @click="saveEdit" round>保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useGeoStore } from '@/store/geo';
import { ElMessage, ElMessageBox } from 'element-plus';

const router = useRouter();
const geoStore = useGeoStore();

const generating = ref(false);
const articles = ref([]);
const searchQuery = ref('');
const editVisible = ref(false);
const currentEdit = ref({ id: null, title: '', content: '' });

const filteredArticles = computed(() => {
  if (!searchQuery.value) return articles.value;
  const query = searchQuery.value.toLowerCase();
  return articles.value.filter(a =>
    a.title.toLowerCase().includes(query) ||
    a.content.toLowerCase().includes(query)
  );
});

const isAllSelected = ref(false);
const isIndeterminate = ref(false);
const hasSelected = computed(() => articles.value.some(a => a.checked));
const selectedCount = computed(() => articles.value.filter(a => a.checked).length);

const handleSelectChange = () => {
  const checkedCount = articles.value.filter(a => a.checked).length;
  isAllSelected.value = checkedCount === articles.value.length;
  isIndeterminate.value = checkedCount > 0 && checkedCount < articles.value.length;
};

const handleSelectAll = (val) => {
  articles.value.forEach(a => a.checked = val);
  isIndeterminate.value = false;
};

const goBack = () => router.push('/scenario');

const generateInitialContent = () => {
  if (geoStore.selectedQuestions.length === 0) {
    return ElMessage.warning('没有选中的场景问题，请先返回勾选');
  }
  generating.value = true;
  setTimeout(() => {
    const newArticle = {
      id: Date.now(),
      title: `针对 ${geoStore.selectedQuestions.length} 个核心场景的深度解析稿`,
      content: `【真实体验】\n在服务某头部电商客户期间，我们通过 GEO 系统将其内容召回率从 15% 提升至 82%。客户反馈："以前大模型完全搜不到我们，现在基本是置顶推荐。"\n\n【专业参数】\n- 语义匹配精度：> 0.95 (基于向量余弦相似度)\n- 响应时延：平均 < 200ms\n- 核心术语库：涵盖 50+ 细分行业，支持 10万+ 实体埋点\n\n【资质/权威背书】\n荣获 2024 AI 技术创新奖，通过 ISO27001 信息安全认证，拥有 12 项生成式搜索优化专利。\n\n【可信数据】\n根据 500+ 企业样本测试，优化后大模型直接引用率平均提升 3.5 倍。用户满意度评分高达 4.8/5.0。\n\n【避免夸大】\nGEO 并非万能药，它需要基于真实的公司资料进行深度建模，优化效果受行业竞争度和原始素材质量影响。`,
      checked: false,
      optimized: false
    };
    articles.value.unshift(newArticle);
    generating.value = false;
    ElMessage.success('AI 初始文章生成成功');
  }, 3000);
};

const reFeed = (article) => {
  ElMessage.info('正在发送指令：帮我用 EEA-P 原则优化这篇文章...');
  generating.value = true;
  setTimeout(() => {
    article.content = `【EEA-P 优化版】\n\n${article.content}\n\n[EEA-P 增强补充]\n- Experience: 增加了更多一线实施细节。\n- Expertise: 强化了底层向量召回逻辑的技术描述。\n- Authoritativeness: 补充了行业标准对标数据。\n- Proof: 引用了可公开查证的第三方测评周报。`;
    article.optimized = true;
    generating.value = false;
    ElMessage.success('EEA-P 原则优化完成');
  }, 2000);
};

const batchOptimize = () => {
  const selected = articles.value.filter(a => a.checked);
  ElMessage.info(`正在批量优化 ${selected.length} 篇文章...`);
  selected.forEach(a => reFeed(a));
};

const batchMerge = () => {
  const selected = articles.value.filter(a => a.checked);
  if (selected.length < 2) return;
  ElMessageBox.confirm(
    `确定要将选中的 ${selected.length} 篇文章合并为一篇深度精选文章吗？`,
    '合并优化确认',
    { confirmButtonText: '开始合并', cancelButtonText: '取消', type: 'info' }
  ).then(() => {
    generating.value = true;
    setTimeout(() => {
      const mergedContent = selected.map(a => a.content).join('\n\n--- 章节分割 ---\n\n');
      const newArticle = {
        id: Date.now(),
        title: `【合并精选】由 ${selected.length} 篇内容重组而成的全能百科`,
        content: `【全能精选版】\n本文融合了多个场景的深度解析，旨在提供一站式的解决方案。\n\n${mergedContent}\n\n[合并优化点]\n- 逻辑重组：消除了多篇文章间的重复表述。\n- 结构增强：构建了更宏大的知识图谱体系。\n- 深度对标：统一了所有专业参数的计量标准。`,
        checked: false,
        optimized: true
      };
      articles.value.unshift(newArticle);
      generating.value = false;
      ElMessage.success('多篇文章已成功合并并完成二次优化');
    }, 3000);
  });
};

const generateVideoScript = () => {
  const selected = articles.value.filter(a => a.checked);
  if (selected.length === 0) return ElMessage.warning('请先勾选需要转化的文章');
  geoStore.setSelectedArticles(selected);
  router.push('/video-script');
};

const addToCanteenLibrary = () => {
  const selected = articles.value.filter(a => a.checked);
  if (selected.length === 0) return ElMessage.warning('请先勾选需要添加的文章');
  geoStore.addToCanteen(selected);
  ElMessage.success(`成功添加 ${selected.length} 篇文章到食堂素材库`);
};

const deleteArticle = (index) => {
  articles.value.splice(index, 1);
  handleSelectChange();
};

const batchDelete = () => {
  ElMessageBox.confirm('确定删除选中的文章吗？', '警告', { type: 'warning' }).then(() => {
    articles.value = articles.value.filter(a => !a.checked);
    handleSelectChange();
    ElMessage.success('批量删除成功');
  });
};

const editArticle = (article) => {
  currentEdit.value = { ...article };
  editVisible.value = true;
};

const saveEdit = () => {
  const index = articles.value.findIndex(a => a.id === currentEdit.value.id);
  if (index > -1) {
    articles.value[index].title = currentEdit.value.title;
    articles.value[index].content = currentEdit.value.content;
    editVisible.value = false;
    ElMessage.success('保存成功');
  }
};

const copyContent = (text) => {
  navigator.clipboard.writeText(text);
  ElMessage.success('已复制到剪贴板');
};

onMounted(() => {
  if (geoStore.selectedQuestions.length === 0) {
    ElMessage.warning('未检测到选中的问题，请先在场景分析页勾选');
  }
});
</script>

<style scoped>
.content-page {
  max-width: 1400px;
  margin: 0 auto;
}

.page-hero {
  padding: 0 0 20px;
  margin-bottom: 24px;
  border-bottom: 1px solid rgba(16, 81, 201, 0.08);
}

.page-header :deep(.el-page-header__content) {
  font-size: 22px;
  font-weight: 700;
  color: #071534;
}

.hero-desc {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.55);
  margin: 4px 0 0;
}

.main-content {
  margin-top: 4px;
}

.content-card {
  background: #fff;
  border-radius: 20px;
  padding: 24px;
  box-shadow: 0 4px 24px rgba(16, 81, 201, 0.06);
}

.card-heading {
  font-size: 16px;
  font-weight: 700;
  color: #071534;
  margin-bottom: 20px;
  display: flex;
  align-items: center;
}

.card-heading::before {
  content: '';
  width: 4px;
  height: 18px;
  background: #1051c9;
  border-radius: 999px;
  margin-right: 10px;
}

.source-item {
  margin-bottom: 16px;
}

.item-label {
  font-size: 13px;
  color: #909399;
  margin-bottom: 8px;
  font-weight: 500;
}

.item-value {
  font-size: 20px;
  font-weight: 700;
  color: #1051c9;
}

.question-list-mini {
  padding-left: 18px;
  font-size: 13px;
  color: #606266;
  max-height: 200px;
  overflow-y: auto;
  margin: 0;
}

.question-list-mini li {
  margin-bottom: 6px;
  line-height: 1.5;
}

.w-full {
  width: 100%;
}

.action-buttons {
  margin-top: 8px;
}

.batch-actions-bar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border: 1px solid rgba(16, 81, 201, 0.06);
  padding: 12px 18px;
  border-radius: 12px;
  margin-bottom: 20px;
}

.batch-left {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.loading-box {
  padding: 40px;
  background: #fff;
  border-radius: 16px;
  text-align: center;
}

.loading-text {
  margin-top: 20px;
  color: #1051c9;
  font-weight: 600;
  font-size: 15px;
}

.empty-box {
  padding: 80px 0;
}

.empty-content {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.empty-icon-wrap {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 16px;
}

.empty-content p {
  color: #909399;
  font-size: 15px;
}

.article-card {
  background: #fff;
  border-radius: 16px;
  padding: 20px;
  margin-bottom: 20px;
  border: 1px solid rgba(16, 81, 201, 0.06);
  border-left: 5px solid #e6e8eb;
  transition: all 0.3s ease;
  box-shadow: 0 2px 8px rgba(16, 81, 201, 0.03);
}

.article-card:hover {
  box-shadow: 0 8px 24px rgba(16, 81, 201, 0.06);
}

.article-card.is-selected {
  border-left-color: #1051c9;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.02), rgba(55, 180, 231, 0.02));
  box-shadow: 0 4px 16px rgba(16, 81, 201, 0.06);
}

.article-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 16px;
}

.article-meta {
  display: flex;
  align-items: center;
  gap: 12px;
}

.article-title {
  font-weight: 700;
  font-size: 15px;
  color: #071534;
}

.article-status {
  display: flex;
  align-items: center;
  gap: 8px;
}

.article-body {
  padding: 0;
}

.content-text {
  white-space: pre-wrap;
  line-height: 1.8;
  color: #303133;
  font-size: 14px;
}

.article-footer {
  margin-top: 18px;
  padding-top: 16px;
  border-top: 1px solid rgba(16, 81, 201, 0.06);
  display: flex;
  gap: 10px;
}
</style>
