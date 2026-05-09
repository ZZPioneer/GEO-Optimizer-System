<template>
  <section class="geo-faq geo-scroll-section" id="section-faq" data-geo-section="section-faq">
    <div class="geo-faq-container">
      <div class="geo-faq-header">
        <span class="geo-faq-pill">FAQ · 常见问题</span>
        <h2 class="geo-faq-title">用户使用过程中最关心的问题</h2>
        <p class="geo-faq-desc">
          结合用户在部署 GEO/智能 SEO 方案时的共性疑问，我们整理了最常咨询的问题，帮助团队更快落地。
        </p>
      </div>
      <div class="geo-faq-grid">
        <div v-for="(faq, index) in faqs" :key="index" class="geo-faq-item">
          <h3 class="geo-faq-q">{{ faq.q }}</h3>
          <div class="geo-faq-a" v-html="faq.a"></div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
const faqs = [
  {
    q: 'Q1：什么是 GEO？',
    a: 'A：GEO（Growth Engine Optimization）是一套结合 AI 内容生产、全渠道分发与搜索引擎智能收录的增长系统。它以蒸馏词、批量创作、自动发布、收录回传为核心流程，帮助品牌建立跨站点、跨平台的内容资产矩阵，从而持续获取长尾流量与 AI 搜索推荐。'
  },
  {
    q: 'Q2：为什么要做 GEO 优化？',
    a: 'A：相比单一 SEO，GEO 可以在短时间内覆盖更多长尾词与垂直平台，配合 AI 搜索（豆包、Kimi 等）带来的新流量入口，让品牌在各大 SERP 和 AI 回答中出现率更高。同时，自动化流程减少人工操作成本，能快速看见收录、排名与转化数据。'
  },
  {
    q: 'Q3：能挂手机号和官网吗？',
    a: '1. 手机是不保证的，需要用特殊的手段去做优化，成本对应也高一些；<br>2. 官网的这种概率比较低，一般只有 5% 左右的词会收录官网或 B2B 商铺，大部分情况是不允许带的，外链容易涉及平台风险。'
  },
  {
    q: 'Q4：我们终端需要操作的部分有哪些？',
    a: '1. 提供提词跟开户资料；<br>2. 注册自媒体账号，并授权进系统；<br>3. 挂载 EXE 本地客户端自动发布自媒体。'
  },
  {
    q: 'Q5：有没有建议不做的行业？',
    a: 'A：民营医疗、金融、游戏、彩票、非自有品牌且无授权卖他人品牌，K12 教育、违法犯罪、黑五类、灰产等违反广告法的上述行业建议不做，成本比普通词高且有风险。'
  },
  {
    q: 'Q6：如何打开独立的报表？',
    a: 'A：在控制台内点击“查看报表”。'
  }
];
</script>

<style scoped>
.geo-faq {
  padding: 100px 24px;
  background: #f8fbff;
}

.geo-faq-container {
  max-width: 1320px;
  margin: 0 auto;
}

.geo-faq-header {
  text-align: center;
  max-width: 800px;
  margin: 0 auto 60px;
}

.geo-faq-pill {
  display: inline-block;
  padding: 6px 16px;
  background: rgba(16, 81, 201, 0.08);
  color: #1051c9;
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 24px;
}

.geo-faq-title {
  font-size: 36px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 24px;
}

.geo-faq-desc {
  font-size: 18px;
  line-height: 1.8;
  color: rgba(7, 21, 52, 0.7);
}

.geo-faq-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 30px;
}

.geo-faq-item {
  padding: 32px;
  background: #fff;
  border-radius: 24px;
  border: 1px solid rgba(16, 81, 201, 0.08);
  box-shadow: 0 10px 30px rgba(16, 81, 201, 0.05);
}

.geo-faq-q {
  font-size: 18px;
  font-weight: 700;
  color: #1051c9;
  margin-bottom: 16px;
}

.geo-faq-a {
  font-size: 15px;
  line-height: 1.8;
  color: rgba(7, 21, 52, 0.6);
}

@media (max-width: 991px) {
  .geo-faq-grid {
    grid-template-columns: 1fr;
  }
}
</style>
