<template>
  <div class="batch-page">
    <div class="page-hero">
      <div class="hero-content">
        <h2 class="hero-title">批量任务管理</h2>
        <p class="hero-desc">批量导入文案，一键完成 GEO 优化并导出成品</p>
      </div>
    </div>

    <div class="content-card">
      <div class="batch-bar">
        <div class="batch-actions">
          <el-upload class="upload-inline" action="#" :auto-upload="false" multiple>
            <template #trigger>
              <el-button type="primary" size="large" round>
                <el-icon><Upload /></el-icon> 批量导入文案 (Excel/Word)
              </el-button>
            </template>
          </el-upload>
          <el-button type="success" size="large" round icon="VideoPlay" @click="startBatch">
            一键开始批量 GEO 优化
          </el-button>
          <el-button size="large" round icon="Download">导出优化成品</el-button>
        </div>
      </div>

      <el-table :data="batchTasks" class="geo-table">
        <el-table-column prop="id" label="任务ID" width="100" />
        <el-table-column prop="filename" label="文件名" />
        <el-table-column prop="industry" label="行业" width="120" />
        <el-table-column prop="status" label="状态" width="120">
          <template #default="scope">
            <el-tag :type="statusType(scope.row.status)" effect="light" round>{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="score" label="GEO评分" width="100">
          <template #default="scope">
            <span v-if="scope.row.score !== '-'" class="score-value">{{ scope.row.score }}</span>
            <span v-else class="score-pending">{{ scope.row.score }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="time" label="创建时间" width="180" />
        <el-table-column label="操作" width="150">
          <template #default>
            <el-button link type="primary">预览</el-button>
            <el-button link type="primary">下载</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-wrap">
        <el-pagination background layout="prev, pager, next" :total="100" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { ElMessage } from 'element-plus';

const batchTasks = [
  { id: 'T1001', filename: '2024夏季新品推广文案.docx', industry: '电子商务', status: '已完成', score: 92, time: '2024-05-04 14:20' },
  { id: 'T1002', filename: '智能音箱核心卖点解析.txt', industry: '科技数码', status: '进行中', score: '-', time: '2024-05-05 09:15' },
  { id: 'T1003', filename: '儿童益智玩具科普稿.docx', industry: '教育培训', status: '已完成', score: 88, time: '2024-05-05 10:30' },
  { id: 'T1004', filename: '品牌年度背书稿.pdf', industry: '品牌策划', status: '待处理', score: '-', time: '2024-05-05 11:45' },
];

const statusType = (status) => {
  switch (status) {
    case '已完成': return 'success';
    case '进行中': return '';
    case '待处理': return 'info';
    default: return '';
  }
};

const startBatch = () => {
  ElMessage.success('批量任务已启动，请稍后在任务列表中查看结果');
};
</script>

<style scoped>
.batch-page {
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

.batch-bar {
  margin-bottom: 24px;
  padding: 20px;
  background: linear-gradient(135deg, rgba(16, 81, 201, 0.03), rgba(55, 180, 231, 0.03));
  border-radius: 16px;
  border: 1px solid rgba(16, 81, 201, 0.06);
}

.batch-actions {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}

.upload-inline {
  display: inline-flex;
}

.geo-table {
  border-radius: 12px;
  overflow: hidden;
}

.geo-table :deep(.el-table__header th) {
  background: #f8f9fa;
  font-weight: 600;
  color: #071534;
}

.score-value {
  font-weight: 700;
  color: #67C23A;
}

.score-pending {
  color: #c0c4cc;
}

.pagination-wrap {
  margin-top: 24px;
  display: flex;
  justify-content: flex-end;
}
</style>
