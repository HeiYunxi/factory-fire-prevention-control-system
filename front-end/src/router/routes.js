import { createRouter, createWebHashHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/entrance'
  },
  {
    path: '/entrance',
    name: 'entrance',
    meta: {
      title: ''
    },
    component: () => import('../views/Entrance.vue')
  },
  {
    path: '/home',
    name: '首页',
    meta: {
      title: '首页'
    },
    component: () => import('../components/Container.vue'),
    redirect: '/home',
    children: [
      {
        path: '/home',
        meta: {
          title: '首页'
        },
        component: () => import('../views/Home.vue'),

        // component: () => import('../views/Home.vue'),
      },
      {
        path: '/dataView',
        meta: {
          title: '数据中心'
        },
        component: () => import('../views/dataView.vue'),
      },


      {
        path: '/area/list',
        meta: {
          title: '厂区管理'
        },
        component: () => import('../views/area/Index.vue'),
      },
      {
        path: '/area/detail',
        meta: {
          title: '厂区信息'
        },
        component: () => import('../views/area/Detail.vue'),
      },

      {
        path: '/device/list',
        meta: {
          title: '设备管理'
        },
        component: () => import('../views/device/Index.vue'),
      },

      {
        path: '/device/detail',
        meta: {
          title: '设备记录'
        },
        component: () => import('../views/device/Detail.vue'),
      },

      {
        path: '/news',
        meta: {
          title: '信息中心'
        },
        component: () => import('../views/news/Main.vue'),
      },

      {
        path: '/news/list',
        meta: {
          title: '信息管理'
        },
        component: () => import('../views/news/Index.vue'),
      },
      {
        path: '/news/editor',
        meta: {
          title: '发布'
        },
        component: () => import('../views/news/Editor.vue'),
      },
      {
        path: '/news/reader',
        meta: {
          title: '新闻'
        },
        component: () => import('../views/news/Detail.vue'),
      },

      {
        path: '/area/myArea',
        meta: {
          title: '发布'
        },
        component: () => import('../views/area/myArea.vue'),
      },      {
        path: '/device/myDevice',
        meta: {
          title: '发布'
        },
        component: () => import('../views/device/myDevice.vue'),
      },
      {
        path: '/user/list',
        meta: {
          title: '用户管理'
        },
        component: () => import('../views/user/Index.vue'),
      },
      {
        path: '/user/detail',
        meta: {
          title: '用户详情'
        },
        component: () => import('../views/user/Detail.vue'),
      },
      {
        path: '/role/list',
        meta: {
          title: ''
        },
        component: () => import('../views/role/Index.vue'),
      },
      {
        path: '/menu/list',
        meta: {
          title: ''
        },
        component: () => import('../views/menu/Index.vue'),
      },
      {
        path: '/detect/list',
        meta: {
          title: '识别记录'
        },
        component: () => import('../views/detect/Index.vue'),
      },
      {
        path: '/detect/detail',
        meta: {
          title: '识别记录'
        },
        component: () => import('../views/detect/Detail.vue'),
      },
      {
        path: '/detect/myDetect',
        meta: {
          title: '我的识别记录'
        },
        component: () => import('../views/detect/myDetect.vue'),
      },
    ]
  }
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

// 挂载路由导航守卫：to表示将要访问的路径，from表示从哪里来，next是下一个要做的操作
router.beforeEach((to, from, next) => {
  // 修改页面 title
  if (to.meta.title) {
    document.title = '工厂火灾防控系统 - ' + to.meta.title
  }else{
    document.title = '工厂火灾防控系统'
  }

  // 放行登录页面
  if (to.path === '/entrance') {
    return next()
  }
  // 获取token
  // const token= sessionStorage.getItem('token')
  // if (!token) {
  //   return next('/login')
  // } else {
  //   next()
  // }
  return next()
})

export default router