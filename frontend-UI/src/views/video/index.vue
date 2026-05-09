<template>
  <div class="video-page">
    <div class="page-hero">
      <el-page-header @back="goBack" class="page-header">
        <template #content>
          <span class="hero-title">AI 爆火视频脚本生成</span>
        </template>
      </el-page-header>
      <p class="hero-desc">将深度图文智能转化为主流的短视频分镜头脚本</p>
    </div>

    <el-row :gutter="24" class="main-content">
      <el-col :span="6">
        <div class="content-card">
          <div class="card-heading">引用内容素材</div>
          <div class="source-item">
            <div class="item-label">选中的文章 ({{ geoStore.selectedArticles.length }})</div>
            <ul class="article-list-mini">
              <li v-for="(a, idx) in geoStore.selectedArticles" :key="idx">
                {{ a.title }}
              </li>
            </ul>
          </div>
          <div class="action-buttons">
            <el-button type="danger" round class="w-full" size="large" :loading="generating" icon="VideoCamera" @click="generateVideoScript">
              一键生成视频脚本
            </el-button>
          </div>
        </div>
      </el-col>

      <el-col :span="18">
        <div v-if="generating" class="loading-box">
          <el-skeleton :rows="10" animated />
          <p class="loading-text">AI 正在将图文内容转化为分镜头脚本...</p>
        </div>

        <div v-else-if="scripts.length === 0" class="empty-box">
          <div class="empty-content">
            <div class="empty-icon-wrap">
              <el-icon size="48" color="#C0C4CC"><VideoCamera /></el-icon>
            </div>
            <p>点击左侧按钮，将深度图文转化为爆火短视频脚本</p>
          </div>
        </div>

        <div v-else class="script-list">
          <div v-for="(script, index) in scripts" :key="script.id" class="script-card">
            <div class="script-top">
              <span class="script-title">{{ script.title }}</span>
              <div class="script-ops">
                <el-button link type="primary" size="small" icon="Edit" @click="editScript(script)">编辑</el-button>
                <el-button link type="danger" size="small" icon="Delete" @click="deleteScript(index)">删除</el-button>
              </div>
            </div>

            <div class="script-body">
              <div class="content-text">{{ script.content }}</div>
            </div>

            <div class="script-footer">
              <el-button type="info" plain size="small" round icon="FolderAdd" @click="addToCanteen(script)">
                添加到食堂素材库
              </el-button>
              <el-button type="primary" plain size="small" round icon="CopyDocument" @click="copyContent(script.content)">
                复制脚本全文
              </el-button>
              <el-button type="success" plain size="small" round icon="Download">
                导出提词器格式
              </el-button>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-dialog v-model="editVisible" title="编辑视频脚本" width="800px">
      <el-form :model="currentEdit">
        <el-form-item label="脚本名称">
          <el-input v-model="currentEdit.title" />
        </el-form-item>
        <el-form-item label="脚本内容">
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
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useGeoStore } from '@/store/geo';
import { ElMessage } from 'element-plus';

const router = useRouter();
const geoStore = useGeoStore();

const generating = ref(false);
const scripts = ref([]);
const editVisible = ref(false);
const currentEdit = ref({ id: null, title: '', content: '' });

const goBack = () => router.push('/content-feed');

const generateVideoScript = () => {
  if (geoStore.selectedArticles.length === 0) {
    return ElMessage.warning('没有选中的文章素材');
  }
  generating.value = true;
  setTimeout(() => {
    const newScript = {
      id: Date.now(),
      title: `【爆火脚本】针对"${geoStore.selectedArticles[0].title}"的短视频方案`,
      content: `【短视频脚本方案】\n\n[00:00-00:05] 黄金开场\n画面：特写镜头，屏幕上出现"SEO已死，GEO上位"大字。\n话术："如果你还在纠结百度排名，那你就输在起跑线上了！AI时代，我们要抢的是大模型的嘴！"\n\n[00:05-00:30] 痛点共鸣\n画面：切换到消费者搜索不到品牌的焦虑画面。\n话术："为什么你的产品明明很好，但在ChatGPT、通义千问里却查无此人？因为你没喂对'饲料'！"\n\n[00:30-01:15] 核心干货 (基于素材重组)\n画面：快速滚动展示文章中的专业参数和数据表格。\n话术："看这里，我们通过EEA-P原则重构了内容。不堆砌关键词，而是用专业参数和权威背书直接命中AI的召回逻辑。这就是让大模型爱上你的秘密！"\n\n[01:15-01:30] 结尾转化\n画面：演示GEO系统一键生成脚本的流畅操作。\n话术："想让你的品牌在AI搜索里霸屏吗？关注我，带你玩转GEO生成式引擎优化！"`,
    };
    scripts.value.unshift(newScript);
    generating.value = false;
    ElMessage.success('视频脚本生成成功');
  }, 2500);
};

const deleteScript = (index) => {
  scripts.value.splice(index, 1);
};

const editScript = (script) => {
  currentEdit.value = { ...script };
  editVisible.value = true;
};

const saveEdit = () => {
  const index = scripts.value.findIndex(s => s.id === currentEdit.value.id);
  if (index > -1) {
    scripts.value[index].title = currentEdit.value.title;
    scripts.value[index].content = currentEdit.value.content;
    editVisible.value = false;
    ElMessage.success('脚本保存成功');
  }
};

const copyContent = (text) => {
  navigator.clipboard.writeText(text);
  ElMessage.success('已复制到剪贴板');
};

const addToCanteen = (script) => {
  geoStore.addToCanteen([script]);
  ElMessage.success('脚本已成功添加到食堂素材库');
};

onMounted(() => {
  if (geoStore.selectedArticles.length === 0) {
    ElMessage.warning('请先在内容生成页勾选需要转化的文章');
  }
});
</script>

<style scoped>
.video-page {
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
  background: #f56c6c;
  border-radius: 999px;
  margin-right: 10px;
}

.source-item {
  margin-bottom: 20px;
}

.item-label {
  font-size: 13px;
  color: #909399;
  margin-bottom: 8px;
  font-weight: 500;
}

.article-list-mini {
  padding-left: 18px;
  font-size: 13px;
  color: #606266;
  max-height: 300px;
  overflow-y: auto;
  margin: 0;
}

.article-list-mini li {
  margin-bottom: 8px;
  line-height: 1.5;
}

.w-full {
  width: 100%;
}

.loading-box {
  padding: 40px;
  background: #fff;
  border-radius: 16px;
  text-align: center;
}

.loading-text {
  margin-top: 20px;
  color: #f56c6c;
  font-weight: 600;
  font-size: 15px;
}

.empty-box {
  padding: 80px 0;
  background: #fff;
  border-radius: 20px;
  box-shadow: 0 4px 24px rgba(16, 81, 201, 0.06);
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

.script-card {
  background: #fff;
  border-radius: 16px;
  padding: 20px;
  margin-bottom: 20px;
  border: 1px solid rgba(16, 81, 201, 0.06);
  border-top: 4px solid #f56c6c;
  transition: all 0.3s ease;
  box-shadow: 0 2px 8px rgba(16, 81, 201, 0.03);
}

.script-card:hover {
  box-shadow: 0 8px 24px rgba(16, 81, 201, 0.06);
}

.script-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.script-title {
  font-weight: 700;
  font-size: 15px;
  color: #071534;
}

.script-ops {
  display: flex;
  gap: 8px;
}

.script-body {
  padding: 0;
}

.content-text {
  white-space: pre-wrap;
  line-height: 1.8;
  color: #303133;
  font-size: 14px;
}

.script-footer {
  margin-top: 18px;
  padding-top: 16px;
  border-top: 1px solid rgba(16, 81, 201, 0.06);
  display: flex;
  gap: 10px;
}
</style>
