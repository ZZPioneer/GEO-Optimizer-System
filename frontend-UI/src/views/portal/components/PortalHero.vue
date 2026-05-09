<template>
  <main class="geo-hero-section geo-scroll-section" id="section-home" data-geo-section="section-home">
    <div class="geo-hero-container">
      <div class="geo-hero-grid">
        <div class="geo-hero-left">
          <div class="geo-left-main">
            <span class="geo-pill">AI GEO / 智能SEO</span>
            <h1 class="geo-title">
              面向<span class="geo-title-highlight">搜索引擎</span> 与
              <span class="geo-title-highlight">豆包等AI工具</span>
            </h1>
            <p class="geo-lead">
              自动营销 · 搜索引擎高排名 · AI平台收录推荐 · 全网营销曝光，Creation Publishing and AI SEO/GEO 带来全流程智能化。
            </p>
            <ul class="geo-feature-list">
              <li v-for="(feature, index) in features" :key="index" class="geo-feature-item">
                <div class="geo-feature-icon">
                  <component :is="feature.icon" class="geo-feature-symbol" />
                </div>
                <div class="geo-feature-text">
                  <strong><span class="geo-highlight-text">{{ feature.title }}</span></strong>
                  <span>{{ feature.desc }}</span>
                </div>
              </li>
            </ul>
          </div>
        </div>
        <div class="geo-hero-visual">
          <div class="geo-spot-stack">
            <div v-for="(card, index) in visualCards" :key="index" class="geo-mini-card">
              <div class="geo-mini-illustration">
                <img :src="card.img" :alt="card.title" />
              </div>
              <p class="geo-mini-title">{{ card.title }}</p>
            </div>
          </div>
          <div class="geo-floating-notes">
            <span class="geo-floating-note">AI Training</span>
            <span class="geo-floating-note">自动发布矩阵</span>
            <span class="geo-floating-note">AI GEO曝光</span>
          </div>
          <div class="geo-cta-section">
            <div class="geo-cta-row">
              <a class="geo-btn geo-btn-primary" href="/user/" target="_blank" rel="noopener">注册免费试用</a>
              <a class="geo-btn geo-btn-ghost" href="/user/" target="_blank" rel="noopener">点击咨询我们</a>
            </div>
            <p class="geo-mini-note">AI GEO / 智能SEO · Creation Publishing and AI GEO</p>
          </div>
        </div>
      </div>
    </div>
  </main>
</template>

<script setup>
import { markRaw } from 'vue';
import c1 from '@/assets/images/c1_creation.svg';
import c2 from '@/assets/images/c2_pub.svg';
import c3 from '@/assets/images/c3_data.svg';
const features = [
  {
    title: '创作',
    desc: 'SEO/GEO高质量文章创作、各类文章智能创作、SERPs分析。',
    icon: 'EditPen'
  },
  {
    title: '网站发布',
    desc: '自动发到WordPress、Dede、迅睿CMS等十几个网站后台。',
    icon: 'Monitor'
  },
  {
    title: '媒体发布',
    desc: '自动发到抖音、百家号、搜狐号、知乎、网易等主流自媒体平台。',
    icon: 'Share'
  },
  {
    title: '收录',
    desc: '豆包、Kimi、元宝、DeepSeek等AI工具一起收录创作内容。',
    icon: 'Check'
  },
  {
    title: '索引',
    desc: '自动提交新内容到Google和百度，极速索引收录。',
    icon: 'Search'
  },
  {
    title: '效果',
    desc: '全网曝光，SEO/GEO效果显著，豆包等AI推荐你的产品。',
    icon: 'TrendCharts'
  }
];

const visualCards = [
  { title: '智能创作机器', img: c1 },
  { title: '自动发布矩阵', img: c2 },
  { title: 'AI GEO & SEO成效', img: c3 }
];
</script>

<style scoped>
.geo-hero-section {
  position: relative;
  padding: 80px 24px;
  background: radial-gradient(circle at top, rgba(16, 81, 201, 0.08), transparent 55%), #f8fbff;
  overflow: hidden;
}

.geo-hero-container {
  position: relative;
  z-index: 1;
  max-width: 1320px;
  margin: 0 auto;
}

.geo-hero-grid {
  display: grid;
  grid-template-columns: minmax(0, 1.2fr) minmax(0, 0.8fr);
  gap: 48px;
  align-items: center;
}

.geo-pill {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 6px 16px;
  border-radius: 999px;
  font-size: 18px;
  font-weight: 600;
  color: #1051c9;
  background: rgba(16, 81, 201, 0.12);
  letter-spacing: 0.04em;
}

.geo-title {
  font-size: clamp(32px, 3.5vw, 52px);
  line-height: 1.1;
  color: #071534;
  margin: 24px 0 18px;
  font-weight: 800;
}

.geo-title-highlight {
  color: #1051c9;
  position: relative;
  z-index: 1;
}

.geo-title-highlight::after {
  content: '';
  position: absolute;
  inset: auto 0 4px 0;
  height: 12px;
  background: rgba(16, 81, 201, 0.12);
  border-radius: 999px;
  z-index: -1;
}

.geo-lead {
  font-size: 18px;
  line-height: 1.7;
  color: rgba(7, 21, 52, 0.78);
  margin-bottom: 40px;
}

.geo-feature-list {
  list-style: none;
  padding: 0;
  margin: 0 0 40px;
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.geo-feature-item {
  display: flex;
  gap: 16px;
  padding: 16px;
  border-radius: 16px;
  background: #fff;
  border: 1px solid rgba(16, 81, 201, 0.08);
  box-shadow: 0 4px 20px rgba(16, 81, 201, 0.05);
}

.geo-feature-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  background: linear-gradient(135deg, #37b4e7, #5c3ce4);
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  flex-shrink: 0;
}

.geo-feature-symbol {
  width: 24px;
  height: 24px;
}

.geo-feature-text {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.geo-feature-text strong {
  font-size: 16px;
  color: #071534;
}

.geo-feature-text span {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.6);
  line-height: 1.4;
}

.geo-cta-row {
  display: flex;
  gap: 16px;
  margin-bottom: 12px;
}

.geo-btn {
  padding: 12px 32px;
  border-radius: 999px;
  font-weight: 600;
  text-decoration: none;
  transition: all 0.3s ease;
}

.geo-btn-primary {
  background: #1051c9;
  color: #fff;
  box-shadow: 0 8px 20px rgba(16, 81, 201, 0.2);
}

.geo-btn-primary:hover {
  background: #0d44a8;
  transform: translateY(-2px);
  box-shadow: 0 12px 24px rgba(16, 81, 201, 0.3);
}

.geo-btn-ghost {
  background: transparent;
  color: #1051c9;
  border: 1px solid #1051c9;
}

.geo-btn-ghost:hover {
  background: rgba(16, 81, 201, 0.05);
  transform: translateY(-2px);
}

.geo-mini-note {
  font-size: 12px;
  color: rgba(7, 21, 52, 0.5);
}

.geo-hero-visual {
  position: relative;
}

.geo-spot-stack {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.geo-mini-card {
  background: #fff;
  padding: 24px;
  border-radius: 24px;
  box-shadow: 0 20px 40px rgba(16, 81, 201, 0.1);
  text-align: center;
}

.geo-mini-illustration img {
  width: 100%;
  height: auto;
  margin-bottom: 16px;
}

.geo-mini-title {
  font-weight: 700;
  color: #071534;
}

.geo-floating-notes {
  display: flex;
  gap: 12px;
  margin-top: 20px;
  justify-content: flex-start;
}

.geo-floating-note {
  background: #e3f8f4;
  color: #1051c9;
  padding: 8px 16px;
  border-radius: 999px;
  font-size: 13px;
  font-weight: 600;
  box-shadow: 0 4px 12px rgba(16, 81, 201, 0.1);
  white-space: nowrap;
}

.geo-cta-section {
  margin-top: 30px;
  text-align: center;
}

@media (max-width: 991px) {
  .geo-hero-grid {
    grid-template-columns: 1fr;
    text-align: center;
  }
  .geo-feature-list {
    text-align: left;
  }
  .geo-cta-row {
    justify-content: center;
  }
  .geo-hero-visual {
    margin-top: 40px;
  }
}
</style>
