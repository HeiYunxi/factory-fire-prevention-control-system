<template>
  <div>
    <el-container class="home-container">
      <!-- header -->
      <el-header>
        <div class="header-left">
          <p class="system-name">工厂火灾防控系统</p>
        </div>

        <div class="header-center">
          <span class="time">当前时间：{{ nowTime }}</span>
        </div>

        <div class="header-right">
          <el-avatar :src="avatar"></el-avatar>

          <el-dropdown>
            <span class="el-dropdown-link">
              {{ userName }} &nbsp;&nbsp;
              <el-icon><arrow-down /></el-icon>
            </span>

            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click.native="logout">退出系统</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>

      <!-- container -->
      <el-container style="overflow: auto">
        <!-- 侧边栏 -->
        <el-aside class="main-side-left">
          <!-- <div class="toggle-button" @click="isCollapse = !isCollapse">
              <el-icon :size="20">
                <Expand v-if="isCollapse"/>
                <Fold v-if="!isCollapse"/>
              </el-icon>
            </div> -->
          <el-menu router :default-active="activePath" class="el-menu-vertical-demo" :collapse="isCollapse">
            <div v-for="item in treeData">
              <el-sub-menu v-if="item.children" :index="item.id">
                <template #title>
                  <el-icon>
                    <component :is="item.elIcon" />
                  </el-icon>
                  <span>{{ item.label }}</span>
                </template>

                <div v-for="childrenItem in item.children">
                  <el-sub-menu v-if="childrenItem.children" :index="childrenItem.id">
                    <template #title>
                      <el-icon>
                        <component :is="childrenItem.elIcon" />
                      </el-icon>
                      <span>{{ childrenItem.label }}</span>
                    </template>
                    <el-menu-item v-for="childrenItem1 in childrenItem.children" :index="childrenItem1.id"
                      @click="saveActiveNav(childrenItem1.id)">{{ childrenItem1.label }}
                    </el-menu-item>
                  </el-sub-menu>
                  <el-menu-item v-else :index="childrenItem.id" @click="saveActiveNav(childrenItem.id)">
                    <template #title>
                      <el-icon>
                        <component :is="childrenItem.elIcon" />
                      </el-icon>
                      <span>{{ childrenItem.label }}</span>
                    </template>
                  </el-menu-item>
                </div>
              </el-sub-menu>

              <el-menu-item v-else :index="item.id" @click="saveActiveNav(item.id)">
                <template #title>
                  <el-icon>
                    <component :is="item.elIcon" />
                  </el-icon>
                  <span>{{ item.label }}</span>
                </template>
              </el-menu-item>
            </div>
          </el-menu>
        </el-aside>
        <el-container>

          <!-- 右侧内容主体 -->
          <el-main>
            <!-- <Breadcrumb /> -->
            <!-- 主要内容 -->
            <router-view></router-view>
          </el-main>
        </el-container>
      </el-container>
    </el-container>
  </div>
</template>


<script setup>
import { onMounted, onBeforeMount, onBeforeUnmount, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router'
import userApi from "../api/api";


//当前时间
const nowTime = ref('');
let timer = 0
/**
 * 设置定时器
 */
onMounted(() => {
  timer = setInterval(() => {
    nowTime.value = formateDate()
  }, 1000)
})
/**
 * 取消定时器
 */
onBeforeUnmount(() => {
  clearInterval(timer) //清除定时器
  timer = 0
})
const formateDate = () => {
  const time = new Date()
  const year = time.getFullYear()
  const month = complement(time.getMonth() + 1)
  const day = complement(time.getDate())
  const hour = complement(time.getHours())
  const minute = complement(time.getMinutes())
  const second = complement(time.getSeconds())
  const week = '星期' + '日一二三四五六'.charAt(time.getDay());
  return `${year}年${month}月${day}日 ${week}  ${hour}:${minute}:${second}`
}
const complement = (value) => {
  return value < 10 ? `0${value}` : value.toString()
}

//
const route = useRoute();
let isCollapse = ref(false);
let userId = ref();
let userName = ref();
let avatar = ref();
let activePath = ref("");
const treeData = ref([]);
// 挂载 DOM 之前
onBeforeMount(async () => {
  if (null != route.query.userId) {
    userId.value = route.query.userId;
    userName.value = route.query.userName;
    // avatar.value = route.query.avatar;
    avatar.value = sessionStorage.getItem("avatar");
    // avatar.value ="http://localhost:8080/Files/avatar/avator.jpg";
    sessionStorage.setItem("userName", route.query.userName);
    sessionStorage.setItem("avatar", avatar.value);
    sessionStorage.setItem("userId", route.query.userId);
  }
  if (null == route.query.userId) {
    userId.value = sessionStorage.getItem("userId");
    userName.value = sessionStorage.getItem("userName");
    avatar.value = sessionStorage.getItem("avatar");
  }
  const res = await userApi.getUserMenu({ userId: userId.value });
  treeData.value = res.data.data;
  activePath.value = sessionStorage.getItem("activePath")
    ? sessionStorage.getItem("activePath")
    : "/index"
})
// 保存链接的激活状态
const saveActiveNav = (path) => {
  sessionStorage.setItem("activePath", path);
  activePath.value = path;
}




//退出登录
const router = useRouter();
const logout = () => {
  // 清除缓存
  sessionStorage.clear();
  router.push("/entrance");
}
</script>

<style scoped>
/*reset*/

.home-container {
  position: absolute;
  height: 100%;
  top: 0px;
  left: 0px;
  width: 100%;
  background: #f2f3f5;
}

.el-header {
  display: flex;
  background: #3eb2ff;
  /* background: url("../assets/img/bg.png");
  background-size: cover; */
  padding: 5px 30px;
  overflow: hidden;
}

.header-left {
  display: flex;
  align-items: center;
}

.system-name {
  color: #fff;
  margin-left: 5px;
  font-size: 18px;
  font-weight: bold;
  user-select: none;
}

.header-center {
  display: flex;
  align-items: center;
  justify-content: center;
  flex: 1;
  color: #fff;
  user-select: none;
}

.header-right {
  display: flex;
  align-items: center;
  justify-content: flex-end;
}

.el-avatar {
  margin: 10px;
  float: right;
}

.el-dropdown {
  float: right;
  margin: 20px 10px;
  color: #fff;
  cursor: pointer;
}

.el-dropdown :focus {
  outline: none;
}

.main-side-left {
  background: rgb(255, 255, 255);
  width: auto;
  /**200px */
  min-height: calc(100vh - 60px);
}

.el-menu {
  user-select: none;
}

.el-menu-vertical-demo:not(.el-menu--collapse) {
  width: 200px;
  min-height: 400px;
}

.el-menu /deep/.el-menu-item:hover {
  outline: 0 !important;
  color: #7298ff !important;
  background: linear-gradient(270deg, #e1f0ff 0%, #FEFEFE 100%) !important;
}

.el-menu /deep/.el-sub-menu__title:hover {
  color: #7298ff !important;
  background: linear-gradient(270deg, #e1f0ff 0%, #FEFEFE 100%) !important;
}

.el-menu-item.is-active {
  color: #fff !important;
  font-size: 15px;
  font-weight: bold;
  background-color: #4bb7ff !important;
  border-radius: 2px;
  height: 50px;
  line-height: 50px;
  box-sizing: border-box;
  margin: 2px 5px 0px 2px;
}
</style>