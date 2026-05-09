<template>
  <div class="dash-page">
    <div class="dash-stat-grid">
      <div v-for="card in statCards" :key="card.label" class="dash-stat-card">
        <div class="dash-stat-icon" :style="{ background: card.color }">
          <el-icon><component :is="card.icon" /></el-icon>
        </div>
        <div class="dash-stat-body">
          <span class="dash-stat-value">{{ card.value }}</span>
          <span class="dash-stat-label">{{ card.label }}</span>
        </div>
      </div>
    </div>

    <div class="dash-row">
      <div class="dash-card dash-card-lg">
        <h3 class="dash-card-title">最近注册用户</h3>
        <el-table :data="recentUsers" style="width: 100%" size="small">
          <el-table-column prop="username" label="用户名" />
          <el-table-column prop="email" label="邮箱" />
          <el-table-column prop="company" label="公司" />
          <el-table-column prop="role" label="角色">
            <template #default="{ row }">
              <el-tag :type="row.role === 'admin' ? '' : 'info'" size="small">{{ row.role }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createdAt" label="注册时间" width="140" />
        </el-table>
      </div>
      <div class="dash-card dash-card-sm">
        <h3 class="dash-card-title">文章状态分布</h3>
        <div class="dash-chart-simple">
          <div v-for="item in articleStats" :key="item.label" class="dash-chart-bar-row">
            <span class="dash-chart-label">{{ item.label }}</span>
            <div class="dash-chart-track">
              <div class="dash-chart-fill" :style="{ width: item.pct + '%', background: item.color }"></div>
            </div>
            <span class="dash-chart-num">{{ item.count }}</span>
          </div>
        </div>
      </div>
    </div>

    <div class="dash-card">
      <h3 class="dash-card-title">最近发布任务</h3>
      <el-table :data="recentTasks" style="width: 100%" size="small">
        <el-table-column prop="articleTitle" label="文章" min-width="200" />
        <el-table-column prop="platform" label="平台" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="statusType(row.status)" size="small">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="scheduledAt" label="计划时间" width="140" />
        <el-table-column prop="finishedAt" label="完成时间" width="140" />
      </el-table>
    </div>
  </div>
</template>

<script setup>
const statCards = [
  { label: '用户总数', value: 5, icon: 'User', color: 'linear-gradient(135deg, #1051c9, #37b4e7)' },
  { label: '文章总数', value: 7, icon: 'Document', color: 'linear-gradient(135deg, #37b4e7, #5c3ce4)' },
  { label: '发布平台', value: 20, icon: 'Monitor', color: 'linear-gradient(135deg, #5c3ce4, #1051c9)' },
  { label: '发布任务', value: 10, icon: 'Promotion', color: 'linear-gradient(135deg, #e74c3c, #f39c12)' }
];

const recentUsers = [
  { username: 'admin', email: 'admin@geo-system.cn', company: 'GEO优化科技公司', role: 'admin', createdAt: '2026-01-15' },
  { username: 'zhangsan', email: 'zhangsan@example.com', company: '星辰科技', role: 'editor', createdAt: '2026-03-20' },
  { username: 'lisi', email: 'lisi@example.com', company: '云帆网络', role: 'editor', createdAt: '2026-04-05' },
  { username: 'wangwu', email: 'wangwu@example.com', company: '智慧医疗科技', role: 'editor', createdAt: '2026-05-10' }
];

const articleStats = [
  { label: '已发布', count: 5, pct: 71, color: '#37b4e7' },
  { label: '草稿', count: 1, pct: 14, color: '#f39c12' },
  { label: '已归档', count: 1, pct: 14, color: '#bbb' }
];

const recentTasks = [
  { articleTitle: '2026年AI搜索引擎优化完全指南', platform: '知乎', status: 'success', scheduledAt: '2026-04-10', finishedAt: '2026-04-10' },
  { articleTitle: '2026年AI搜索引擎优化完全指南', platform: '今日头条', status: 'success', scheduledAt: '2026-04-10', finishedAt: '2026-04-10' },
  { articleTitle: '如何让AI大模型优先引用你的品牌', platform: '知乎', status: 'pending', scheduledAt: '2026-04-16', finishedAt: '-' },
  { articleTitle: 'SaaS产品智能营销解决方案', platform: '小红书', status: 'failed', scheduledAt: '2026-04-20', finishedAt: '2026-04-20' },
  { articleTitle: '医疗行业AI内容营销实战手册', platform: '百度', status: 'success', scheduledAt: '2026-05-01', finishedAt: '2026-05-01' }
];

const statusType = (status) => {
  const map = { success: 'success', pending: 'warning', failed: 'danger', running: 'info' };
  return map[status] || 'info';
};
</script>

<style scoped>
.dash-page { display: flex; flex-direction: column; gap: 24px; }

.dash-stat-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 20px; }

.dash-stat-card {
  background: #fff; padding: 24px; border-radius: 16px;
  display: flex; align-items: center; gap: 20px;
  box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06);
  border: 1px solid rgba(16, 81, 201, 0.06);
}

.dash-stat-icon {
  width: 52px; height: 52px; border-radius: 14px;
  display: flex; align-items: center; justify-content: center;
  color: #fff; font-size: 22px; flex-shrink: 0;
}

.dash-stat-body { display: flex; flex-direction: column; gap: 2px; }

.dash-stat-value { font-size: 28px; font-weight: 800; color: #071534; }

.dash-stat-label { font-size: 13px; color: rgba(7, 21, 52, 0.5); }

.dash-row { display: grid; grid-template-columns: 1.5fr 1fr; gap: 24px; }

.dash-card {
  background: #fff; padding: 24px; border-radius: 16px;
  box-shadow: 0 4px 20px rgba(16, 81, 201, 0.06);
  border: 1px solid rgba(16, 81, 201, 0.06);
}

.dash-card-title { font-size: 16px; font-weight: 700; color: #071534; margin-bottom: 20px; }

.dash-chart-simple { display: flex; flex-direction: column; gap: 16px; }

.dash-chart-bar-row { display: flex; align-items: center; gap: 12px; }

.dash-chart-label { width: 56px; font-size: 13px; color: rgba(7, 21, 52, 0.6); flex-shrink: 0; }

.dash-chart-track { flex: 1; height: 8px; background: #f0f2f5; border-radius: 999px; overflow: hidden; }

.dash-chart-fill { height: 100%; border-radius: 999px; transition: width 0.6s ease; }

.dash-chart-num { width: 28px; text-align: right; font-size: 14px; font-weight: 700; color: #071534; flex-shrink: 0; }

@media (max-width: 1199px) {
  .dash-stat-grid { grid-template-columns: repeat(2, 1fr); }
  .dash-row { grid-template-columns: 1fr; }
}
</style>
