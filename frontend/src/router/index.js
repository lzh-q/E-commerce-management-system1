import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/store/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('@/layout/index.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/dashboard/index.vue'),
        meta: { title: '数据看板', icon: 'DataAnalysis' }
      },
      // 系统管理
      {
        path: 'system/user',
        name: 'SystemUser',
        component: () => import('@/views/system/user/index.vue'),
        meta: { title: '用户管理', icon: 'User' }
      },
      {
        path: 'system/role',
        name: 'SystemRole',
        component: () => import('@/views/system/role/index.vue'),
        meta: { title: '角色管理', icon: 'UserFilled' }
      },
      {
        path: 'system/menu',
        name: 'SystemMenu',
        component: () => import('@/views/system/menu/index.vue'),
        meta: { title: '菜单管理', icon: 'Menu' }
      },
      // 商品中心
      {
        path: 'goods/list',
        name: 'GoodsList',
        component: () => import('@/views/goods/list/index.vue'),
        meta: { title: '商品列表', icon: 'Goods' }
      },
      {
        path: 'goods/category',
        name: 'GoodsCategory',
        component: () => import('@/views/goods/category/index.vue'),
        meta: { title: '商品分类', icon: 'Grid' }
      },
      {
        path: 'goods/brand',
        name: 'GoodsBrand',
        component: () => import('@/views/goods/brand/index.vue'),
        meta: { title: '品牌管理', icon: 'Collection' }
      },
      // 订单中心
      {
        path: 'order/list',
        name: 'OrderList',
        component: () => import('@/views/order/list/index.vue'),
        meta: { title: '订单列表', icon: 'List' }
      },
      {
        path: 'order/detail/:id',
        name: 'OrderDetail',
        component: () => import('@/views/order/detail/index.vue'),
        meta: { title: '订单详情', hidden: true }
      },
      {
        path: 'order/aftersale',
        name: 'OrderAftersale',
        component: () => import('@/views/order/aftersale/index.vue'),
        meta: { title: '售后管理', icon: 'Service' }
      },
      // 会员中心
      {
        path: 'member/list',
        name: 'MemberList',
        component: () => import('@/views/member/list/index.vue'),
        meta: { title: '会员管理', icon: 'Avatar' }
      },
      // 营销中心
      {
        path: 'marketing/coupon',
        name: 'MarketingCoupon',
        component: () => import('@/views/marketing/coupon/index.vue'),
        meta: { title: '优惠券管理', icon: 'Ticket' }
      },
      // 数据中心
      {
        path: 'data/sales',
        name: 'DataSales',
        component: () => import('@/views/data/sales/index.vue'),
        meta: { title: '销售统计', icon: 'TrendCharts' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 电商后台管理系统` : '电商后台管理系统'
  
  // 获取token（直接从localStorage获取，不依赖store）
  const token = localStorage.getItem('token')
  
  if (to.path === '/login') {
    // 如果已登录，跳转到首页
    if (token) {
      next('/dashboard')
    } else {
      next()
    }
  } else {
    if (token) {
      // 有token，允许访问
      next()
    } else {
      // 未登录，清除所有可能的缓存并重定向到登录页
      localStorage.clear()
      sessionStorage.clear()
      next('/login')
    }
  }
})

export default router
