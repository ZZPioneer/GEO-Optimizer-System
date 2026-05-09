<template>
  <el-container class="layout-container">
    <el-aside width="240px" class="layout-aside">
      <div class="logo" @click="$router.push('/system/workflow')">
        <div class="logo-icon">
          <el-icon size="22"><Position /></el-icon>
        </div>
        <span class="logo-text">GEO Optimize System</span>
      </div>
      <el-menu
        :default-active="activeMenu"
        class="layout-menu"
        router
        background-color="transparent"
        text-color="rgba(227, 248, 244, 0.75)"
        active-text-color="#ffffff"
      >
        <el-sub-menu index="geo-workflow" class="menu-group">
          <template #title>
            <el-icon><Connection /></el-icon>
            <span>GEO 优化全链路工作流</span>
          </template>
          <el-menu-item index="/workflow" class="menu-item">
            <el-icon><Guide /></el-icon>
            <span>工作流总览</span>
          </el-menu-item>
          <el-menu-item index="/scenario" class="menu-item">
            <el-icon><ChatLineRound /></el-icon>
            <span>场景意图分析</span>
          </el-menu-item>
          <el-menu-item index="/content-feed" class="menu-item">
            <el-icon><Sugar /></el-icon>
            <span>AI 饲料生成</span>
          </el-menu-item>
          <el-menu-item index="/video-script" class="menu-item">
            <el-icon><VideoCamera /></el-icon>
            <span>视频脚本生成</span>
          </el-menu-item>
          <el-menu-item index="/ai-canteen" class="menu-item">
            <el-icon><Food /></el-icon>
            <span>AI 觅食食堂</span>
          </el-menu-item>
        </el-sub-menu>
        <el-menu-item index="/content-optimize" class="menu-item-single">
          <el-icon><Edit /></el-icon>
          <span>内容智能优化</span>
        </el-menu-item>
        <el-menu-item index="/entity-mind" class="menu-item-single">
          <el-icon><Share /></el-icon>
          <span>实体心智构建</span>
        </el-menu-item>
        <el-menu-item index="/engine-eval" class="menu-item-single">
          <el-icon><Checked /></el-icon>
          <span>引擎模拟测评</span>
        </el-menu-item>
        <el-menu-item index="/batch-task" class="menu-item-single">
          <el-icon><Files /></el-icon>
          <span>批量任务管理</span>
        </el-menu-item>
      </el-menu>
      <div class="sidebar-footer">
        <span class="version-tag">v0.1.0 ALPHA</span>
      </div>
    </el-aside>
    <el-container>
      <el-header class="layout-header">
        <div class="header-left">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/' }">
              <el-icon><HomeFilled /></el-icon>
              <span>首页</span>
            </el-breadcrumb-item>
            <el-breadcrumb-item>
              <span class="current-page">{{ currentTitle }}</span>
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        <div class="header-right">
          <div class="header-actions">
            <el-tooltip content="返回门户" placement="bottom">
              <el-button class="header-icon-btn" circle @click="$router.push('/')">
                <el-icon size="18"><HomeFilled /></el-icon>
              </el-button>
            </el-tooltip>
          </div>
          <el-dropdown trigger="click">
            <div class="user-avatar">
              <el-avatar size="32" icon="UserFilled" />
              <span class="user-name">Admin</span>
              <el-icon class="user-arrow"><ArrowDown /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item>
                  <el-icon><User /></el-icon> 个人中心
                </el-dropdown-item>
                <el-dropdown-item divided @click="handleLogout">
                  <el-icon><SwitchButton /></el-icon> 退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-main class="layout-main">
        <router-view v-slot="{ Component }">
          <transition name="fade-transform" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useGeoStore } from '@/store/geo';

const route = useRoute();
const router = useRouter();
const geoStore = useGeoStore();

const activeMenu = computed(() => route.path);
const currentTitle = computed(() => route.meta.title || '首页');

// 退出登录
const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 清除认证状态
    geoStore.logout();
    ElMessage.success('已退出登录');
    // 跳转到登录页
    router.push('/user/login');
  }).catch(() => {
    // 用户取消
  });
};
</script>

<style scoped>
.layout-container {
  height: 100vh;
  font-family: 'Inter', 'HarmonyOS Sans', 'PingFang SC', 'Microsoft YaHei', sans-serif;
}

.layout-aside {
  background: linear-gradient(180deg, #1051c9 0%, #0b3d9e 100%);
  color: #e3f8f4;
  transition: width 0.3s ease;
  display: flex;
  flex-direction: column;
  box-shadow: 4px 0 24px rgba(16, 81, 201, 0.15);
  position: relative;
  z-index: 10;
}

.logo {
  height: 64px;
  display: flex;
  align-items: center;
  padding: 0 20px;
  gap: 12px;
  border-bottom: 1px solid rgba(227, 248, 244, 0.1);
  cursor: pointer;
  transition: background 0.2s ease;
  flex-shrink: 0;
}

.logo:hover {
  background: rgba(255, 255, 255, 0.06);
}

.logo-icon {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  background: rgba(227, 248, 244, 0.15);
  display: flex;
  align-items: center;
  justify-content: center;
  color: #e3f8f4;
  flex-shrink: 0;
}

.logo-text {
  font-size: 16px;
  font-weight: 700;
  letter-spacing: 0.02em;
  white-space: nowrap;
}

.layout-menu {
  border-right: none;
  flex: 1;
  overflow-y: auto;
  padding: 8px 0;
}

.layout-menu :deep(.el-sub-menu__title) {
  height: 48px;
  line-height: 48px;
  font-weight: 600;
  font-size: 14px;
  color: rgba(227, 248, 244, 0.75);
  padding-left: 20px !important;
  transition: all 0.2s ease;
}

.layout-menu :deep(.el-sub-menu__title:hover) {
  color: #ffffff;
  background: rgba(255, 255, 255, 0.08);
}

.layout-menu :deep(.el-sub-menu.is-active .el-sub-menu__title) {
  color: #ffffff;
}

.layout-menu :deep(.el-menu-item) {
  height: 42px;
  line-height: 42px;
  font-size: 13px;
  padding-left: 52px !important;
  transition: all 0.2s ease;
  border-radius: 0;
  margin: 2px 8px;
  border-radius: 8px;
}

.layout-menu :deep(.el-menu-item:hover) {
  color: #ffffff;
  background: rgba(255, 255, 255, 0.08);
}

.layout-menu :deep(.el-menu-item.is-active) {
  color: #ffffff;
  background: rgba(55, 180, 231, 0.2);
  font-weight: 600;
  border-right: 3px solid #37b4e7;
}

.layout-menu :deep(.el-sub-menu .el-menu) {
  background: transparent;
}

.menu-item-single {
  margin-top: 4px;
}

.menu-item-single :deep(.el-menu-item) {
  padding-left: 20px !important;
}

.sidebar-footer {
  padding: 16px 20px;
  border-top: 1px solid rgba(227, 248, 244, 0.1);
  flex-shrink: 0;
}

.version-tag {
  font-size: 11px;
  color: rgba(227, 248, 244, 0.4);
  letter-spacing: 0.06em;
}

.layout-header {
  height: 64px;
  background: #ffffff;
  border-bottom: 1px solid rgba(16, 81, 201, 0.08);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  box-shadow: 0 2px 12px rgba(16, 81, 201, 0.04);
  position: relative;
  z-index: 9;
}

.header-left {
  display: flex;
  align-items: center;
}

.header-left :deep(.el-breadcrumb) {
  font-size: 14px;
}

.header-left :deep(.el-breadcrumb__item) {
  display: flex;
  align-items: center;
}

.header-left :deep(.el-breadcrumb__inner) {
  color: #909399;
  font-weight: 500;
  display: flex;
  align-items: center;
  gap: 4px;
  transition: color 0.2s ease;
}

.header-left :deep(.el-breadcrumb__inner:hover) {
  color: #1051c9;
}

.current-page {
  color: #1051c9;
  font-weight: 600;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 16px;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 8px;
}

.header-icon-btn {
  width: 34px;
  height: 34px;
  border: 1px solid #e4e7ed;
  color: #909399;
  transition: all 0.2s ease;
}

.header-icon-btn:hover {
  color: #1051c9;
  border-color: #1051c9;
  background: rgba(16, 81, 201, 0.04);
}

.user-avatar {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 4px 8px;
  border-radius: 999px;
  transition: background 0.2s ease;
}

.user-avatar:hover {
  background: rgba(16, 81, 201, 0.04);
}

.user-avatar :deep(.el-avatar) {
  background: linear-gradient(135deg, #37b4e7, #5c3ce4);
  color: #fff;
}

.user-name {
  font-size: 14px;
  font-weight: 500;
  color: #303133;
}

.user-arrow {
  color: #909399;
  font-size: 12px;
  transition: transform 0.2s ease;
}

.layout-main {
  background: linear-gradient(180deg, #f8fbff 0%, #f0f2f5 100%);
  padding: 24px;
  overflow-y: auto;
}

.fade-transform-enter-active,
.fade-transform-leave-active {
  transition: all 0.3s ease;
}

.fade-transform-enter-from {
  opacity: 0;
  transform: translateY(12px);
}

.fade-transform-leave-to {
  opacity: 0;
  transform: translateY(-12px);
}
</style>
