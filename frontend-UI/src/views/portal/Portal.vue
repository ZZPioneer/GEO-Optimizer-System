<template>
  <div class="portal-wrapper">
    <PortalHeader :active-section="activeSection" @nav-click="scrollToSection" />
    
    <PortalHero id="section-home" data-geo-section="section-home" />
    <PortalDistill id="section-distillation" data-geo-section="section-distillation" />
    <PortalKnow id="section-know" data-geo-section="section-know" />
    <PortalCreation id="section-creation" data-geo-section="section-creation" />
    <PortalAdvantages id="section-advantages" data-geo-section="section-advantages" />
    <PortalPlatforms />
    <PortalFAQ id="section-faq" data-geo-section="section-faq" />
    
    <PortalFooter />
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue';
import PortalHeader from './components/PortalHeader.vue';
import PortalHero from './components/PortalHero.vue';
import PortalDistill from './components/PortalDistill.vue';
import PortalKnow from './components/PortalKnow.vue';
import PortalCreation from './components/PortalCreation.vue';
import PortalAdvantages from './components/PortalAdvantages.vue';
import PortalPlatforms from './components/PortalPlatforms.vue';
import PortalFAQ from './components/PortalFAQ.vue';
import PortalFooter from './components/PortalFooter.vue';

const activeSection = ref('section-home');

const scrollToSection = (anchor) => {
  const element = document.getElementById(anchor);
  if (element) {
    const offset = 72; // Header height
    const bodyRect = document.body.getBoundingClientRect().top;
    const elementRect = element.getBoundingClientRect().top;
    const elementPosition = elementRect - bodyRect;
    const offsetPosition = elementPosition - offset;

    window.scrollTo({
      top: offsetPosition,
      behavior: 'smooth'
    });
  }
};

const handleScroll = () => {
  const sections = document.querySelectorAll('[data-geo-section]');
  const scrollPosition = window.scrollY + 140;

  for (let i = sections.length - 1; i >= 0; i--) {
    const section = sections[i];
    if (section.offsetTop <= scrollPosition) {
      activeSection.value = section.dataset.geoSection;
      break;
    }
  }
};

onMounted(() => {
  window.addEventListener('scroll', handleScroll);
  handleScroll();
});

onUnmounted(() => {
  window.removeEventListener('scroll', handleScroll);
});
</script>

<style>
/* Global styles for the portal */
:root {
  --geo-primary: #1051c9;
  --geo-soft: #e3f8f4;
  --geo-cyan: #37b4e7;
  --geo-sky: #3590ea;
  --geo-purple: #5c3ce4;
}

.portal-wrapper {
  font-family: 'Inter', 'HarmonyOS Sans', 'PingFang SC', 'Microsoft Yahei', sans-serif;
  color: #071534;
  background-color: #fff;
  line-height: 1.6;
}

.geo-scroll-section {
  scroll-margin-top: 72px;
}

/* Reset some default styles that might interfere */
.portal-wrapper h1, 
.portal-wrapper h2, 
.portal-wrapper h3, 
.portal-wrapper h4 {
  margin: 0;
}

.portal-wrapper ul {
  margin: 0;
  padding: 0;
  list-style: none;
}
</style>
