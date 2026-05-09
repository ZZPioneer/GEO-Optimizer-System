<template>
  <section class="geo-creation geo-scroll-section" id="section-creation" data-geo-section="section-creation">
    <div class="geo-creation-container">
      <div class="geo-creation-grid">
        <div class="geo-creation-left">
          <div class="geo-creation-hero">
            <span class="geo-creation-pill">Batch Generation · 批量智能创作</span>
            <h2 class="geo-creation-title">智能批量创作高质量内容</h2>
            <p class="geo-creation-description">
              支持模板 / 关键词 / 标题等自定义规则，批量产出差异化内容并自动分发至全平台，让内容营销与 SEO 全程无人值守。
            </p>
            <div class="geo-flow-topology">
              <div v-for="(node, index) in flowNodes" :key="index" class="geo-topology-node-wrapper">
                <div class="geo-topology-node">
                  <span class="geo-topology-label">{{ node.label }}</span>
                  <span class="geo-topology-value">{{ node.value }}</span>
                </div>
                <span v-if="index < flowNodes.length - 1" class="geo-topology-arrow"></span>
              </div>
            </div>
            <div class="geo-flow-info">
              <div v-for="(info, index) in flowInfos" :key="index" class="geo-flow-info-item">
                <small>{{ info.label }}</small>
                <strong>{{ info.value }}</strong>
              </div>
            </div>
          </div>
        </div>
        <div class="geo-creation-right">
          <div class="geo-engine-diagram">
            <div class="geo-engine-meta">
              <div>
                <span class="geo-engine-label">CONTENT ENGINE</span>
                <h3>内容生成引擎</h3>
              </div>
            </div>
            <div class="geo-creation-highlights">
              <span v-for="chip in highlights" :key="chip" class="geo-highlight-chip">{{ chip }}</span>
            </div>
            <div class="geo-engine-status-list">
              <div v-for="(status, index) in statuses" :key="index" class="geo-status-item">
                <small>{{ status.label }}</small>
                <strong>{{ status.value }}</strong>
                <span>{{ status.desc }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
const flowNodes = [
  { label: 'INPUT', value: '关键词 · 模板' },
  { label: 'MODE', value: 'AI + 人工' },
  { label: 'STYLE', value: '语言 · 语气' },
  { label: 'OUTPUT', value: 'SEO HTML · 配图' }
];

const flowInfos = [
  { label: '插图策略', value: '自动匹配 · 图表联动' },
  { label: '结构控制', value: '篇幅 · H1-H4 可视化' },
  { label: '发布触发', value: '按规则批量调用' }
];

const highlights = ['AI · 人工自由切换', '多语言 + 语气设定', '插图策略 / 自动配图'];

const statuses = [
  { label: '插图通道', value: 'Auto', desc: '图库 + 图表双策略' },
  { label: 'SEO 构建', value: 'Schema + HTML', desc: '结构化完成' },
  { label: '发布节奏', value: '无人值守', desc: '按规则批量执行' },
  { label: '批处理', value: '智能批量创作', desc: '按规则批量创作文章' }
];
</script>

<style scoped>
.geo-creation {
  padding: 100px 24px;
  background: #fff;
}

.geo-creation-container {
  max-width: 1320px;
  margin: 0 auto;
}

.geo-creation-grid {
  display: grid;
  grid-template-columns: 1fr 0.7fr;
  gap: 80px;
  align-items: center;
}

.geo-creation-pill {
  display: inline-block;
  padding: 6px 16px;
  background: rgba(16, 81, 201, 0.08);
  color: #1051c9;
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 24px;
}

.geo-creation-title {
  font-size: 36px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 24px;
}

.geo-creation-description {
  font-size: 18px;
  line-height: 1.8;
  color: rgba(7, 21, 52, 0.7);
  margin-bottom: 40px;
}

.geo-creation-hero {
  padding: 40px;
  background: #f5f5f5;
  border-radius: 32px;
  box-shadow: 0 40px 80px rgba(0, 0, 0, 0.05);
}

.geo-flow-topology {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 10px;
  margin-bottom: 40px;
}

.geo-topology-node-wrapper {
  display: flex;
  align-items: center;
  gap: 20px;
}

.geo-topology-node-wrapper:nth-child(4) {
  grid-column: 1 / -1;
}

.geo-topology-node-wrapper:nth-child(3) .geo-topology-arrow {
  display: none;
}

.geo-topology-node {
  flex: 1;
  padding: 16px 20px;
  background: #f8fbff;
  border-radius: 12px;
  border: 1px solid rgba(16, 81, 201, 0.1);
  display: flex;
  flex-direction: column;
  align-items: center;
  text-align: center;
}

.geo-topology-label {
  font-size: 10px;
  font-weight: 700;
  color: rgba(16, 81, 201, 0.5);
  margin-bottom: 4px;
}

.geo-topology-value {
  font-size: 14px;
  font-weight: 700;
  color: #071534;
}

.geo-topology-arrow {
  width: 0;
  height: 0;
  border: 5px solid transparent;
  border-left-color: rgba(16, 81, 201, 0.25);
  flex-shrink: 0;
}

.geo-flow-info {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 12px;
}

.geo-flow-info-item {
  display: flex;
  flex-direction: column;
  padding: 20px;
  background: #f8fbff;
  border-radius: 12px;
  border: 1px solid rgba(16, 81, 201, 0.08);
}

.geo-flow-info-item small {
  font-size: 12px;
  color: rgba(7, 21, 52, 0.5);
  margin-bottom: 4px;
}

.geo-flow-info-item strong {
  font-size: 16px;
  color: #1051c9;
}

.geo-engine-diagram {
  padding: 40px;
  background: #1051c9;
  border-radius: 32px;
  color: #fff;
  box-shadow: 0 40px 80px rgba(16, 81, 201, 0.3);
}

.geo-engine-label {
  font-size: 12px;
  font-weight: 700;
  opacity: 0.6;
}

.geo-engine-diagram h3 {
  font-size: 28px;
  font-weight: 800;
  margin: 8px 0 32px;
}

.geo-creation-highlights {
  display: flex;
  gap: 12px;
  margin-bottom: 32px;
  flex-wrap: wrap;
}

.geo-highlight-chip {
  padding: 8px 16px;
  background: rgba(255, 255, 255, 0.15);
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
  backdrop-filter: blur(8px);
}

.geo-engine-status-list {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 24px;
}

.geo-status-item {
  display: flex;
  flex-direction: column;
  padding: 20px;
  background: rgba(255, 255, 255, 0.08);
  border-radius: 16px;
}

.geo-status-item small {
  font-size: 12px;
  opacity: 0.6;
  margin-bottom: 4px;
}

.geo-status-item strong {
  font-size: 18px;
  margin-bottom: 4px;
}

.geo-status-item span {
  font-size: 13px;
  opacity: 0.7;
}

@media (max-width: 991px) {
  .geo-creation-grid {
    grid-template-columns: 1fr;
  }
}
</style>
