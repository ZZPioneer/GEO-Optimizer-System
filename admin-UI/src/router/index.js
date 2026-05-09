import { createRouter, createWebHashHistory } from 'vue-router';
import AdminLayout from '@/views/layout/AdminLayout.vue';

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/auth/AdminLogin.vue'),
    meta: { title: '管理员登录' }
  },
  {
    path: '/',
    component: AdminLayout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/Dashboard.vue'),
        meta: { title: '仪表盘', icon: 'Odometer' }
      },
      {
        path: 'users',
        name: 'Users',
        component: () => import('@/views/users/UserList.vue'),
        meta: { title: '用户管理', icon: 'User' }
      },
      {
        path: 'articles',
        name: 'Articles',
        component: () => import('@/views/articles/ArticleList.vue'),
        meta: { title: '文章管理', icon: 'Document' }
      },
      {
        path: 'platforms',
        name: 'Platforms',
        component: () => import('@/views/platforms/PlatformList.vue'),
        meta: { title: '平台管理', icon: 'Monitor' }
      },
      {
        path: 'entities',
        name: 'Entities',
        component: () => import('@/views/entities/EntityList.vue'),
        meta: { title: '实体管理', icon: 'Share' }
      },
      {
        path: 'knowledge',
        name: 'Knowledge',
        component: () => import('@/views/knowledge/KnowledgeList.vue'),
        meta: { title: '知识库管理', icon: 'Collection' }
      },
      {
        path: 'faq',
        name: 'Faq',
        component: () => import('@/views/faq/FaqList.vue'),
        meta: { title: 'FAQ 管理', icon: 'ChatLineSquare' }
      },
      {
        path: 'workflows',
        name: 'Workflows',
        component: () => import('@/views/workflows/WorkflowList.vue'),
        meta: { title: '工作流管理', icon: 'Connection' }
      },
      {
        path: 'scenarios',
        name: 'Scenarios',
        component: () => import('@/views/scenarios/ScenarioList.vue'),
        meta: { title: '场景管理', icon: 'DataAnalysis' }
      }
    ]
  }
];

const router = createRouter({
  history: createWebHashHistory(),
  routes
});

router.beforeEach((to, from, next) => {
  if (to.meta.title) {
    document.title = `${to.meta.title} - GEO 管理系统`;
  }
  next();
});

export default router;
