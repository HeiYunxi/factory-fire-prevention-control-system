<template>
    <el-row :gutter="10">
        <el-col :span="17">
            <div class="weather-box">
                <iframe width="1030" scrolling="no" height="310" frameborder="0" allowtransparency="true"
                    src="https://i.tianqi.com?c=code&id=174&color=%23#FFFFFF&icon=1&site=12&lang=cn"></iframe>
            </div>
        </el-col>

        <el-col :span="7">
            <el-card shadow='hover'>
                <template #header>
                    欢迎你！
                </template>
                <div class="userCard">
                    <div class="topBlock">
                        <el-avatar :size="80" :src=userDetail.avatar_url></el-avatar>
                        <div class="userInfo">
                            <p>{{ userDetail.userName }}</p>
                            <p>{{ userDetail.roleName }}</p>
                        </div>
                    </div>
                    <div class="userCon">
                        <p>电话号码：{{ userDetail.phone }}</p>
                        <p>邮箱地址：{{ userDetail.email }}</p>
                    </div>
                </div>
            </el-card>
        </el-col>
    </el-row>
    <el-row :gutter="10" class="infoBlock">
        <el-col :span="14">
            <el-card>
                <template #header>
                    新闻信息
                    <router-link :to="{ path: '/news' }" class="router-link-active">查看更多新闻</router-link>
                </template>

                <div class="article-item" v-for="item in tableList" :key="item">
                    <div class="article-item-block" @click="go(item.newsId)">
                        <div class="article-item-info">
                            <div class="title">{{ item.title }} </div>
                            <div>
                                <span class="authorName">@{{ item.userName }}</span>
                                <span class="time">{{ renderTime(item.publish_time) }}</span>
                            </div>
                        </div>
                    </div>
                </div>
            </el-card>
        </el-col>

        <el-col :span="10">
            <el-card  class="detectCard">
                <template #header>
                    最新六条识别记录
                </template>
                <el-carousel trigger="click" indicator-position="none">
                    <el-carousel-item v-for="item in detectList" :key="item">
                        <img :src="item.resultImgUrl" class="img" alt="图片丢失了" />
                        <el-descriptions border :column="3" label-width="120px" style="margin-top: 10px;">
                            <el-descriptions-item label="识别ID" :span="1"> {{ item.detectId }} </el-descriptions-item>
                            <el-descriptions-item label="识别火焰数量" :span="1"> {{ item.fireNum }} </el-descriptions-item>
                            <el-descriptions-item label="识别浓烟数量" :span="1"> {{ item.smokeNum }} </el-descriptions-item>
                            <el-descriptions-item label="厂区" :span="1"> {{ item.areaName }} </el-descriptions-item>
                            <el-descriptions-item label="识别时间" :span="2"> {{ renderTime(item.create_time) }} </el-descriptions-item>
                        </el-descriptions>
                    </el-carousel-item>
                </el-carousel>

            </el-card>
        </el-col>
    </el-row>
</template>
<script setup>
import { onBeforeMount, onMounted, ref, reactive } from 'vue';
import { useRouter, useRoute } from 'vue-router'
const route = useRoute();
import userApi from "../api/api";

const detectList = ref([]);

const tableList = ref([]);
const userDetail = reactive({
    userName: '', email: '', avatar_url: '', phone: '', roleName: ''
})
let userId = ref();

onMounted(() => {
    getMainNewsList();
    getDetectList();
});
onBeforeMount(async () => {
    if (null != route.query.userId) {
        userId.value = route.query.userId;
        sessionStorage.setItem("userId", route.query.userId);
    }
    if (null == route.query.userId) {
        userId.value = sessionStorage.getItem("userId");
    }
    const res = await userApi.getUserDetail({ userId: userId.value });

    console.log(res.data.data);

    userDetail.userName = res.data.data.userName;
    userDetail.phone = res.data.data.phone;
    userDetail.email = res.data.data.email;
    userDetail.avatar_url = res.data.data.avatar_url;
    userDetail.roleName = res.data.data.roleName;

})
const getMainNewsList = async () => {
    const res = await userApi.getMainNewsList();
    console.log(res.data.data);
    tableList.value = res.data.data;
};
const getDetectList = async () => {
    const res = await userApi.getDetectMainList();
    console.log(res.data.data);
    detectList.value = res.data.data;
};
const go = (newsId) => {
    router.push({ path: "/news/reader", query: { newsId: newsId } });
};
function renderTime(date) {
    var newdate = new Date(date).toJSON();
    return new Date(+new Date(newdate) + 8 * 3600 * 1000).toISOString().replace(/T/g, ' ').replace(/\.[\d]{3}Z/, '')
}

</script>

<style scoped>
.userCard {
    border-radius: 2px;
    height: 100%;
}

.topBlock {
    display: flex;
    border-bottom: 1px solid #d1d1d1;
}

::v-deep .el-card__header {
    display: flex;
    align-items: center;
    justify-content: space-between;
}

.router-link-active {
    text-decoration: none;
    font-size: small;
    color: #1393d8;
}

.userInfo {
    padding-left: 20px;
    margin-bottom: 15px;

}

.userCon {
    padding-left: 20px;
    margin-top: 30px;
}

.infoBlock {
    margin-top: 10px;
}

.article-item {
    border-bottom: 1px solid #d1d1d1;
}

.article-item-block {
    padding: 8px;
}

.article-item-info {
    display: flex;
    flex-direction: row;
    justify-content: space-between;

}

.title {
    width: 500px;
    font-size: 16px;
    font-family: 'Franklin Gothic Medium', 'Arial Narrow', Arial, sans-serif;
    font-weight: bolder;

    overflow: hidden;
    /* 隐藏溢出的内容 */
    white-space: nowrap;
    /* 使文本在一行内显示 */
    text-overflow: ellipsis;
    /* 使用省略号表示溢出的文本 */
}

.authorName {
    font-size: 14px;
    margin-left: 30px;
    color: #8a8a8a;

}

.time {
    font-size: 14px;
    font-weight: lighter;
    margin-left: 30px;
}

.head_div {
    display: flex;
    justify-content: space-between;
}

.img {
    height: 70%;
    object-fit: cover;
    /* aspect-ratio: 4 / 3; */
}
.el-carousel {
  text-align: center;
}
::v-deep .el-carousel__container {
		height: 390px;
}
.detectCard{
    height: 100%;
}
.detectCard .el-card__body{
    height: 500px;
}
</style>