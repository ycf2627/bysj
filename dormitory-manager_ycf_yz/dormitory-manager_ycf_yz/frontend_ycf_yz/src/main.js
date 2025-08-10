import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import { createRouter, createWebHistory } from 'vue-router'
import Login from './components/Login.vue'
import StudentHome from './components/StudentHome.vue'
import AdminHome from './components/admin/AdminHome.vue'
import AdminFloor from './components/admin/AdminFloor.vue'
import AdminDorm from './components/admin/AdminDorm.vue'
import AdminStudent from './components/admin/AdminStudent.vue'
import AdminWorker from './components/admin/AdminWorker.vue'
import AdminRepair from './components/admin/AdminRepair.vue'
import AdminSwap from './components/admin/AdminSwap.vue'
import AdminNotice from './components/admin/AdminNotice.vue'
import AdminStats from './components/admin/AdminStats.vue'
import AdminLive from './components/admin/AdminLive.vue'
import AdminQuit from './components/admin/AdminQuit.vue'
import AdminCheckin from './components/admin/AdminCheckin.vue'
import AdminCleaning from './components/admin/AdminCleaning.vue'
import WorkerHome from './components/WorkerHome.vue'
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import { use } from 'echarts/core'
import { CanvasRenderer } from 'echarts/renderers'
import { LineChart } from 'echarts/charts'
import {
  TitleComponent,
  TooltipComponent,
  LegendComponent,
  GridComponent
} from 'echarts/components'
import VChart from 'vue-echarts'

const routes = [
  { path: '/', redirect: '/login' },
  { path: '/login', component: Login },
  { path: '/student', component: StudentHome },
  {
    path: '/admin',
    component: AdminHome,
    children: [
      { path: 'floor', component: AdminFloor },
      { path: 'dorm', component: AdminDorm },
      { path: 'student', component: AdminStudent },
      { path: 'worker', component: AdminWorker },
      { path: 'repair', component: AdminRepair },
      { path: 'swap', component: AdminSwap },
      { path: 'quit', component: AdminQuit },
      { path: 'notice', component: AdminNotice },
      { path: 'stats', component: AdminStats },
      { path: 'live', component: AdminLive },
      { path: 'checkin', component: AdminCheckin },
      { path: 'cleaning', component: AdminCleaning }, // 添加打扫登记路由
    ]
  },
  { path: '/worker/home', component: WorkerHome },
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

const pinia = createPinia()
pinia.use(piniaPluginPersistedstate)

// 注册 ECharts 组件
use([
  CanvasRenderer,
  LineChart,
  TitleComponent,
  TooltipComponent,
  LegendComponent,
  GridComponent
])

const app = createApp(App)
app.use(pinia)
app.use(router)
app.use(ElementPlus)
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}
app.component('v-chart', VChart)
app.mount('#app')
