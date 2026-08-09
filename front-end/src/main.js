import'./assets/main.scss'
import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import App from './App.vue'
import locale from 'element-plus/dist/locale/zh-cn'
import router from './router/routes.js'
import 'element-plus/dist/index.css'

import * as Icons from '@element-plus/icons-vue'
import commonJs from './assets/js/common'
import { at } from 'lodash'


const app = createApp(App)
app.config.globalProperties.$baseUrl = 'http://127.0.0.1:8080/'

for (let i in Icons) {
    app.component(i, Icons[i])
}
window.router=router
app.use(router).use(ElementPlus, { locale })
app.config.globalProperties.$commonJs = commonJs
// app.use(ElementPlus,{locale})
app.mount('#app')