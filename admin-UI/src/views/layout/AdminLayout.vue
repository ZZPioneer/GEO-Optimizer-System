<template>
  <div class="admin-layout">
    <aside class="admin-sidebar">
      <div class="admin-sidebar-brand">
        <span class="admin-brand-text">GEO 管理</span>
      </div>
      <nav class="admin-nav">
        <router-link
          v-for="item in menuItems"
          :key="item.path"
          :to="'/' + item.path"
          class="admin-nav-item"
          :class="{ active: currentPath === '/' + item.path || (item.path === 'dashboard' && currentPath === '/') }"
        >
          <el-icon class="admin-nav-icon"><component :is="item.icon" /></el-icon>
          <span class="admin-nav-label">{{ item.label }}</span>
        </router-link>
      </nav>
      <div class="admin-sidebar-footer">
        <a class="admin-logout-btn" @click="handleLogout">
          <el-icon><SwitchButton /></el-icon>
          <span>退出登录</span>
        </a>
      </div>
    </aside>
    <div class="admin-main">
      <header class="admin-header">
        <div class="admin-header-left">
          <el-breadcrumb separator=">">
            <el-breadcrumb-item :to="{ path: '/dashboard' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ pageTitle }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        <div class="admin-header-right">
          <span class="admin-header-greeting">管理员</span>
          <div class="admin-header-avatar">A</div>
        </div>
      </header>
      <main class="admin-content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';

const route = useRoute();
const router = useRouter();

const currentPath = computed(() => route.path);
const pageTitle = computed(() => route.meta.title || '首页');

const menuItems = [
  { path: 'dashboard', label: '仪表盘', icon: 'Odometer' },
  { path: 'users', label: '用户管理', icon: 'User' },
  { path: 'articles', label: '文章管理', icon: 'Document' },
  { path: 'platforms', label: '平台管理', icon: 'Monitor' },
  { path: 'entities', label: '实体管理', icon: 'Share' },
  { path: 'knowledge', label: '知识库管理', icon: 'Collection' },
  { path: 'faq', label: 'FAQ 管理', icon: 'ChatLineSquare' },
  { path: 'workflows', label: '工作流管理', icon: 'Connection' },
  { path: 'scenarios', label: '场景管理', icon: 'DataAnalysis' }
];

const handleLogout = () => {
  router.push('/login');
  ElMessage.success('已退出登录');
};
</script>

<style scoped>
.admin-layout {
  display: flex;
  height: 100vh;
  background: #f5f7fa;
  font-family: 'Inter', 'HarmonyOS Sans', 'PingFang SC', 'Microsoft Yahei', sans-serif;
}

.admin-sidebar {
  width: 240px;
  background: linear-gradient(180deg, #1051c9 0%, #0d44a8 100%);
  display: flex;
  flex-direction: column;
  flex-shrink: 0;
  box-shadow: 4px 0 24px rgba(16, 81, 201, 0.15);
}

.admin-sidebar-brand {
  padding: 24px 20px 20px;
  border-bottom: 1px solid rgba(227, 248, 244, 0.12);
}

.admin-brand-text {
  font-size: 20px;
  font-weight: 800;
  color: #e3f8f4;
  letter-spacing: 2px;
}

.admin-nav {
  flex: 1;
  padding: 12px 12px;
  display: flex;
  flex-direction: column;
  gap: 2px;
  overflow-y: auto;
}

.admin-nav-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
  border-radius: 12px;
  color: rgba(227, 248, 244, 0.7);
  text-decoration: none;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.2s ease;
}

.admin-nav-item:hover {
  background: rgba(227, 248, 244, 0.1);
  color: #e3f8f4;
}

.admin-nav-item.active,
.admin-nav-item.router-link-active {
  background: rgba(227, 248, 244, 0.15);
  color: #e3f8f4;
  font-weight: 600;
}

.admin-nav-icon {
  font-size: 18px;
  flex-shrink: 0;
}

.admin-nav-label {
  white-space: nowrap;
}

.admin-sidebar-footer {
  padding: 16px 20px;
  border-top: 1px solid rgba(227, 248, 244, 0.12);
}

.admin-logout-btn {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 16px;
  border-radius: 10px;
  color: rgba(227, 248, 244, 0.6);
  text-decoration: none;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.admin-logout-btn:hover {
  background: rgba(227, 248, 244, 0.1);
  color: #e3f8f4;
}

.admin-main {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-width: 0;
}

.admin-header {
  height: 60px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 32px;
  border-bottom: 1px solid rgba(16, 81, 201, 0.08);
  box-shadow: 0 2px 12px rgba(16, 81, 201, 0.04);
  flex-shrink: 0;
}

.admin-header-left {
  display: flex;
  align-items: center;
}

.admin-header-right {
  display: flex;
  align-items: center;
  gap: 12px;
}

.admin-header-greeting {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.6);
}

.admin-header-avatar {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  background: linear-gradient(135deg, #1051c9, #37b4e7);
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 16px;
  font-weight: 700;
}

.admin-content {
  flex: 1;
  padding: 24px 32px;
  overflow-y: auto;
}
</style>
