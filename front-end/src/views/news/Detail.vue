<template>
  <div>
    <el-card class="newsDetail">
      <template #header>
        <el-page-header @click="router.go(-1)"></el-page-header>
      </template>
        <div class="title">
          <span>{{ title }}</span>
        </div>

        <div class="publishTime">
          <span class="draftTag" v-if="isDraft">[草稿]</span>
          <span class="" v-if="!isDraft">发布时间：{{ publishTime }}</span>
        </div>
        <div class="author">发布人：{{ author }}</div>

        <div v-html="viewContent"></div>
    </el-card>
    <el-card class="infoDetail">
      <img :src="imgUrl" class="img"></img>
      <div class="info">简介：{{ info }}</div>
      <span class="">最后修改时间：{{ updateTime }}</span>

    </el-card>
  </div>
</template>
<script setup>
import { onBeforeMount, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import userApi from "../../api/api";
import dayjs from 'dayjs';

// import { Delete, Edit } from '@element-plus/icons-vue'
const router = useRouter();
const route = useRoute();
let newsId = ref();
let isDraft = true;
const title = ref();
const author = ref();
const updateTime = ref();
const publishTime = ref();
const info = ref();
const imgUrl = ref();
const viewContent = ref(null);


onBeforeMount(async () => {
  if (null != route.query.newsId) {
    newsId.value = route.query.newsId;
  }
  if (null == route.query.newsId) {
    newsId.value = sessionStorage.getItem("newsId");
  }
  const res = await userApi.getNewsDetail({ newsId: newsId.value });
  console.log(res);
  console.log(res.data);
  if (res.data.data[0].status != 0) {
    isDraft = false;
  }

  title.value = res.data.data[0].title;
  author.value = res.data.data[0].userName;
  updateTime.value = dayjs(res.data.data[0].update_time).format('YYYY-MM-DD HH:mm:ss');
  publishTime.value = dayjs(res.data.data[0].publish_time).format('YYYY-MM-DD HH:mm:ss');
  info.value = res.data.data[0].info;
  imgUrl.value = res.data.data[0].img_url;
  viewContent.value = res.data.data[0].content;
})
</script>
<style scoped>
.newsDetail {
  width: 70%;
  height: 85vh;
  float: left;
}
::v-deep .newsDetail .el-card__body{
  height: 77vh;
  overflow-y: auto;
  padding: 0 3%;
}
.title {
  text-align: center;
  font-size: larger;
  font-weight: bolder;
  font-family: sans-serif;
  line-height: 3;
}

.publishTime {
  text-align: center;
}

.publishTime .draftTag {
  color: red;
}

.author {
  text-align: right;

}

.infoDetail {
  float: right;
  width: 28%;
  max-height: 600px;
  overflow-y: auto;

}

.info {
  line-height: 1.5;
}

.img {
  width: 100%;
  aspect-ratio: 4 / 3;
  object-fit: cover;
}
</style>