<template>
  <div class="mgmt-page">
    <div class="mgmt-toolbar">
      <div class="mgmt-toolbar-left">
        <el-input v-model="search" placeholder="搜索平台..." prefix-icon="Search" style="width: 240px" clearable />
        <el-select v-model="categoryFilter" placeholder="分类筛选" style="width: 140px" clearable>
          <el-option v-for="cat in categories" :key="cat" :label="cat" :value="cat" />
        </el-select>
      </div>
      <el-button type="primary" :icon="Plus">新增平台</el-button>
    </div>

    <div class="mgmt-row">
      <div v-for="platform in filteredPlatforms" :key="platform.id" class="mgmt-platform-card">
        <div class="mgmt-platform-color" :style="{ background: platform.color || '#1051c9' }"></div>
        <div class="mgmt-platform-body">
          <div class="mgmt-platform-name">{{ platform.name }}</div>
          <div class="mgmt-platform-cat">
            <el-tag size="small">{{ platform.category }}</el-tag>
            <el-tag v-if="platform.embeddable" size="small" type="success" effect="plain">可内嵌</el-tag>
          </div>
        </div>
        <div class="mgmt-platform-actions">
          <el-button link type="primary" size="small">编辑</el-button>
          <el-button link type="danger" size="small">删除</el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';

const search = ref('');
const categoryFilter = ref('');

const categories = ['CMS', 'Social', 'AI', 'Media', 'Blog'];

const platforms = ref([
  { id: 1, name: '知乎', category: 'Social', embeddable: true, color: '#0084FF' },
  { id: 2, name: '今日头条', category: 'Media', embeddable: false, color: '#ED4040' },
  { id: 3, name: '百度', category: 'Media', embeddable: true, color: '#2932E1' },
  { id: 4, name: '百家号', category: 'Media', embeddable: true, color: '#2932E1' },
  { id: 5, name: '微信公众号', category: 'Social', embeddable: true, color: '#07C160' },
  { id: 6, name: '小红书', category: 'Social', embeddable: true, color: '#FF2442' },
  { id: 7, name: '抖音', category: 'Social', embeddable: true, color: '#FE2C55' },
  { id: 8, name: 'WordPress', category: 'CMS', embeddable: false, color: '#21759B' },
  { id: 9, name: '豆包', category: 'AI', embeddable: false, color: '#00D4AA' },
  { id: 10, name: 'DeepSeek', category: 'AI', embeddable: false, color: '#4D6BFE' },
  { id: 11, name: 'Kimi', category: 'AI', embeddable: false, color: '#1A73E8' },
  { id: 12, name: 'CSDN', category: 'Blog', embeddable: false, color: '#FC5531' }
]);

const filteredPlatforms = computed(() => {
  return platforms.value.filter((p) => {
    const matchSearch = !search.value || p.name.includes(search.value);
    const matchCategory = !categoryFilter.value || p.category === categoryFilter.value;
    return matchSearch && matchCategory;
  });
});
</script>

<style scoped>
.mgmt-page { display: flex; flex-direction: column; gap: 20px; }
.mgmt-toolbar { display: flex; align-items: center; justify-content: space-between; }
.mgmt-toolbar-left { display: flex; align-items: center; gap: 12px; }
.mgmt-row { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 16px; }
.mgmt-platform-card {
  background: #fff; border-radius: 14px; padding: 20px;
  display: flex; align-items: center; gap: 16px;
  box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06);
  border: 1px solid rgba(16, 81, 201, 0.06);
  transition: all 0.2s ease;
}
.mgmt-platform-card:hover { transform: translateY(-2px); box-shadow: 0 8px 24px rgba(16, 81, 201, 0.1); }
.mgmt-platform-color { width: 44px; height: 44px; border-radius: 12px; flex-shrink: 0; }
.mgmt-platform-body { flex: 1; min-width: 0; }
.mgmt-platform-name { font-size: 16px; font-weight: 700; color: #071534; margin-bottom: 6px; }
.mgmt-platform-cat { display: flex; gap: 6px; }
.mgmt-platform-actions { display: flex; flex-direction: column; gap: 4px; }
</style>
