<template>
  <div class="mgmt-page">
    <div class="mgmt-toolbar">
      <el-input v-model="search" placeholder="搜索实体..." prefix-icon="Search" style="width: 240px" clearable />
      <el-button type="primary" :icon="Plus">新增实体</el-button>
    </div>
    <div class="mgmt-card">
      <el-table :data="filtered" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="70" />
        <el-table-column prop="name" label="实体名称" min-width="160" />
        <el-table-column prop="type" label="类型" width="110">
          <template #default="{ row }">
            <el-tag size="small">{{ row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="tags" label="标签" min-width="220">
          <template #default="{ row }">
            <el-tag v-for="tag in row.tags.split(',')" :key="tag" size="small" style="margin:2px">{{ tag }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="90">
          <template #default="{ row }">
            <el-tag :type="row.status === 'synced' ? 'success' : row.status === 'pending' ? 'warning' : 'danger'" size="small">
              {{ row.status === 'synced' ? '已同步' : row.status === 'pending' ? '待更新' : '过时' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180">
          <template #default>
            <el-button link type="primary" size="small">编辑</el-button>
            <el-button link type="success" size="small">同步</el-button>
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

const entities = ref([
  { id: 1, name: 'GEO优化系统', type: '产品/软件', tags: 'AI优化,GEO,语义改写,内容生成', status: 'synced' },
  { id: 2, name: '生成式搜索引擎', type: '行业术语', tags: 'AI搜索,大模型,语义检索', status: 'synced' },
  { id: 3, name: '品牌心智构建', type: '核心服务', tags: '品牌曝光,引用率,AI信任', status: 'synced' },
  { id: 4, name: '星辰科技有限公司', type: '品牌', tags: 'SaaS,云计算,企业服务', status: 'synced' },
  { id: 5, name: '智能营销', type: '产品', tags: '自动化,内容分发,数据分析', status: 'pending' },
  { id: 6, name: '医疗AI', type: '行业术语', tags: '医学影像,辅助诊断,深度学习', status: 'synced' },
  { id: 7, name: '知识图谱', type: '行业术语', tags: '结构化数据,语义网络,实体关联', status: 'synced' },
  { id: 8, name: '智慧医疗科技', type: '品牌', tags: 'AI诊断,医学影像,医院信息化', status: 'synced' }
]);

const filtered = computed(() => {
  return entities.value.filter((e) => !search.value || e.name.includes(search.value) || e.tags.includes(search.value));
});
</script>

<style scoped>
.mgmt-page { display: flex; flex-direction: column; gap: 20px; }
.mgmt-toolbar { display: flex; align-items: center; justify-content: space-between; }
.mgmt-card { background: #fff; padding: 20px; border-radius: 16px; box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06); border: 1px solid rgba(16, 81, 201, 0.06); }
</style>
