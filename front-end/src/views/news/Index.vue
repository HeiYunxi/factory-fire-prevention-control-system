<template>

  <div>
    <el-card class="card">
      <template #header>
        <!-- <el-page-header @click="router.go(-1)"> -->
        <!-- <template #content> -->
        <span>新闻列表</span>
        <!-- </template> -->
        <!-- </el-page-header> -->
      </template>

      <div class="search">
        <el-input style="width:440px" @clear="searchNews" clearable v-model="searchForm.title" placeholder="请输入文章标题"
          class="input-with-select">
          <template #prepend>
            文章标题
          </template>
        </el-input>

        <template v-if="flag">
          <el-input style=" padding-left: 30px;" @clear="searchNews" clearable v-model="searchForm.authorName"
            placeholder="请输入发布者姓名" class="input-with-select">
            <template #prepend>
              发布者姓名
            </template>
          </el-input>
        </template>
        <el-button icon="Search" class="onSubmit" @click="searchNews" />
        <el-button @click="() => router.push({ path: '/news/editor', query: { userId: userId } })">新的文章</el-button>
      </div>

      <el-divider />

      <el-row :gutter="20">
        <el-col :span="10" v-for="item in listData" :key="item.newsId" style="margin-bottom: 20px">

          <el-card shadow="hover">
            <div class="cardContainer">
              <div class="newsId" v-show="false">{{ item.newsId }}</div>
              <img class="img" :src=item.img_url :title="item.title" @click="detail(item.newsId)"></img>

              <div class="newsInfo" @click="detail(item.newsId)" :title="item.title">
                <div class="draft" v-if="item.status == 0">[草稿]</div>
                <h1 class="title">{{ item.title }}</h1>
                <h2 class="authorName">@{{ item.userName }}</h2>
                <h3 class="info">{{ item.info }}</h3>
              </div>

              <div class="cardButton">
                <el-button type="primary" :icon="Promotion" circle @click="publish(item)"
                  v-if="item.status == 0"></el-button>
                <el-button type="primary" :icon="Edit" circle @click="edit(item.newsId)"></el-button>
                <el-button type="danger" :icon="Delete" circle @click="deleteNews(item.newsId)"></el-button>
              </div>

            </div>
          </el-card>
        </el-col>
      </el-row>

      <!-- 分页 -->
      <el-pagination style="margin-top:20px" :current-page="searchForm.pageNum" :page-size="searchForm.pageSize"
        :page-sizes="[6, 12, 18]" layout="->,total, sizes, prev, pager, next, jumper" :total="total"
        @size-change="handleSizeChange" @current-change="handleCurrentChange" />

    </el-card>
  </div>
  <div>

  </div>
</template>
<script setup>
import { onMounted, onBeforeMount, ref, reactive } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import userApi from "../../api/api";
import { Delete, Edit, Promotion } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'


const router = useRouter();
const route = useRoute();
let roleId = ref();//动态显示 作者名查询框
let flag = false;
let userId = ref(); //传递到发布页面
let newsId = ref();

const listData = ref([]);
let total = ref(0);
const searchForm = reactive({
  pageNum: 1,
  pageSize: 6,
  title: '',
  userId: '',  //  用于后端查询判断角色
  authorName: '',//当角色为管理员时，该字段用于作者名查询

})
onBeforeMount(async () => {
  if (null != route.query.userId) {
    userId.value = route.query.userId;
    roleId.value = sessionStorage.getItem("roleId");
    searchForm.userId = route.query.userId;
  }
  if (null == route.query.userId) {
    userId.value = sessionStorage.getItem("userId");
    roleId.value = sessionStorage.getItem("roleId");
    searchForm.userId = sessionStorage.getItem("userId");
  }
  if (roleId.value == 1) {
    flag = true;
  }
})

onMounted(() => {
  getNewsList();
});

const getNewsList = async () => {
  console.log(searchForm);
  const res = await userApi.getNewsList(searchForm);
  listData.value = res.data.data;
  console.log(res.data.data);

  total.value = res.data.total;
};

const handleSizeChange = (pageSize) => {
  searchForm.pageSize = pageSize;
  getNewsList();
}
const handleCurrentChange = (pageNum) => {
  searchForm.pageNum = pageNum;
  getNewsList();
}
const searchNews = () => {
  searchForm.pageNum = 1;
  getNewsList();
}
const detail = (newsid) => {
  console.log(newsid);
  router.push({ path: "/news/reader", query: { newsId: newsid } });
}
const edit = (newsid) => {
  console.log(newsid);
  router.push({ path: "/news/editor", query: { newsId: newsid } });
}
const deleteNews = async (newsid) => {
  ElMessageBox.confirm(
    '确定要删除该文章吗?',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning',
    }
  ).then(async () => {
    console.log(newsid);
    const deleteRes = await userApi.deleteNews({ newsId: newsid });
    console.log(deleteRes.data);
    if (deleteRes != null) {
      if (deleteRes.data.data == -1) {
        ElMessage.error(deleteRes.data.msg);
      } else if (deleteRes.data.data == 1) {
        ElMessage.success("文章删除成功");
      }
    }
    getNewsList();
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '取消',
    })
  })
}
const publish = async (news) => {
  console.log(news);
  const res = await userApi.publishNews(news);
  console.log(res);
  getNewsList();
}
</script>
<style scoped>
.card {
  background-color: rgb(255, 255, 255);
}

.search {

  .el-input {
    width: 30%;
  }

  .onSubmit {
    size: large;
    margin-left: 30px;
  }
}

.el-row {
  width: 100vw;
}

.cardContainer {
  display: flex;
  align-items: center;
}

::v-deep .cardContainer .img {
  width: 140px;
  aspect-ratio: 4 / 3;
  padding: 10px;
  object-fit: cover;
  display: flex;
  flex-direction: column;
  float: left;
  cursor: pointer;
}

::v-deep .cardContainer .newsInfo {
  float: left;
  padding-left: 30px;
  width: 320px;
  cursor: pointer;
}

.draft {
  color: #ff2121;
  font-size: 10px;
}

.title {
  margin: 0;
  font-weight: bold;
  font-size: 24px;
  max-height: 62.67px;

  overflow: hidden;
  /* 隐藏溢出的内容 */
  white-space: nowrap;
  /* 使文本在一行内显示 */
  text-overflow: ellipsis;
  /* 使用省略号表示溢出的文本 */
}

.authorName {
  font-weight: lighter;
  font-size: 16px;
  margin: 0;
  line-height: 1.5;
  color: rgb(180, 180, 180);
}

.info {
  font-weight: normal;
  font-size: 14px;
  max-height: 36px;
  overflow: hidden;
  text-overflow: -o-ellipsis-lastline;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  line-clamp: 2;
  -webkit-box-orient: vertical;
}

::v-deep .cardContainer .cardButton {
  float: right;
  margin-left: auto;
}
</style>