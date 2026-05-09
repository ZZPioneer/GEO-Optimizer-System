<template>
  <div class="mgmt-page">
    <div class="mgmt-toolbar">
      <div class="mgmt-toolbar-left">
        <el-input v-model="search" placeholder="搜索用户..." prefix-icon="Search" style="width: 240px" clearable />
        <el-select v-model="roleFilter" placeholder="角色筛选" style="width: 140px" clearable>
          <el-option label="管理员" value="admin" />
          <el-option label="编辑者" value="editor" />
          <el-option label="只读" value="viewer" />
        </el-select>
      </div>
      <el-button type="primary" :icon="Plus">新增用户</el-button>
    </div>

    <div class="mgmt-card">
      <el-table :data="filteredUsers" style="width: 100%" stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="用户名" min-width="120" />
        <el-table-column prop="email" label="邮箱" min-width="180" />
        <el-table-column prop="company" label="公司" min-width="150" />
        <el-table-column prop="role" label="角色" width="100">
          <template #default="{ row }">
            <el-tag :type="row.role === 'admin' ? '' : row.role === 'editor' ? 'success' : 'info'" size="small">
              {{ row.role === 'admin' ? '管理员' : row.role === 'editor' ? '编辑者' : '只读' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
              {{ row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="trialEndAt" label="试用截止" width="130" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default>
            <el-button link type="primary" size="small">编辑</el-button>
            <el-button link type="warning" size="small">重置</el-button>
            <el-button link type="danger" size="small">禁用</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue';

const search = ref('');
const roleFilter = ref('');

const users = ref([
  { id: 1, username: 'admin', email: 'admin@geo-system.cn', company: 'GEO优化科技公司', role: 'admin', status: 1, trialEndAt: '2027-06-01' },
  { id: 2, username: 'zhangsan', email: 'zhangsan@example.com', company: '星辰科技', role: 'editor', status: 1, trialEndAt: '2026-12-01' },
  { id: 3, username: 'lisi', email: 'lisi@example.com', company: '云帆网络', role: 'editor', status: 1, trialEndAt: '2026-11-15' },
  { id: 4, username: 'wangwu', email: 'wangwu@example.com', company: '智慧医疗科技', role: 'editor', status: 1, trialEndAt: '2027-01-10' },
  { id: 5, username: 'viewer001', email: 'viewer@example.com', company: '-', role: 'viewer', status: 0, trialEndAt: '-' }
]);

const filteredUsers = computed(() => {
  return users.value.filter((u) => {
    const matchSearch = !search.value || u.username.includes(search.value) || u.email.includes(search.value);
    const matchRole = !roleFilter.value || u.role === roleFilter.value;
    return matchSearch && matchRole;
  });
});
</script>

<style scoped>
.mgmt-page { display: flex; flex-direction: column; gap: 20px; }
.mgmt-toolbar { display: flex; align-items: center; justify-content: space-between; }
.mgmt-toolbar-left { display: flex; align-items: center; gap: 12px; }
.mgmt-card { background: #fff; padding: 20px; border-radius: 16px; box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06); border: 1px solid rgba(16, 81, 201, 0.06); }
</style>
