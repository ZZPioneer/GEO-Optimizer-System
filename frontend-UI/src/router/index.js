import { createRouter, createWebHistory } from 'vue-router';
import { ElMessage } from 'element-plus';
import MainLayout from '@/views/layout/MainLayout.vue';

const routes = [
  {
    path: '/',
    name: 'Portal',
    component: () => import('@/views/portal/Portal.vue'),
    meta: { title: 'GEO-Optimize-System-官方门户-GEO优化系统' }
  },
  {
    path: '/user',
    redirect: '/user/login'
  },
  {
    path: '/user/login',
    name: 'Login',
    component: () => import('@/views/auth/Login.vue'),
    meta: { title: '登录 - GEO Optimize System' }
  },
  {
    path: '/user/register',
    name: 'Register',
    component: () => import('@/views/auth/Register.vue'),
    meta: { title: '注册 - GEO Optimize System' }
  },
  {
    path: '/dashboard',
    name: 'Home',
    component: () => import('@/views/dashboard/index.vue'),
    meta: { title: 'GEO-Optimize-System-仪表盘-GEO优化系统' }
  },
  // 添加所有简短路径的重定向，方便用户访问
  {
    path: '/workflow',
    redirect: '/system/workflow'
  },
  {
    path: '/scenario',
    redirect: '/system/scenario'
  },
  {
    path: '/content-feed',
    redirect: '/system/content-feed'
  },
  {
    path: '/video-script',
    redirect: '/system/video-script'
  },
  {
    path: '/ai-canteen',
    redirect: '/system/ai-canteen'
  },
  {
    path: '/content-optimize',
    redirect: '/system/content-optimize'
  },
  {
    path: '/entity-mind',
    redirect: '/system/entity-mind'
  },
  {
    path: '/engine-eval',
    redirect: '/system/engine-eval'
  },
  {
    path: '/batch-task',
    redirect: '/system/batch-task'
  },
  {
    path: '/system',
    component: MainLayout,
    redirect: '/system/workflow',
    children: [
      {
        path: 'workflow',
        name: 'Workflow',
        component: () => import('@/views/workflow/index.vue'),
        meta: { title: '优化工作流', icon: 'Connection' }
      },
      {
        path: 'scenario',
        name: 'Scenario',
        component: () => import('@/views/scenario/index.vue'),
        meta: { title: '场景意图分析', icon: 'ChatLineRound' }
      },
      {
        path: 'content-feed',
        name: 'ContentFeed',
        component: () => import('@/views/content/index.vue'),
        meta: { title: 'AI 饲料生成', icon: 'Sugar' }
      },
      {
        path: 'video-script',
        name: 'VideoScript',
        component: () => import('@/views/video/index.vue'),
        meta: { title: '视频脚本生成', icon: 'VideoCamera' }
      },
      {
        path: 'ai-canteen',
        name: 'AICanteen',
        component: () => import('@/views/canteen/index.vue'),
        meta: { title: 'AI 觅食食堂', icon: 'Food' }
      },
      {
        path: 'content-optimize',
        name: 'ContentOptimize',
        component: () => import('@/views/optimize/index.vue'),
        meta: { title: '内容智能优化', icon: 'Edit' }
      },
      {
        path: 'entity-mind',
        name: 'EntityMind',
        component: () => import('@/views/entity/index.vue'),
        meta: { title: '实体心智构建', icon: 'Share' }
      },
      {
        path: 'engine-eval',
        name: 'EngineEval',
        component: () => import('@/views/eval/index.vue'),
        meta: { title: '引擎模拟测评', icon: 'Checked' }
      },
      {
        path: 'batch-task',
        name: 'BatchTask',
        component: () => import('@/views/batch/index.vue'),
        meta: { title: '批量任务管理', icon: 'Files' }
      }
    ]
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

// 不需要登录的路由白名单
const whiteList = ['/', '/user/login', '/user/register', '/dashboard'];

router.beforeEach((to, from, next) => {
  // 设置页面标题
  if (to.meta.title) {
    document.title = `${to.meta.title} - GEO 系统`;
  }
  
  // 检查是否需要登录
  const token = localStorage.getItem('token');
  const isWhiteListed = whiteList.some(path => to.path === path || to.path.startsWith(path + '/'));
  
  if (!token && !isWhiteListed) {
    // 未登录且访问需要认证的页面，跳转到登录页
    ElMessage.warning('请先登录');
    next('/user/login');
  } else if (token && (to.path === '/user/login' || to.path === '/user/register')) {
    // 已登录用户访问登录/注册页，跳转到工作台
    next('/system/workflow');
  } else {
    next();
  }
});

export default router;
