<template>
  <section class="geo-distill geo-scroll-section" id="section-distillation" data-geo-section="section-distillation">
    <div class="geo-distill-container">
      <div class="geo-distill-content">
        <span class="geo-distill-pill">DISTILLED WORDS · AI蒸馏</span>
        <h2 class="geo-distill-title">AI蒸馏 · 热门搜索语料自动蒸馏</h2>
        <p class="geo-distill-desc">
          <span class="geo-highlight-key">AI大模型</span> 实时锁定用户热门搜索词，一键拓词并推送到创作/发布流程，同时
          <span class="geo-highlight-key">自动查收录</span>，让团队专注内容而非机械拓词。
        </p>
        <div class="geo-distill-panel">
          <strong>核心能力：</strong>
          <span class="geo-highlight-key">自动拓词</span> · 
          <span class="geo-highlight-key">一键同步</span> · 
          <span class="geo-highlight-key">实时收录</span>，无需人工介入。
        </div>
        <a class="geo-distill-cta" href="/user/" target="_blank" rel="noopener">体验AI蒸馏</a>
      </div>
      <div class="geo-distill-figure">
        <img src="F:\geo-optimize-system\frontend-UI\src\assets\images\c4_zl.png" alt="AI蒸馏词示意图">
      </div>
    </div>
  </section>
</template>

<style scoped>
.geo-distill {
  padding: 100px 24px;
  background: #fff;
}

.geo-distill-container {
  max-width: 1320px;
  margin: 0 auto;
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 80px;
  align-items: center;
}

.geo-distill-pill {
  display: inline-block;
  padding: 6px 16px;
  background: rgba(16, 81, 201, 0.08);
  color: #1051c9;
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 24px;
}

.geo-distill-title {
  font-size: 36px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 24px;
}

.geo-distill-desc {
  font-size: 18px;
  line-height: 1.8;
  color: rgba(7, 21, 52, 0.7);
  margin-bottom: 32px;
}

.geo-highlight-key {
  color: #1051c9;
  font-weight: 700;
}

.geo-distill-panel {
  padding: 24px;
  background: #f8fbff;
  border-radius: 16px;
  border: 1px solid rgba(16, 81, 201, 0.1);
  margin-bottom: 40px;
}

.geo-distill-cta {
  display: inline-block;
  padding: 14px 40px;
  background: #1051c9;
  color: #fff;
  border-radius: 999px;
  text-decoration: none;
  font-weight: 600;
  transition: all 0.3s ease;
}

.geo-distill-cta:hover {
  background: #0d44a8;
  transform: translateY(-2px);
  box-shadow: 0 10px 20px rgba(16, 81, 201, 0.2);
}

.geo-distill-figure img {
  width: 100%;
  height: auto;
  border-radius: 24px;
  box-shadow: 0 30px 60px rgba(16, 81, 201, 0.15);
}

@media (max-width: 991px) {
  .geo-distill-container {
    grid-template-columns: 1fr;
    text-align: center;
  }
}
</style>
