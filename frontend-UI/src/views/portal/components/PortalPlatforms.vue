<template>
  <section class="geo-platforms">
    <div class="geo-platforms-container">
      <div class="geo-platforms-header">
        <span class="geo-adv-pill">Multi-channel Coverage</span>
        <h3>同时优化 23 个平台 · 12 个自媒体 + 8 个 AI 平台 + 3 个 CMS 平台</h3>
        <p>覆盖国内主流自媒体平台，用 AI 能力驱动 DeepSeek、豆包、文心一言、通义千问、腾讯元宝等平台，加速全域曝光。</p>
      </div>
      
      <div class="geo-platforms-body">
        <div class="geo-platform-group">
          <div class="geo-platform-group-head">
            <h4>12 大自媒体平台</h4>
            <p>覆盖主流内容与社区分发渠道</p>
          </div>
          <div class="geo-platform-grid">
            <div v-for="p in socialPlatforms" :key="p.name" class="geo-platform-card">
              <div class="geo-platform-icon">
                <img :src="p.icon" :alt="p.name" />
              </div>
              <h4>{{ p.name }}</h4>
              <p>{{ p.desc }}</p>
            </div>
          </div>
        </div>

        <div class="geo-platform-group">
          <div class="geo-platform-group-head">
            <h4>8 个 AI 平台</h4>
            <p>覆盖主流 AI 搜索与内容入口</p>
          </div>
          <div class="geo-ai-grid">
            <div v-for="ai in aiPlatforms" :key="ai.name" class="geo-ai-card">
              <div class="geo-ai-icon">
                <img :src="ai.icon" :alt="ai.name" />
              </div>
              <div>
                <h4>{{ ai.name }}</h4>
                <p>{{ ai.desc }}</p>
              </div>
            </div>
          </div>
        </div>

        <div class="geo-platform-group">
          <div class="geo-platform-group-head">
            <h4>3 个 CMS 平台</h4>
            <span class="geo-platform-group-note">更多 CMS 平台正在开发中</span>
          </div>
          <div class="geo-cms-row">
            <div v-for="cms in cmsPlatforms" :key="cms.name" class="geo-cms-card">
              <div class="geo-cms-icon">
                <img :src="cms.icon" :alt="cms.name" />
              </div>
              <div>
                <h4>{{ cms.name }}</h4>
                <p>{{ cms.desc }}</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </section>
</template>

<script setup>
import wangyiIcon from '@/assets/icons/wangyi.png'
import souhuIcon from '@/assets/icons/souhu.png'
import baijiahaoIcon from '@/assets/icons/baijiahao.png'
import toutiaoIcon from '@/assets/icons/toutiao.png'
import qiehaoIcon from '@/assets/icons/qiehao.png'
import zhihuIcon from '@/assets/icons/zhihu.png'
import gongzhonghaoIcon from '@/assets/icons/gongzhonghao.png'
import xiaohongshuIcon from '@/assets/icons/xiaohongshu.png'
import douyinIcon from '@/assets/icons/douyin.png'
import bililiIcon from '@/assets/icons/bilili.png'
import csdnIcon from '@/assets/icons/csdn.png'
import jianshuIcon from '@/assets/icons/jianshu.png'

import deepseekIcon from '@/assets/icons/deepseek.png'
import doubaoIcon from '@/assets/icons/doubao.png'
import wenxinyiyanIcon from '@/assets/icons/wenxinyiyan.png'
import tongyiqianwenIcon from '@/assets/icons/tongyiqianwen.png'
import yuanbaoIcon from '@/assets/icons/yuanbao.png'
import kimiIcon from '@/assets/icons/kimi.png'
import zhipuIcon from '@/assets/icons/zhipu.png'
import namiIcon from '@/assets/icons/nami.png'

import pbootCMSIcon from '@/assets/icons/pbootCMS.png'
import eyoucmsIcon from '@/assets/icons/eyoucms.png'
import wordpressIcon from '@/assets/icons/wordpress.png'

const socialPlatforms = [
  { name: '网易号', desc: '网易旗下平台，包含PUSH、直播等多元权益', icon: wangyiIcon },
  { name: '搜狐号', desc: '搜狐三端联动，支持超链接与自主广告位', icon: souhuIcon },
  { name: '百家号', desc: '百度系平台，搜索 + 信息流双通道分发', icon: baijiahaoIcon },
  { name: '头条号', desc: '今日头条旗下，算法分发效率高', icon: toutiaoIcon },
  { name: '企鹅号', desc: '腾讯系流量池，联动微信、QQ 等多产品', icon: qiehaoIcon },
  { name: '知乎', desc: '问答核心，重专业度与知识沉淀', icon: zhihuIcon },
  { name: '公众号', desc: '微信生态私域阵地，沉淀自有用户', icon: gongzhonghaoIcon },
  { name: '小红书', desc: '生活方式"种草"平台，带动消费转化', icon: xiaohongshuIcon },
  { name: '抖音', desc: '全民短视频平台，算法驱动精准推送', icon: douyinIcon },
  { name: '哔哩哔哩', desc: 'B 站文字板块，聚焦年轻多元兴趣', icon: bililiIcon },
  { name: 'CSDN', desc: 'IT 技术垂直社区，覆盖程序员与技术爱好者', icon: csdnIcon },
  { name: '简书', desc: '轻量化创作社区，沉浸式写作体验', icon: jianshuIcon }
];

const aiPlatforms = [
  { name: 'DeepSeek', desc: '擅长推理与代码生成的开源大模型', icon: deepseekIcon },
  { name: '豆包', desc: '字节系助手，偏多场景对话与创作', icon: doubaoIcon },
  { name: '文心一言', desc: '百度大模型，中文与知识型问答强', icon: wenxinyiyanIcon },
  { name: '通义千问', desc: '阿里系模型，多模态与企业场景', icon: tongyiqianwenIcon },
  { name: '腾讯元宝', desc: '腾讯大模型，办公与知识检索', icon: yuanbaoIcon },
  { name: 'KIMI', desc: '长文本与工具调用能力突出', icon: kimiIcon },
  { name: '智谱清言', desc: 'GLM 系模型，中文理解与写作稳', icon: zhipuIcon },
  { name: '纳米AI', desc: '轻量高效的多场景 AI 助手', icon: namiIcon }
];

const cmsPlatforms = [
  { name: 'PbootCMS', desc: '轻量级企业站 CMS，部署快、模板灵活', icon: pbootCMSIcon },
  { name: 'EyouCms', desc: '国产 CMS 方案，适合企业展示与营销站', icon: eyoucmsIcon },
  { name: 'WordPress', desc: '全球主流开源 CMS，生态插件丰富', icon: wordpressIcon }
];
</script>

<style scoped>
.geo-platforms {
  padding: 100px 24px;
  background: #fff;
}

.geo-platforms-container {
  max-width: 1320px;
  margin: 0 auto;
}

.geo-platforms-header {
  text-align: center;
  margin-bottom: 60px;
}

.geo-platforms-header h3 {
  font-size: 32px;
  font-weight: 800;
  color: #071534;
  margin: 24px 0 16px;
}

.geo-platforms-header p {
  font-size: 18px;
  color: rgba(7, 21, 52, 0.6);
}

.geo-platform-group {
  margin-bottom: 60px;
}

.geo-platform-group-head {
  display: flex;
  align-items: baseline;
  gap: 16px;
  margin-bottom: 32px;
  border-bottom: 1px solid rgba(16, 81, 201, 0.1);
  padding-bottom: 16px;
}

.geo-platform-group-head h4 {
  font-size: 20px;
  font-weight: 700;
  color: #1051c9;
}

.geo-platform-group-head p,
.geo-platform-group-note {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.5);
}

.geo-platform-grid {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 20px;
}

.geo-platform-card {
  padding: 24px;
  background: #f8fbff;
  border-radius: 20px;
  text-align: center;
  transition: all 0.3s ease;
}

.geo-platform-card:hover {
  background: #fff;
  box-shadow: 0 15px 30px rgba(16, 81, 201, 0.1);
  transform: translateY(-5px);
}

.geo-platform-icon img {
  width: 48px;
  height: 48px;
  margin-bottom: 16px;
}

.geo-platform-card h4 {
  font-size: 16px;
  font-weight: 700;
  margin-bottom: 8px;
}

.geo-platform-card p {
  font-size: 12px;
  color: rgba(7, 21, 52, 0.5);
  line-height: 1.4;
}

.geo-ai-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.geo-ai-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
  background: #f8fbff;
  border-radius: 20px;
}

.geo-ai-icon img {
  width: 40px;
  height: 40px;
}

.geo-ai-card h4 {
  font-size: 16px;
  font-weight: 700;
  margin-bottom: 4px;
}

.geo-ai-card p {
  font-size: 12px;
  color: rgba(7, 21, 52, 0.5);
}

.geo-cms-row {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
}

.geo-cms-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 24px;
  background: #f8fbff;
  border-radius: 20px;
}

.geo-cms-icon img {
  width: 40px;
  height: 40px;
}

.geo-cms-card h4 {
  font-size: 16px;
  font-weight: 700;
}

.geo-cms-card p {
  font-size: 12px;
  color: rgba(7, 21, 52, 0.5);
}

@media (max-width: 1199px) {
  .geo-platform-grid { grid-template-columns: repeat(4, 1fr); }
  .geo-ai-grid { grid-template-columns: repeat(2, 1fr); }
}

@media (max-width: 767px) {
  .geo-platform-grid { grid-template-columns: repeat(2, 1fr); }
  .geo-ai-grid { grid-template-columns: 1fr; }
  .geo-cms-row { grid-template-columns: 1fr; }
}
</style>
