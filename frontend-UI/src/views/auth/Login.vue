<template>
  <div class="auth-wrapper">
    <div class="auth-backdrop"></div>
    <div class="auth-container">
      <div class="auth-card">
        <div class="auth-left">
          <div class="auth-brand">
            <span class="auth-brand-text">GEO Optimize System</span>
          </div>
          <h1 class="auth-title">欢迎回来</h1>
          <p class="auth-subtitle">登录您的账户，开始GEO优化之旅</p>

          <form class="auth-form" @submit.prevent="handleLogin">
            <div class="auth-field">
              <label class="auth-label">邮箱 / 用户名</label>
              <input
                v-model="form.username"
                type="text"
                class="auth-input"
                placeholder="请输入邮箱或用户名"
                required
              />
            </div>
            <div class="auth-field">
              <label class="auth-label">密码</label>
              <input
                v-model="form.password"
                type="password"
                class="auth-input"
                placeholder="请输入登录密码"
                required
              />
            </div>
            <div class="auth-extra">
              <label class="auth-checkbox">
                <input type="checkbox" v-model="form.remember" />
                <span class="auth-checkmark"></span>
                记住我
              </label>
              <a class="auth-link" href="#">忘记密码？</a>
            </div>
            <button type="submit" class="auth-btn" :disabled="loading">
              {{ loading ? '登录中...' : '登 录' }}
            </button>
          </form>

          <p class="auth-switch">
            还没有账户？<router-link to="/user/register" class="auth-switch-link">立即注册</router-link>
          </p>
        </div>

        <div class="auth-right">
          <div class="auth-visual">
            <div class="auth-visual-badge">AI GEO / 智能SEO</div>
            <div class="auth-visual-tags">
              <span class="auth-visual-tag">AI 内容创作</span>
              <span class="auth-visual-tag">自动化发布</span>
              <span class="auth-visual-tag">GEO 曝光</span>
            </div>
            <p class="auth-visual-desc">
              面向搜索引擎与豆包等AI工具，自动营销 · 搜索引擎高排名 · AI平台收录推荐
            </p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { useGeoStore } from '@/store/geo';

const router = useRouter();
const geoStore = useGeoStore();

const form = reactive({
  username: '',
  password: '',
  remember: false
});

const loading = ref(false);

const handleLogin = () => {
  loading.value = true;
  
  // 模拟API调用
  setTimeout(() => {
    loading.value = false;
    
    // 模拟生成token和用户信息（实际应该从后端API获取）
    const mockToken = 'mock_token_' + Date.now();
    const mockUser = {
      username: form.username,
      nickname: form.username,
      loginTime: new Date().toISOString()
    };
    
    // 保存认证状态到store和localStorage
    geoStore.login(mockUser, mockToken);
    
    ElMessage.success('登录成功，即将跳转');
    router.push('/system/workflow');
  }, 1500);
};
</script>

<style scoped>
.auth-wrapper {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #1051c9 0%, #37b4e7 50%, #5c3ce4 100%);
  font-family: 'Inter', 'HarmonyOS Sans', 'PingFang SC', 'Microsoft Yahei', sans-serif;
  position: relative;
  overflow: hidden;
}

.auth-backdrop {
  position: absolute;
  inset: 0;
  background: radial-gradient(ellipse at 20% 80%, rgba(55, 180, 231, 0.3) 0%, transparent 50%),
              radial-gradient(ellipse at 80% 20%, rgba(92, 60, 228, 0.25) 0%, transparent 50%);
  pointer-events: none;
}

.auth-container {
  position: relative;
  z-index: 1;
  width: 100%;
  max-width: 960px;
  padding: 24px;
}

.auth-card {
  display: grid;
  grid-template-columns: 1fr 1fr;
  background: #fff;
  border-radius: 32px;
  box-shadow: 0 40px 80px rgba(16, 81, 201, 0.3);
  overflow: hidden;
}

.auth-left {
  padding: 56px 48px;
}

.auth-brand {
  margin-bottom: 32px;
}

.auth-brand-text {
  display: inline-block;
  padding: 6px 16px;
  background: rgba(16, 81, 201, 0.08);
  color: #1051c9;
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
}

.auth-title {
  font-size: 32px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 8px;
}

.auth-subtitle {
  font-size: 16px;
  color: rgba(7, 21, 52, 0.55);
  margin-bottom: 40px;
}

.auth-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.auth-field {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.auth-label {
  font-size: 14px;
  font-weight: 600;
  color: #071534;
}

.auth-input {
  padding: 14px 18px;
  border: 1px solid rgba(16, 81, 201, 0.15);
  border-radius: 12px;
  font-size: 15px;
  color: #071534;
  background: #f8fbff;
  outline: none;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
  font-family: inherit;
}

.auth-input:focus {
  border-color: #1051c9;
  box-shadow: 0 0 0 3px rgba(16, 81, 201, 0.08);
}

.auth-input::placeholder {
  color: rgba(7, 21, 52, 0.3);
}

.auth-extra {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.auth-checkbox {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: rgba(7, 21, 52, 0.6);
  cursor: pointer;
}

.auth-checkbox input {
  display: none;
}

.auth-checkmark {
  width: 18px;
  height: 18px;
  border: 2px solid rgba(16, 81, 201, 0.3);
  border-radius: 6px;
  transition: all 0.2s ease;
}

.auth-checkbox input:checked + .auth-checkmark {
  background: #1051c9;
  border-color: #1051c9;
}

.auth-link {
  font-size: 14px;
  color: #1051c9;
  text-decoration: none;
  font-weight: 500;
}

.auth-link:hover {
  text-decoration: underline;
}

.auth-btn {
  padding: 14px 0;
  border: none;
  border-radius: 999px;
  background: linear-gradient(135deg, #1051c9, #37b4e7);
  color: #fff;
  font-size: 16px;
  font-weight: 700;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 8px 24px rgba(16, 81, 201, 0.25);
  font-family: inherit;
  letter-spacing: 4px;
}

.auth-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 12px 32px rgba(16, 81, 201, 0.35);
}

.auth-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
  transform: none;
}

.auth-switch {
  margin-top: 32px;
  text-align: center;
  font-size: 14px;
  color: rgba(7, 21, 52, 0.5);
}

.auth-switch-link {
  color: #1051c9;
  font-weight: 600;
  text-decoration: none;
}

.auth-switch-link:hover {
  text-decoration: underline;
}

.auth-right {
  background: linear-gradient(160deg, #1051c9 0%, #37b4e7 60%, #5c3ce4 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 56px 40px;
}

.auth-visual {
  text-align: center;
}

.auth-visual-badge {
  display: inline-block;
  padding: 8px 20px;
  background: rgba(255, 255, 255, 0.15);
  backdrop-filter: blur(8px);
  color: #fff;
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 24px;
}

.auth-visual-tags {
  display: flex;
  gap: 12px;
  justify-content: center;
  margin-bottom: 32px;
}

.auth-visual-tag {
  padding: 8px 16px;
  background: rgba(255, 255, 255, 0.12);
  border-radius: 999px;
  font-size: 13px;
  font-weight: 600;
  color: #e3f8f4;
  backdrop-filter: blur(8px);
  white-space: nowrap;
}

.auth-visual-desc {
  font-size: 16px;
  line-height: 1.8;
  color: rgba(227, 248, 244, 0.85);
  max-width: 280px;
}

@media (max-width: 767px) {
  .auth-card {
    grid-template-columns: 1fr;
  }
  .auth-right {
    display: none;
  }
  .auth-left {
    padding: 40px 32px;
  }
}
</style>
