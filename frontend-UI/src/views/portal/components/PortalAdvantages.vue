<template>
  <section class="geo-advantages geo-scroll-section" id="section-advantages" data-geo-section="section-advantages">
    <div class="geo-adv-container">
      <div class="geo-adv-header">
        <span class="geo-adv-pill">OUR ADVANTAGES · 我们的优势</span>
        <h2 class="geo-adv-title">为AI搜索时代打造的增长引擎</h2>
        <p class="geo-adv-subtitle">
          从底层技术到内容分发，我们构建了覆盖训练、创作、分发与沉淀的全链路矩阵，让品牌在AI答案位与搜索结果中始终占据主动。
        </p>
      </div>
      <div class="geo-adv-grid">
        <div v-for="(adv, index) in advantages" :key="index" class="geo-adv-card">
          <div class="geo-adv-number">{{ adv.number }}</div>
          <h3>{{ adv.title }}</h3>
          <p>{{ adv.desc }}</p>
          <span class="geo-adv-tag">{{ adv.tag }}</span>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
const advantages = [
  {
    number: '01',
    title: '全链路自研，技术领先',
    desc: '100% 自主研发架构，紧跟 AI 模型规则快速迭代，持续输出最新策略，为客户构筑难以复制的技术护城河。',
    tag: 'Tech Stack'
  },
  {
    number: '02',
    title: '一键分发，海量权威曝光',
    desc: '内容一键触达全国主流门户、权威媒体及社交矩阵，品牌信息即时获得最大范围曝光与权威背书。',
    tag: 'Distribution'
  },
  {
    number: '03',
    title: '智能创作，兼顾SEO与GEO',
    desc: 'AI 深度融合 SEO / GEO 双规则，自动生成既能提排名又能让大模型引用推荐的高质量内容。',
    tag: 'SEO · GEO'
  },
  {
    number: '04',
    title: '品效合一，驱动业务增长',
    desc: '抢占 “AI答案位” 并沉淀品牌数字资产，直接提升搜索流量、咨询量，持续降低获客成本。',
    tag: 'Growth'
  }
];
</script>

<style scoped>
.geo-advantages {
  padding: 100px 24px;
  background: #f8fbff;
}

.geo-adv-container {
  max-width: 1320px;
  margin: 0 auto;
}

.geo-adv-header {
  text-align: center;
  max-width: 800px;
  margin: 0 auto 60px;
}

.geo-adv-pill {
  display: inline-block;
  padding: 6px 16px;
  background: rgba(16, 81, 201, 0.08);
  color: #1051c9;
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 24px;
}

.geo-adv-title {
  font-size: 36px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 24px;
}

.geo-adv-subtitle {
  font-size: 18px;
  line-height: 1.8;
  color: rgba(7, 21, 52, 0.7);
}

.geo-adv-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 30px;
}

.geo-adv-card {
  padding: 40px 32px;
  background: #fff;
  border-radius: 24px;
  border: 1px solid rgba(16, 81, 201, 0.08);
  box-shadow: 0 20px 40px rgba(16, 81, 201, 0.05);
  position: relative;
  transition: all 0.3s ease;
}

.geo-adv-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 30px 60px rgba(16, 81, 201, 0.1);
}

.geo-adv-number {
  font-size: 48px;
  font-weight: 800;
  color: rgba(16, 81, 201, 0.1);
  margin-bottom: 20px;
}

.geo-adv-card h3 {
  font-size: 20px;
  font-weight: 700;
  color: #071534;
  margin-bottom: 16px;
}

.geo-adv-card p {
  font-size: 15px;
  line-height: 1.6;
  color: rgba(7, 21, 52, 0.6);
  margin-bottom: 24px;
}

.geo-adv-tag {
  display: inline-block;
  font-size: 12px;
  font-weight: 700;
  color: #1051c9;
  text-transform: uppercase;
  letter-spacing: 1px;
}

@media (max-width: 1199px) {
  .geo-adv-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 767px) {
  .geo-adv-grid {
    grid-template-columns: 1fr;
  }
}
</style>
