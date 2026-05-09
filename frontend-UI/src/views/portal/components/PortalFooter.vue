<template>
  <footer class="geo-footer">
    <div class="geo-footer-container">
      <strong>Copyright &copy; 2026 <a href="/" class="geo-footer-brand">GEO Optimize System</a>.</strong>
      All rights reserved.
      <a class="geo-footer-beian" href="https://beian.miit.gov.cn/" target="_blank">粤ICP备20026129号-6</a>
    </div>
  </footer>
</template>

<style scoped>
.geo-footer {
  text-align: center;
  padding: 48px 24px;
  font-size: 14px;
  color: #071534;
  background: #f6f9ff;
  border-top: 1px solid rgba(16, 81, 201, 0.1);
}

.geo-footer-container {
  max-width: 1320px;
  margin: 0 auto;
}

.geo-footer-brand {
  color: #1051c9;
  text-decoration: none;
  font-weight: 700;
}

.geo-footer-beian {
  color: rgba(7, 21, 52, 0.5);
  display: block;
  margin-top: 12px;
  text-decoration: none;
  transition: color 0.2s ease;
}

.geo-footer-beian:hover {
  color: #1051c9;
}
</style>
