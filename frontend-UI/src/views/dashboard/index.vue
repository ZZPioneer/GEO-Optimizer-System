<template>
  <div class="dashboard-page">
    <div class="dashboard-hero">
      <div class="container">
        <h1 class="hero-title">GEO Optimize System</h1>
        <p class="hero-subtitle">AI 驱动的生成式引擎优化平台 —— 让大模型爱上你的品牌</p>
        <div class="hero-actions">
          <el-button type="primary" size="large" round @click="$router.push('/system/workflow')">
            <el-icon><CaretRight /></el-icon> 开始优化工作流
          </el-button>
          <el-button size="large" round @click="$router.push('/')">
            <el-icon><HomeFilled /></el-icon> 浏览官方门户
          </el-button>
        </div>
      </div>
    </div>

    <div class="features-section">
      <div class="container">
        <h2 class="section-title">核心功能</h2>
        <p class="section-desc">一站式 GEO 优化全链路，从场景分析到内容发布</p>
        <el-row :gutter="24" class="features-grid">
          <el-col :span="8" v-for="feature in features" :key="feature.title">
            <div class="feature-card" @click="$router.push(feature.path)">
              <div class="feature-icon">
                <el-icon size="28"><component :is="feature.icon" /></el-icon>
              </div>
              <h3 class="feature-name">{{ feature.title }}</h3>
              <p class="feature-desc">{{ feature.desc }}</p>
              <span class="feature-link">立即使用 <el-icon><Right /></el-icon></span>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>

    <section class="final-cta">
      <div class="container">
        <h2 class="cta-title">Ready to Own the <br/> AI Answer Box?</h2>
        <p class="cta-desc">Join 500+ forward-thinking brands dominating the generative era.</p>
        <div class="cta-btns">
          <button class="main-cta-btn" @click="$router.push('/system/workflow')">
            Get Started Now
          </button>
          <button class="sub-cta-btn">Book a Demo</button>
        </div>
      </div>
    </section>

    <footer class="landing-footer">
      <div class="container">
        <div class="footer-grid">
          <div class="footer-brand-col">
            <div class="footer-logo">
              GEO. <span class="alpha-tag">ALPHA REV</span>
            </div>
            <p class="footer-manifesto">
              "Stop writing for algorithms that don't care. Optimize for agents while keeping it 100% main character energy."
            </p>
            <div class="social-links">
              <a v-for="s in ['TW', 'IG', 'DC', 'LI']" :key="s" href="#" class="social-link">{{ s }}</a>
            </div>
          </div>

          <div class="footer-nav">
            <div class="nav-group">
              <div class="group-title">Product / Systems</div>
              <ul class="nav-list">
                <li><a href="#">Pricing</a></li>
                <li><a href="#">Integrations</a></li>
                <li><a href="#">API Docs</a></li>
                <li><a href="#">Beta Access</a></li>
              </ul>
            </div>

            <div class="nav-group">
              <div class="group-title">Corp / Manifesto</div>
              <ul class="nav-list">
                <li><a href="#">About Us</a></li>
                <li><a href="#">Insights</a></li>
                <li><a href="#">Privacy</a></li>
                <li><a href="#">Terms</a></li>
              </ul>
            </div>
          </div>
        </div>

        <div class="footer-bottom">
          <div class="copyright">&copy; MMXXVI GEO ENGINE SYSTEMS_LABS</div>
          <div class="status-box">
            <span>ICP 2022061299-6</span>
            <span class="system-status">
              <i class="status-dot" /> SYSTEM_LIVE
            </span>
          </div>
        </div>
      </div>

      <div class="banana-bg">🍌</div>
    </footer>
  </div>
</template>

<script setup>
const features = [
  { title: '优化工作流', desc: '一站式全链路优化，从信息录入到结果交付', icon: 'Connection', path: '/system/workflow' },
  { title: '场景意图分析', desc: 'AI 自动生成消费者高频场景问题', icon: 'ChatLineRound', path: '/system/scenario' },
  { title: 'AI 饲料生成', desc: '基于 EEA-P 原则智能生成结构化文章', icon: 'Sugar', path: '/system/content-feed' },
  { title: '内容智能优化', desc: '对原始内容进行 GEO 语义增强重构', icon: 'Edit', path: '/system/content-optimize' },
  { title: '引擎模拟测评', desc: '多模型仿真评估优化前后差异', icon: 'Checked', path: '/system/engine-eval' },
  { title: '批量任务管理', desc: '批量导入导出，一键完成优化', icon: 'Files', path: '/system/batch-task' },
];
</script>

<style scoped>
.dashboard-page {
  min-height: 100vh;
  background: #f8fbff;
  margin: -24px;
  font-family: 'Inter', 'HarmonyOS Sans', 'PingFang SC', 'Microsoft YaHei', sans-serif;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 40px;
}

.dashboard-hero {
  padding: 80px 0 60px;
  text-align: center;
  background: radial-gradient(circle at top, rgba(16, 81, 201, 0.08), transparent 55%), #fff;
  border-bottom: 1px solid rgba(16, 81, 201, 0.06);
}

.hero-title {
  font-size: 36px;
  font-weight: 800;
  color: #071534;
  margin: 0 0 12px;
  letter-spacing: -0.02em;
}

.hero-subtitle {
  font-size: 18px;
  color: rgba(7, 21, 52, 0.55);
  margin: 0 0 32px;
  line-height: 1.6;
}

.hero-actions {
  display: flex;
  justify-content: center;
  gap: 16px;
}

.features-section {
  padding: 64px 0 80px;
}

.section-title {
  font-size: 28px;
  font-weight: 700;
  color: #071534;
  text-align: center;
  margin: 0 0 8px;
}

.section-desc {
  font-size: 15px;
  color: rgba(7, 21, 52, 0.5);
  text-align: center;
  margin: 0 0 40px;
}

.features-grid {
  margin: 0;
}

.feature-card {
  background: #fff;
  border-radius: 20px;
  padding: 32px 24px;
  margin-bottom: 24px;
  border: 1px solid rgba(16, 81, 201, 0.06);
  box-shadow: 0 4px 24px rgba(16, 81, 201, 0.04);
  transition: all 0.3s ease;
  cursor: pointer;
}

.feature-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 12px 32px rgba(16, 81, 201, 0.12);
  border-color: rgba(16, 81, 201, 0.15);
}

.feature-icon {
  width: 56px;
  height: 56px;
  border-radius: 16px;
  background: linear-gradient(135deg, #37b4e7, #5c3ce4);
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  margin-bottom: 20px;
}

.feature-name {
  font-size: 18px;
  font-weight: 700;
  color: #071534;
  margin: 0 0 8px;
}

.feature-desc {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.55);
  margin: 0 0 16px;
  line-height: 1.5;
}

.feature-link {
  font-size: 14px;
  font-weight: 600;
  color: #1051c9;
  display: flex;
  align-items: center;
  gap: 4px;
  transition: gap 0.2s ease;
}

.feature-card:hover .feature-link {
  gap: 8px;
}

.final-cta {
  padding: 80px 0;
  text-align: center;
  background: linear-gradient(180deg, #fff 0%, #f8fbff 100%);
  border-top: 1px solid rgba(16, 81, 201, 0.06);
}

.cta-title {
  font-size: clamp(32px, 4vw, 48px);
  font-weight: 800;
  color: #071534;
  margin: 0 0 16px;
  line-height: 1.15;
  letter-spacing: -0.03em;
}

.cta-desc {
  font-size: 18px;
  color: rgba(7, 21, 52, 0.5);
  margin: 0 0 36px;
}

.cta-btns {
  display: flex;
  justify-content: center;
  gap: 16px;
}

.main-cta-btn {
  padding: 14px 40px;
  border-radius: 999px;
  background: #1051c9;
  color: #fff;
  font-size: 16px;
  font-weight: 700;
  border: none;
  cursor: pointer;
  font-family: inherit;
  transition: all 0.3s ease;
  box-shadow: 0 8px 24px rgba(16, 81, 201, 0.25);
}

.main-cta-btn:hover {
  background: #0d44a8;
  transform: translateY(-2px);
  box-shadow: 0 12px 32px rgba(16, 81, 201, 0.35);
}

.sub-cta-btn {
  padding: 14px 40px;
  border-radius: 999px;
  background: transparent;
  color: #1051c9;
  font-size: 16px;
  font-weight: 700;
  border: 1px solid rgba(16, 81, 201, 0.25);
  cursor: pointer;
  font-family: inherit;
  transition: all 0.3s ease;
}

.sub-cta-btn:hover {
  background: rgba(16, 81, 201, 0.05);
  transform: translateY(-2px);
}

.landing-footer {
  background: #fff;
  border-top: 1px solid rgba(16, 81, 201, 0.08);
  padding: 64px 0 40px;
  position: relative;
  overflow: hidden;
}

.footer-grid {
  display: grid;
  grid-template-columns: 1.2fr 0.8fr;
  gap: 60px;
  margin-bottom: 48px;
}

.footer-logo {
  font-size: 24px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 16px;
  letter-spacing: -0.02em;
}

.alpha-tag {
  font-size: 12px;
  color: #1051c9;
  background: rgba(16, 81, 201, 0.08);
  padding: 2px 8px;
  border-radius: 999px;
  margin-left: 8px;
  letter-spacing: 0.08em;
}

.footer-manifesto {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.5);
  line-height: 1.7;
  margin: 0 0 20px;
  max-width: 400px;
}

.social-links {
  display: flex;
  gap: 12px;
}

.social-link {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  border: 1px solid rgba(16, 81, 201, 0.15);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 11px;
  font-weight: 700;
  color: #1051c9;
  text-decoration: none;
  transition: all 0.2s ease;
}

.social-link:hover {
  background: #1051c9;
  color: #fff;
  border-color: #1051c9;
}

.footer-nav {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 40px;
}

.group-title {
  font-size: 12px;
  font-weight: 700;
  color: rgba(7, 21, 52, 0.35);
  text-transform: uppercase;
  letter-spacing: 0.08em;
  margin-bottom: 16px;
}

.nav-list {
  list-style: none;
  padding: 0;
  margin: 0;
}

.nav-list li {
  margin-bottom: 10px;
}

.nav-list a {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.6);
  text-decoration: none;
  transition: color 0.2s ease;
}

.nav-list a:hover {
  color: #1051c9;
}

.footer-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 28px;
  border-top: 1px solid rgba(16, 81, 201, 0.06);
}

.copyright {
  font-size: 13px;
  color: rgba(7, 21, 52, 0.4);
}

.status-box {
  display: flex;
  align-items: center;
  gap: 20px;
  font-size: 13px;
  color: rgba(7, 21, 52, 0.4);
}

.system-status {
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 600;
  color: #67C23A;
}

.status-dot {
  display: inline-block;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #67C23A;
  animation: pulse 2s infinite;
}

@keyframes pulse {
  0%, 100% { opacity: 1; }
  50% { opacity: 0.4; }
}

.banana-bg {
  position: absolute;
  right: -20px;
  bottom: -20px;
  font-size: 120px;
  opacity: 0.06;
  pointer-events: none;
  transform: rotate(15deg);
}
</style>
