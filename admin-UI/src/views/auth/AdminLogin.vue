<template>
  <div class="admin-login-wrapper">
    <div class="admin-login-backdrop"></div>
    <div class="admin-login-container">
      <div class="admin-login-card">
        <div class="admin-login-header">
          <span class="admin-login-pill">GEO 后台管理系统</span>
          <h1 class="admin-login-title">管理员登录</h1>
          <p class="admin-login-subtitle">GEO Optimize System · Administration</p>
        </div>
        <form class="admin-login-form" @submit.prevent="handleLogin">
          <div class="admin-login-field">
            <label class="admin-login-label">管理员账号</label>
            <div class="admin-login-input-group">
              <el-icon class="admin-login-input-icon"><User /></el-icon>
              <input
                v-model="form.username"
                type="text"
                class="admin-login-input"
                placeholder="请输入管理员账号"
                required
              />
            </div>
          </div>
          <div class="admin-login-field">
            <label class="admin-login-label">密码</label>
            <div class="admin-login-input-group">
              <el-icon class="admin-login-input-icon"><Lock /></el-icon>
              <input
                v-model="form.password"
                type="password"
                class="admin-login-input"
                placeholder="请输入密码"
                required
              />
            </div>
          </div>
          <div class="admin-login-extra">
            <label class="admin-login-checkbox">
              <input type="checkbox" v-model="form.remember" />
              <span class="admin-login-checkmark"></span>
              保持登录
            </label>
          </div>
          <button type="submit" class="admin-login-btn" :disabled="loading">
            {{ loading ? '验证中...' : '登 录' }}
          </button>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';

const router = useRouter();

const form = reactive({
  username: '',
  password: '',
  remember: false
});

const loading = ref(false);

const handleLogin = () => {
  loading.value = true;
  setTimeout(() => {
    loading.value = false;
    ElMessage.success('管理员登录成功');
    router.push('/dashboard');
  }, 1200);
};
</script>

<style scoped>
.admin-login-wrapper {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #1051c9 0%, #37b4e7 50%, #5c3ce4 100%);
  font-family: 'Inter', 'HarmonyOS Sans', 'PingFang SC', 'Microsoft Yahei', sans-serif;
  position: relative;
  overflow: hidden;
}

.admin-login-backdrop {
  position: absolute;
  inset: 0;
  background: radial-gradient(ellipse at 25% 75%, rgba(55, 180, 231, 0.35) 0%, transparent 50%),
              radial-gradient(ellipse at 75% 25%, rgba(92, 60, 228, 0.3) 0%, transparent 50%);
  pointer-events: none;
}

.admin-login-container {
  position: relative;
  z-index: 1;
  width: 100%;
  max-width: 460px;
  padding: 24px;
}

.admin-login-card {
  background: #fff;
  border-radius: 32px;
  padding: 56px 48px;
  box-shadow: 0 40px 80px rgba(16, 81, 201, 0.3);
}

.admin-login-header {
  text-align: center;
  margin-bottom: 40px;
}

.admin-login-pill {
  display: inline-block;
  padding: 6px 20px;
  background: rgba(16, 81, 201, 0.08);
  color: #1051c9;
  border-radius: 999px;
  font-size: 14px;
  font-weight: 600;
  margin-bottom: 20px;
}

.admin-login-title {
  font-size: 32px;
  font-weight: 800;
  color: #071534;
  margin-bottom: 8px;
}

.admin-login-subtitle {
  font-size: 14px;
  color: rgba(7, 21, 52, 0.45);
}

.admin-login-form {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.admin-login-field {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.admin-login-label {
  font-size: 14px;
  font-weight: 600;
  color: #071534;
}

.admin-login-input-group {
  position: relative;
  display: flex;
  align-items: center;
}

.admin-login-input-icon {
  position: absolute;
  left: 16px;
  color: rgba(16, 81, 201, 0.35);
  font-size: 18px;
  pointer-events: none;
}

.admin-login-input {
  width: 100%;
  padding: 14px 16px 14px 44px;
  border: 1px solid rgba(16, 81, 201, 0.15);
  border-radius: 12px;
  font-size: 15px;
  color: #071534;
  background: #f8fbff;
  outline: none;
  transition: border-color 0.2s ease, box-shadow 0.2s ease;
  font-family: inherit;
  box-sizing: border-box;
}

.admin-login-input:focus {
  border-color: #1051c9;
  box-shadow: 0 0 0 3px rgba(16, 81, 201, 0.08);
}

.admin-login-input::placeholder {
  color: rgba(7, 21, 52, 0.3);
}

.admin-login-extra {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.admin-login-checkbox {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: rgba(7, 21, 52, 0.6);
  cursor: pointer;
}

.admin-login-checkbox input {
  display: none;
}

.admin-login-checkmark {
  width: 18px;
  height: 18px;
  border: 2px solid rgba(16, 81, 201, 0.3);
  border-radius: 6px;
  transition: all 0.2s ease;
}

.admin-login-checkbox input:checked + .admin-login-checkmark {
  background: #1051c9;
  border-color: #1051c9;
}

.admin-login-btn {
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
  letter-spacing: 8px;
}

.admin-login-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 12px 32px rgba(16, 81, 201, 0.35);
}

.admin-login-btn:disabled {
  opacity: 0.7;
  cursor: not-allowed;
  transform: none;
}
</style>
