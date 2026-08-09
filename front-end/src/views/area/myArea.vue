<template>
  <el-card class="bodyCard">
    <template #header>
      我的厂区
    </template>
    <el-input @clear="searchArea" clearable v-model="searchForm.areaName" placeholder="请输入厂区名">
      <template #append>
        <el-button icon="Search" @click="searchArea" />
      </template>
    </el-input>
    <el-divider />
    <div class="container" style="padding: 15px 20px">

      <el-row :gutter="20">
        <el-col :span="6" v-for="item in tableData" :key="item.areaId" style="margin-bottom: 20px">

          <el-card class="areaCard" shadow="hover" @click="goArea(item.areaId)">
            <template #header>
              <div class="card-header" style="font-weight: 550; ">{{ item.areaName }} </div>
            </template>

            <span>
              工厂地址：{{ item.areaPosition }}
            </span>
            <div class="userName">
              负责人：{{ item.userName }}
            </div>
            <div class="description">
              简介：{{ item.description }}
            </div>


          </el-card>

        </el-col>
      </el-row>
    </div>
    <template #footer>
      <!-- 分页 -->
      <el-pagination :current-page="searchForm.pageNum" :page-size="searchForm.pageSize" :page-sizes="[8, 12, 16]"
        layout="->,total, sizes, prev, pager, next, jumper" :total="total" @size-change="handleSizeChange"
        @current-change="handleCurrentChange" />
    </template>


  </el-card>
</template>
<script setup>
import userApi from "../../api/api"
import { ref, reactive, onMounted, onBeforeMount } from 'vue';
import { useRoute } from 'vue-router'
const route = useRoute();

const tableData = ref([]);
// 搜索条件
let total = ref(0);
let userId = ref();

const searchForm = reactive({
  pageNum: 1,
  pageSize: 8,
  managerId: 0,
  areaName: ''
})
const status = ref();
onBeforeMount(async () => {
  if (null != route.query.userId) {
    userId.value = route.query.userId;
    sessionStorage.setItem("userId", route.query.userId);
  }
  if (null == route.query.userId) {
    userId.value = sessionStorage.getItem("userId");
  }
  searchForm.managerId = userId.value;
})
onMounted(() => {
  getAreaList();
});

const getAreaList = async () => {
  const res = await userApi.getAreaList(searchForm);
  tableData.value = res.data.data;
  total.value = res.data.total;
};

const searchArea = async () => {
  searchForm.pageNum = 1;
  getAreaList();
};
const handleSizeChange = (pageSize) => {
  searchForm.pageSize = pageSize;
  getAreaList();
}
const handleCurrentChange = (pageNum) => {
  searchForm.pageNum = pageNum;
  getAreaList();
}
const goArea = (areaId) => {
  router.push({ path: "/area/detail", query: { areaId: areaId } });
};



</script>
<style scoped>
.bodyCard {
  height: 98%;
}
.container{
  height: 520px;
}
.areaCard {
  width: 100%;
  height: 240px;
  background-color: #ffffff;
  border-color: #cdcdcd;
}

.el-input {
  width: 500px;
}

.userName {
  margin-top: 20px;
  color: #353523;
  text-align: left;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  --line-clamp: 4;
}

.description {
  height: 60px;
  margin-top: 15px;
  color: #575757;
  font-size: small;
  font-weight: lighter;
  text-align: left;
  overflow: hidden;
  text-overflow: -o-ellipsis-lastline;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  line-clamp: 3;
  -webkit-box-orient: vertical;
}
</style>