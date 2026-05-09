<template>
  <header class="geo-header">
    <nav class="geo-nav" aria-label="Primary navigation">
      <div class="geo-nav-inner">
        <a class="geo-nav-brand" href="/">
          <span class="geo-nav-brand-text">GEO Optimize System</span>
        </a>
        <div class="geo-nav-menu" :class="{ 'is-open': isMenuOpen }" id="geoNavMenu">
          <a 
            v-for="item in menuItems" 
            :key="item.anchor"
            class="geo-nav-link" 
            :class="{ 'is-active': activeSection === item.anchor }"
            :href="'#' + item.anchor" 
            @click="handleNavClick(item.anchor)"
          >
            {{ item.label }}
          </a>
        </div>
        <div class="geo-nav-actions">
          <a class="geo-nav-login" href="/user/" target="_blank" rel="noopener">登录入口</a>
          <button 
            class="geo-nav-toggle" 
            :class="{ 'is-open': isMenuOpen }"
            @click="toggleMenu"
            aria-label="Toggle menu" 
            :aria-expanded="isMenuOpen"
          >
            <span class="geo-nav-toggle-line"></span>
            <span class="geo-nav-toggle-line"></span>
            <span class="geo-nav-toggle-line"></span>
          </button>
        </div>
      </div>
    </nav>
  </header>
  <div class="geo-nav-spacer"></div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue';

const props = defineProps({
  activeSection: {
    type: String,
    default: 'section-home'
  }
});

const emit = defineEmits(['nav-click']);

const isMenuOpen = ref(false);

const menuItems = [
  { label: '首页', anchor: 'section-home' },
  { label: 'AI蒸馏', anchor: 'section-distillation' },
  { label: 'AI知识', anchor: 'section-know' },
  { label: 'AI智能创作', anchor: 'section-creation' },
  { label: '优势', anchor: 'section-advantages' },
  { label: '常见问题', anchor: 'section-faq' }
];

const toggleMenu = () => {
  isMenuOpen.value = !isMenuOpen.value;
};

const handleNavClick = (anchor) => {
  isMenuOpen.value = false;
  emit('nav-click', anchor);
};
</script>

<style scoped>
.geo-header {
  position: relative;
  z-index: 1200;
}

.geo-nav {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: 72px;
  background: rgba(16, 81, 201, 0.92);
  backdrop-filter: blur(16px);
  box-shadow: 0 6px 24px rgba(16, 81, 201, 0.25);
  z-index: 1300;
}

.geo-nav-inner {
  max-width: 1320px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  align-items: center;
  gap: 32px;
  padding: 0 32px;
}

.geo-nav-brand {
  display: flex;
  align-items: center;
  gap: 12px;
  text-decoration: none;
  color: #e3f8f4;
  white-space: nowrap;
}

.geo-nav-brand-text {
  display: flex;
  flex-direction: column;
  font-weight: 700;
  font-size: 18px;
  line-height: 1.2;
}

.geo-nav-menu {
  display: flex;
  align-items: center;
  gap: 32px;
  flex: 1;
  padding: 0 16px;
}

.geo-nav-link {
  position: relative;
  color: #e3f8f4;
  font-size: 16px;
  font-weight: 600;
  text-decoration: none;
  padding: 8px 0;
  transition: color 0.2s ease;
}

.geo-nav-link::after {
  content: '';
  position: absolute;
  left: 0;
  bottom: -6px;
  width: 100%;
  height: 3px;
  background: linear-gradient(90deg, #37b4e7, #5c3ce4);
  border-radius: 999px;
  transform: scaleX(0.2);
  opacity: 0;
  transition: transform 0.2s ease, opacity 0.2s ease;
}

.geo-nav-link:hover,
.geo-nav-link.is-active {
  color: #fff;
}

.geo-nav-link:hover::after,
.geo-nav-link.is-active::after {
  transform: scaleX(1);
  opacity: 1;
}

.geo-nav-link.is-active {
  text-shadow: 0 0 12px rgba(227, 248, 244, 0.65);
}

.geo-nav-actions {
  display: flex;
  align-items: center;
  gap: 16px;
}

.geo-nav-login {
  padding: 10px 26px;
  border-radius: 999px;
  border: none;
  background: #e3f8f4;
  color: #1051c9;
  font-weight: 600;
  text-decoration: none;
  transition: background 0.2s ease, color 0.2s ease, box-shadow 0.2s ease;
}

.geo-nav-login:hover {
  background: #3590ea;
  color: #fff;
  box-shadow: 0 12px 24px rgba(53, 144, 234, 0.3);
}

.geo-nav-toggle {
  display: none;
  width: 42px;
  height: 42px;
  border: 1px solid rgba(227, 248, 244, 0.4);
  border-radius: 12px;
  background: transparent;
  position: relative;
  cursor: pointer;
}

.geo-nav-toggle-line {
  position: absolute;
  left: 10px;
  right: 10px;
  height: 2px;
  background: #e3f8f4;
  border-radius: 999px;
  transition: transform 0.2s ease, opacity 0.2s ease;
}

.geo-nav-toggle-line:nth-child(1) { top: 14px; }
.geo-nav-toggle-line:nth-child(2) { top: 20px; }
.geo-nav-toggle-line:nth-child(3) { top: 26px; }

.geo-nav-toggle.is-open .geo-nav-toggle-line:nth-child(1) {
  transform: translateY(6px) rotate(45deg);
}
.geo-nav-toggle.is-open .geo-nav-toggle-line:nth-child(2) {
  opacity: 0;
}
.geo-nav-toggle.is-open .geo-nav-toggle-line:nth-child(3) {
  transform: translateY(-6px) rotate(-45deg);
}

.geo-nav-spacer {
  height: 72px;
}

@media (max-width: 1199px) {
  .geo-nav-inner {
    padding: 0 24px;
    gap: 24px;
  }
  .geo-nav-menu {
    gap: 22px;
  }
}

@media (max-width: 991px) {
  .geo-nav-toggle {
    display: block;
  }
  .geo-nav-menu {
    position: fixed;
    top: 72px;
    left: 0;
    right: 0;
    bottom: 0;
    background: #1051c9;
    flex-direction: column;
    padding: 40px;
    gap: 24px;
    transform: translateX(100%);
    transition: transform 0.3s ease;
  }
  .geo-nav-menu.is-open {
    transform: translateX(0);
  }
  .geo-nav-link {
    font-size: 20px;
  }
}
</style>
