<template>
  <section class="geo-know geo-scroll-section" id="section-know" data-geo-section="section-know">
    <div class="geo-know-container">
      <div class="geo-know-grid">
        <div class="geo-know-left">
          <span class="geo-know-pill">AGENT KNOWLEDGE HUB · AI智能体知识库</span>
          <h2 class="geo-know-title">AI智能体知识库</h2>
          <p class="geo-know-desc">
            可导入企业专属信息与经验，系统化转化为 AI 能调用的知识，助力大模型准确回应企业相关专属问题。
          </p>
          <div class="geo-know-feature-grid">
            <div v-for="(feature, index) in features" :key="index" class="geo-know-feature-card">
              <h4>{{ feature.title }}</h4>
              <p>{{ feature.desc }}</p>
            </div>
          </div>
          <div class="geo-know-stats">
            <div v-for="(stat, index) in stats" :key="index" class="geo-know-stat">
              <strong>{{ stat.value }}</strong>
              <span>{{ stat.label }}</span>
            </div>
          </div>
        </div>
        <div class="geo-know-right">
          <img src="F:\geo-optimize-system\frontend-UI\src\assets\images\home_fun_002.png" alt="AI知识库示意图">
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
const features = [
  { title: '多源导入', desc: '文档 / CRM / FAQ / 视频字幕 / API 数据一键接入。' },
  { title: '结构化治理', desc: '实体抽取、语义分层、知识图谱实时更新。' },
  { title: '数据版本溯源', desc: '结构化数据管理版本回溯可追踪。' }
];

const stats = [
  { value: '3 min', label: '批量导入上线' },
  { value: '99.2%', label: '回答命中率' },
  { value: '24×7', label: '实时响应' }
];
</script>

<style scoped>
.geo-know {
  padding: 100px 24px;
  background: #f8fbff;
}

.geo-know-container {
  max-width: 1320px;
  margin: 0 auto;
}

.geo-know-grid {
  display: grid;
  grid-template-columns: 1.2fr 0.8fr;
  gap: 60px;
  align-items: center;
}

.geo-know-pill {
  display: inline-block;
  padding: 6px 16px;
  background: rgba(16, 81, 201, 0.08);
  color: #1051c9;
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 24px;
}

.geo-know-title {
  font-size: 36px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 24px;
}

.geo-know-desc {
  font-size: 18px;
  line-height: 1.8;
  color: rgba(7, 21, 52, 0.7);
  margin-bottom: 40px;
}

.geo-know-feature-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 40px;
}

.geo-know-feature-card {
  padding: 24px;
  background: #fff;
  border-radius: 16px;
  border: 1px solid rgba(16, 81, 201, 0.08);
  box-shadow: 0 10px 30px rgba(16, 81, 201, 0.05);
}

.geo-know-feature-card h4 {
  font-size: 18px;
  font-weight: 700;
  margin-bottom: 12px;
  color: #1051c9;
}

.geo-know-feature-card p {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.6);
  line-height: 1.6;
}

.geo-know-stats {
  display: flex;
  gap: 40px;
}

.geo-know-stat {
  display: flex;
  flex-direction: column;
}

.geo-know-stat strong {
  font-size: 32px;
  font-weight: 800;
  color: #1051c9;
}

.geo-know-stat span {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.6);
}

.geo-know-right img {
  width: 100%;
  height: auto;
  transform: scale(1.1);
}

@media (max-width: 991px) {
  .geo-know-grid {
    grid-template-columns: 1fr;
  }
  .geo-know-feature-grid {
    grid-template-columns: 1fr;
  }
  .geo-know-right {
    display: none;
  }
}
</style>
