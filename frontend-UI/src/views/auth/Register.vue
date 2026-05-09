<template>
  <div class="auth-wrapper">
    <div class="auth-backdrop"></div>
    <div class="auth-container">
      <div class="auth-card">
        <div class="auth-left">
          <div class="auth-brand">
            <span class="auth-brand-text">GEO Optimize System</span>
          </div>
          <h1 class="auth-title">创建账户</h1>
          <p class="auth-subtitle">注册即享 7 天免费试用，开启 AI GEO 之旅</p>

          <form class="auth-form" @submit.prevent="handleRegister">
            <div class="auth-field-row">
              <div class="auth-field auth-field-half">
                <label class="auth-label">用户名</label>
                <input
                  v-model="form.username"
                  type="text"
                  class="auth-input"
                  placeholder="请输入用户名"
                  required
                />
              </div>
              <div class="auth-field auth-field-half">
                <label class="auth-label">邮箱</label>
                <input
                  v-model="form.email"
                  type="email"
                  class="auth-input"
                  placeholder="请输入邮箱地址"
                  required
                />
              </div>
            </div>
            <div class="auth-field">
              <label class="auth-label">公司 / 团队名称</label>
              <input
                v-model="form.company"
                type="text"
                class="auth-input"
                placeholder="请输入公司或团队名称（选填）"
              />
            </div>
            <div class="auth-field">
              <label class="auth-label">密码</label>
              <input
                v-model="form.password"
                type="password"
                class="auth-input"
                placeholder="请设置登录密码（至少6位）"
                required
              />
            </div>
            <div class="auth-field">
              <label class="auth-label">确认密码</label>
              <input
                v-model="form.confirmPassword"
                type="password"
                class="auth-input"
                placeholder="请再次输入密码"
                required
              />
            </div>
            <div class="auth-extra">
              <label class="auth-checkbox">
                <input type="checkbox" v-model="form.agree" required />
                <span class="auth-checkmark"></span>
                我已阅读并同意 <a class="auth-link" href="#">服务条款</a> 和 <a class="auth-link" href="#">隐私政策</a>
              </label>
            </div>
            <button type="submit" class="auth-btn" :disabled="loading">
              {{ loading ? '注册中...' : '注 册' }}
            </button>
          </form>

          <p class="auth-switch">
            已有账户？<router-link to="/user/login" class="auth-switch-link">立即登录</router-link>
          </p>
        </div>

        <div class="auth-right">
          <div class="auth-visual">
            <div class="auth-visual-badge">7 天免费试用</div>
            <div class="auth-visual-features">
              <div v-for="item in features" :key="item.title" class="auth-visual-feature">
                <div class="auth-feature-icon">
                  <span class="auth-feature-dot"></span>
                </div>
                <div class="auth-feature-body">
                  <strong>{{ item.title }}</strong>
                  <span>{{ item.desc }}</span>
                </div>
              </div>
            </div>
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
  email: '',
  company: '',
  password: '',
  confirmPassword: '',
  agree: false
});

const loading = ref(false);

const features = [
  { title: 'AI 智能创作', desc: '批量生产 SEO/GEO 高质量文章' },
  { title: '全平台发布', desc: '一键分发至十余种主流平台' },
  { title: 'AI 蒸馏优化', desc: '深度适配大模型语义召回逻辑' }
];

const handleRegister = () => {
  if (form.password !== form.confirmPassword) {
    ElMessage.error('两次输入的密码不一致');
    return;
  }
  
  if (!form.agree) {
    ElMessage.warning('请阅读并同意用户协议和隐私政策');
    return;
  }
  
  loading.value = true;
  setTimeout(() => {
    loading.value = false;
    
    // 模拟生成token和用户信息
    const mockToken = 'mock_token_' + Date.now();
    const mockUser = {
      username: form.username,
      email: form.email,
      company: form.company,
      loginTime: new Date().toISOString()
    };
    
    // 保存认证状态
    geoStore.login(mockUser, mockToken);
    
    ElMessage.success('注册成功，即将跳转');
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
  padding: 48px 48px;
}

.auth-brand {
  margin-bottom: 28px;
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
  font-size: 30px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 8px;
}

.auth-subtitle {
  font-size: 15px;
  color: rgba(7, 21, 52, 0.55);
  margin-bottom: 32px;
}

.auth-form {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.auth-field-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.auth-field {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.auth-label {
  font-size: 13px;
  font-weight: 600;
  color: #071534;
}

.auth-input {
  padding: 12px 16px;
  border: 1px solid rgba(16, 81, 201, 0.15);
  border-radius: 10px;
  font-size: 14px;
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
  align-items: flex-start;
  gap: 8px;
  font-size: 13px;
  color: rgba(7, 21, 52, 0.6);
  cursor: pointer;
  line-height: 1.6;
}

.auth-checkbox input {
  display: none;
}

.auth-checkmark {
  width: 18px;
  height: 18px;
  border: 2px solid rgba(16, 81, 201, 0.3);
  border-radius: 6px;
  flex-shrink: 0;
  margin-top: 2px;
  transition: all 0.2s ease;
}

.auth-checkbox input:checked + .auth-checkmark {
  background: #1051c9;
  border-color: #1051c9;
}

.auth-link {
  font-size: 13px;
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
  margin-top: 8px;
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
  margin-top: 28px;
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
  padding: 48px 36px;
}

.auth-visual {
  width: 100%;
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
  margin-bottom: 40px;
}

.auth-visual-features {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.auth-visual-feature {
  display: flex;
  gap: 16px;
  padding: 20px;
  background: rgba(255, 255, 255, 0.08);
  border-radius: 16px;
  backdrop-filter: blur(8px);
}

.auth-feature-icon {
  width: 40px;
  height: 40px;
  border-radius: 10px;
  background: rgba(255, 255, 255, 0.15);
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.auth-feature-dot {
  width: 8px;
  height: 8px;
  background: #e3f8f4;
  border-radius: 50%;
}

.auth-feature-body {
  display: flex;
  flex-direction: column;
  gap: 4px;
  text-align: left;
}

.auth-feature-body strong {
  font-size: 16px;
  color: #fff;
}

.auth-feature-body span {
  font-size: 13px;
  color: rgba(227, 248, 244, 0.7);
  line-height: 1.5;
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
  .auth-field-row {
    grid-template-columns: 1fr;
  }
}
</style>
