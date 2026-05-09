<template>
  <div class="canteen-page">
    <div class="page-hero">
      <el-page-header @back="goBack" class="page-header">
        <template #content>
          <span class="hero-title">AI 觅食的'食堂' (平台发布入口)</span>
        </template>
        <template #extra>
          <el-button v-if="viewMode === 'split'" size="small" round @click="viewMode = 'grid'" icon="Grid">切换网格视图</el-button>
        </template>
      </el-page-header>
      <p class="hero-desc">将 GEO 优化后的内容发布到高权重平台，让大模型快速收录</p>
    </div>

    <div v-if="viewMode === 'grid'" class="canteen-container">
      <div class="canteen-intro">
        <el-alert
          title="为什么叫'食堂'？"
          type="success"
          description="大模型就像食草动物，这些高权重平台就是它的'草场'和'食堂'。将 GEO 优化后的内容发布到这里，能以最快速度被大模型'吃掉'（收录与引用）。"
          :closable="false"
        />
      </div>

      <div class="platform-grid">
        <el-row :gutter="20">
          <el-col :span="6" v-for="p in platforms" :key="p.name">
            <div class="platform-card" @click="selectPlatform(p)">
              <div class="platform-icon" :style="{ background: p.color }">
                <el-icon v-if="p.icon"><component :is="p.icon" /></el-icon>
                <span v-else class="platform-initial">{{ p.name[0] }}</span>
              </div>
              <div class="platform-info">
                <div class="platform-name">{{ p.name }}</div>
                <div class="platform-desc">{{ p.desc }}</div>
              </div>
              <div class="platform-action">
                <span class="action-link">前往发布 <el-icon><Right /></el-icon></span>
              </div>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>

    <div v-else class="split-view-container">
      <el-container class="split-layout">
        <el-aside width="350px" class="split-aside">
          <el-tabs v-model="asideTab" class="aside-tabs" stretch>
            <el-tab-pane label="发布平台" name="platforms">
              <el-menu
                :default-active="activePlatform?.name"
                class="platform-menu"
                @select="handleMenuSelect"
              >
                <el-menu-item v-for="p in platforms" :key="p.name" :index="p.name" class="platform-menu-item">
                  <div class="menu-item-content">
                    <div class="menu-icon" :style="{ background: p.color }">
                      <el-icon><component :is="p.icon || 'Platform'" /></el-icon>
                    </div>
                    <span>{{ p.name }}</span>
                  </div>
                </el-menu-item>
              </el-menu>
            </el-tab-pane>
            <el-tab-pane label="我的 GEO 素材库" name="content">
              <div class="content-sidebar">
                <div v-if="geoStore.canteenLibrary.length === 0" class="empty-mini">
                  <el-empty :image-size="60" description="素材库为空，请先在内容生成页添加" />
                </div>
                <div v-else>
                  <div class="library-ops">
                    <el-checkbox
                      v-model="isAllLibSelected"
                      :indeterminate="isLibIndeterminate"
                      @change="handleSelectAllLib"
                    >全选</el-checkbox>
                    <el-button
                      type="danger"
                      link
                      icon="Delete"
                      :disabled="!hasLibSelected"
                      @click="batchDeleteLib"
                    >批量删除</el-button>
                  </div>
                  <div class="library-list">
                    <div
                      v-for="(art, idx) in geoStore.canteenLibrary"
                      :key="art.id"
                      class="library-item"
                      :class="{ 'is-active': activeContentIdx === idx }"
                    >
                      <div class="item-main">
                        <el-checkbox v-model="art.checked" @change="handleLibSelectChange" />
                        <span class="item-title" @click="activeContentIdx = idx">{{ art.title }}</span>
                      </div>
                      <div class="item-actions">
                        <el-button link type="primary" size="small" @click="viewFullText(art)">阅读全文 & 编辑</el-button>
                        <el-button link type="primary" size="small" icon="CopyDocument" @click="copyText(art.content)">复制</el-button>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </el-tab-pane>
          </el-tabs>
        </el-aside>

        <el-main class="split-main">
          <div class="iframe-header">
            <div class="platform-status">
              <el-tag :color="activePlatform?.color" effect="dark" class="status-tag" round>
                {{ activePlatform?.name }}
              </el-tag>
              <span class="url-text">{{ activePlatform?.link }}</span>
            </div>
            <div class="iframe-ops">
              <el-button type="primary" size="small" round icon="TopRight" @click="openExternal">立即前往外部发布</el-button>
              <el-button size="small" round icon="Refresh" @click="refreshIframe">刷新</el-button>
            </div>
          </div>

          <div class="iframe-wrapper">
            <div v-if="!activePlatform?.embeddable" class="iframe-fallback">
              <div class="fallback-content">
                <div class="fallback-icon">
                  <el-icon size="64" color="#C0C4CC"><Monitor /></el-icon>
                </div>
                <h3>{{ activePlatform?.name }} 安全策略限制</h3>
                <p>由于该平台设置了 X-Frame-Options 安全协议，无法在内嵌窗口中完成登录和发布。</p>
                <div class="fallback-steps">
                  <div class="step-item">
                    <span class="step-num">1</span>
                    <span>点击下方按钮在独立窗口打开发布页</span>
                  </div>
                  <div class="step-item">
                    <span class="step-num">2</span>
                    <span>从左侧"我的 GEO 素材"中复制优化好的内容</span>
                  </div>
                  <div class="step-item">
                    <span class="step-num">3</span>
                    <span>粘贴并完成发布</span>
                  </div>
                </div>
                <el-button type="primary" size="large" round @click="openExternal">
                  在独立窗口中打开 {{ activePlatform?.name }}
                </el-button>
              </div>
            </div>
            <iframe
              v-else
              :key="iframeKey"
              :src="activePlatform?.link"
              class="platform-iframe"
              frameborder="0"
            ></iframe>
          </div>
        </el-main>
      </el-container>
    </div>

    <el-dialog
      v-model="editorVisible"
      title="素材深度编辑 (EEA-P 增强)"
      width="900px"
      top="5vh"
      destroy-on-close
    >
      <div class="editor-container">
        <div class="editor-toolbar">
          <el-button-group>
            <el-button size="small" round icon="Bold" title="加粗" />
            <el-button size="small" round icon="List" title="列表" />
            <el-button size="small" round icon="Link" title="链接" />
          </el-button-group>
          <el-divider direction="vertical" />
          <el-tag size="small" type="success" effect="plain" round>AI 优化建议：增加更多名词和数据</el-tag>
        </div>
        <el-input
          v-model="editingContent.content"
          type="textarea"
          :rows="20"
          placeholder="在此编辑您的 GEO 素材..."
          class="rich-textarea"
        />
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="editorVisible = false" round>取消</el-button>
          <el-button type="success" icon="Check" round @click="saveLibEdit">保存修改</el-button>
        </div>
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

const viewMode = ref('grid');
const activePlatform = ref(null);
const iframeKey = ref(0);
const asideTab = ref('platforms');
const activeContentIdx = ref(0);

const isAllLibSelected = ref(false);
const isLibIndeterminate = ref(false);
const hasLibSelected = computed(() => geoStore.canteenLibrary.some(a => a.checked));

const handleLibSelectChange = () => {
  const checkedCount = geoStore.canteenLibrary.filter(a => a.checked).length;
  isAllLibSelected.value = checkedCount === geoStore.canteenLibrary.length && checkedCount > 0;
  isLibIndeterminate.value = checkedCount > 0 && checkedCount < geoStore.canteenLibrary.length;
};

const handleSelectAllLib = (val) => {
  geoStore.canteenLibrary.forEach(a => a.checked = val);
  isLibIndeterminate.value = false;
};

const batchDeleteLib = () => {
  const selectedIds = geoStore.canteenLibrary.filter(a => a.checked).map(a => a.id);
  ElMessageBox.confirm(`确定从素材库中删除选中的 ${selectedIds.length} 个素材吗？`, '警告', { type: 'warning' }).then(() => {
    geoStore.removeFromCanteen(selectedIds);
    handleLibSelectChange();
    ElMessage.success('批量删除成功');
  });
};

const editorVisible = ref(false);
const editingContent = ref({ id: null, content: '' });

const viewFullText = (art) => {
  editingContent.value = { id: art.id, content: art.content };
  editorVisible.value = true;
};

const saveLibEdit = () => {
  geoStore.updateCanteenArticle(editingContent.value.id, { content: editingContent.value.content });
  editorVisible.value = false;
  ElMessage.success('素材修改成功');
};

const platforms = [
  { name: '知乎', desc: '高权重知识问答社区，大模型极易引用', link: 'https://www.zhihu.com/write', color: '#0084FF', icon: 'ChatLineSquare', embeddable: true },
  { name: '抖音', desc: '短视频流量阵地，适合发布视频脚本', link: 'https://creator.douyin.com/', color: '#FE2C55', icon: 'VideoCamera', embeddable: true },
  { name: '今日头条', desc: '全行业内容分发，大模型新闻源', link: 'https://mp.toutiao.com/', color: '#ED4040', icon: 'News', embeddable: false },
  { name: '百度', desc: '搜索流量源头，AI 搜索核心召回', link: 'https://ziyuan.baidu.com/', color: '#2932E1', icon: 'Search', embeddable: true },
  { name: '百家号', desc: '百度搜索加权平台，AI 时代必发', link: 'https://baijiahao.baidu.com/', color: '#2932E1', icon: 'Reading', embeddable: true },
  { name: '微信公众号', desc: '私域流量核心，大模型长文本素材', link: 'https://mp.weixin.qq.com/', color: '#07C160', icon: 'ChatDotRound', embeddable: true },
  { name: '小红书', desc: '种草内容圣地，适合产品真实体验', link: 'https://creator.xiaohongshu.com/', color: '#FF2442', icon: 'Promotion', embeddable: true },
  { name: '微博', desc: '实时热点中心，大模型感知社会动态', link: 'https://weibo.com/', color: '#E6162D', icon: 'Share', embeddable: false }
];

const goBack = () => router.push('/content-feed');

const selectPlatform = (platform) => {
  activePlatform.value = platform;
  viewMode.value = 'split';
  iframeKey.value++;
};

const handleMenuSelect = (name) => {
  const platform = platforms.find(p => p.name === name);
  if (platform) {
    activePlatform.value = platform;
    iframeKey.value++;
  }
};

const openExternal = () => {
  if (activePlatform.value) {
    window.open(activePlatform.value.link, '_blank');
  }
};

const refreshIframe = () => {
  iframeKey.value++;
};

const copyText = (text) => {
  navigator.clipboard.writeText(text);
  ElMessage.success('素材已复制到剪贴板');
};
</script>

<style scoped>
.canteen-page {
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  flex-direction: column;
  height: calc(100vh - 140px);
}

.page-hero {
  padding: 0 0 20px;
  margin-bottom: 24px;
  border-bottom: 1px solid rgba(16, 81, 201, 0.08);
  flex-shrink: 0;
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

.canteen-container {
  flex: 1;
  overflow-y: auto;
}

.canteen-intro {
  margin-bottom: 24px;
}

.canteen-intro :deep(.el-alert) {
  border-radius: 12px;
  border: none;
  background: linear-gradient(135deg, rgba(103, 194, 58, 0.06), rgba(55, 180, 231, 0.06));
}

.platform-grid {
  margin-top: 4px;
}

.platform-card {
  background: #fff;
  border-radius: 16px;
  padding: 28px 20px;
  margin-bottom: 20px;
  border: 1px solid rgba(16, 81, 201, 0.06);
  box-shadow: 0 4px 16px rgba(16, 81, 201, 0.04);
  transition: all 0.3s ease;
  cursor: pointer;
  text-align: center;
}

.platform-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 12px 32px rgba(16, 81, 201, 0.12);
}

.platform-icon {
  width: 56px;
  height: 56px;
  border-radius: 16px;
  margin: 0 auto 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 24px;
}

.platform-initial {
  font-size: 26px;
  font-weight: 800;
}

.platform-name {
  font-size: 16px;
  font-weight: 700;
  margin-bottom: 6px;
  color: #071534;
}

.platform-desc {
  font-size: 12px;
  color: #909399;
  line-height: 1.5;
  margin-bottom: 16px;
  padding: 0 4px;
}

.action-link {
  font-size: 13px;
  font-weight: 600;
  color: #1051c9;
  display: inline-flex;
  align-items: center;
  gap: 4px;
  transition: gap 0.2s ease;
}

.platform-card:hover .action-link {
  gap: 8px;
}

.split-view-container {
  flex: 1;
  overflow: hidden;
  background: #fff;
  border-radius: 20px;
  box-shadow: 0 4px 24px rgba(16, 81, 201, 0.06);
}

.split-layout {
  height: 100%;
}

.split-aside {
  background: #fafbfc;
  border-right: 1px solid rgba(16, 81, 201, 0.06);
  display: flex;
  flex-direction: column;
}

.aside-tabs :deep(.el-tabs__header) {
  margin: 0;
  background: #fff;
}

.aside-tabs :deep(.el-tabs__item) {
  font-weight: 600;
  color: #606266;
}

.aside-tabs :deep(.el-tabs__item.is-active) {
  color: #1051c9;
}

.aside-tabs :deep(.el-tabs__active-bar) {
  background: #1051c9;
}

.platform-menu {
  border-right: none;
  background: transparent;
}

.platform-menu :deep(.el-menu-item) {
  height: 48px;
  line-height: 48px;
  margin: 2px 8px;
  border-radius: 10px;
  transition: all 0.2s ease;
}

.platform-menu :deep(.el-menu-item:hover) {
  background: rgba(16, 81, 201, 0.04);
}

.platform-menu :deep(.el-menu-item.is-active) {
  background: rgba(16, 81, 201, 0.06);
  color: #1051c9;
  font-weight: 600;
}

.menu-item-content {
  display: flex;
  align-items: center;
  gap: 12px;
}

.menu-icon {
  width: 28px;
  height: 28px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 14px;
}

.library-ops {
  padding: 12px 16px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid rgba(16, 81, 201, 0.06);
  background: #fff;
}

.library-list {
  padding: 12px;
}

.library-item {
  padding: 12px;
  border-radius: 10px;
  margin-bottom: 8px;
  background: #fff;
  border: 1px solid rgba(16, 81, 201, 0.06);
  transition: all 0.2s ease;
}

.library-item:hover {
  border-color: #1051c9;
  box-shadow: 0 2px 8px rgba(16, 81, 201, 0.04);
}

.library-item.is-active {
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border-color: #1051c9;
}

.item-main {
  display: flex;
  align-items: flex-start;
  gap: 10px;
  margin-bottom: 8px;
}

.item-title {
  font-size: 13px;
  font-weight: 500;
  color: #303133;
  cursor: pointer;
  line-height: 1.5;
  flex: 1;
}

.item-actions {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  padding-left: 24px;
}

.content-sidebar {
  height: calc(100vh - 300px);
  overflow-y: auto;
}

.split-main {
  padding: 0;
  display: flex;
  flex-direction: column;
  height: 100%;
}

.iframe-header {
  height: 52px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  border-bottom: 1px solid rgba(16, 81, 201, 0.06);
  flex-shrink: 0;
}

.platform-status {
  display: flex;
  align-items: center;
  gap: 12px;
}

.status-tag {
  border: none;
  font-weight: 600;
}

.url-text {
  font-size: 12px;
  color: #909399;
}

.iframe-wrapper {
  flex: 1;
  position: relative;
  display: flex;
  flex-direction: column;
}

.platform-iframe {
  width: 100%;
  flex: 1;
  background: #fff;
}

.iframe-fallback {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fafbfc;
  padding: 40px;
}

.fallback-content {
  text-align: center;
  max-width: 500px;
}

.fallback-icon {
  margin-bottom: 16px;
}

.fallback-content h3 {
  margin: 16px 0 8px;
  color: #071534;
  font-size: 18px;
}

.fallback-content p {
  color: #909399;
  font-size: 14px;
  line-height: 1.6;
  margin-bottom: 28px;
}

.fallback-steps {
  text-align: left;
  background: #fff;
  padding: 20px 24px;
  border-radius: 12px;
  margin-bottom: 28px;
  border: 1px solid rgba(16, 81, 201, 0.06);
}

.step-item {
  display: flex;
  align-items: center;
  gap: 14px;
  margin-bottom: 14px;
  font-size: 14px;
  color: #606266;
}

.step-item:last-child {
  margin-bottom: 0;
}

.step-num {
  width: 24px;
  height: 24px;
  background: linear-gradient(135deg, #37b4e7, #5c3ce4);
  color: #fff;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 700;
  font-size: 12px;
  flex-shrink: 0;
}

.editor-container {
  border: 1px solid rgba(16, 81, 201, 0.1);
  border-radius: 8px;
  overflow: hidden;
}

.editor-toolbar {
  padding: 10px 16px;
  background: #f8f9fa;
  border-bottom: 1px solid #e4e7ed;
  display: flex;
  align-items: center;
  gap: 8px;
}

.rich-textarea :deep(.el-textarea__inner) {
  border: none;
  border-radius: 0;
  padding: 20px;
  font-family: inherit;
  line-height: 1.8;
  font-size: 14px;
  color: #303133;
}
</style>
