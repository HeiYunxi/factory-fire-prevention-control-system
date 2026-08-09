<template>
    <el-card>
        <template #header>
            <p>识别记录</p>
        </template>
        <div class="search">
            <el-select v-model="searchForm.areaId" filterable placeholder="请选择厂区">
                <template #prefix>
                    厂区
                </template>
                <el-option label="全部厂区" :value=-1 />
                <el-option v-for="item in areaList" :key="item.areaId" :label="item.areaName" :value="item.areaId" />
            </el-select>
            <el-date-picker type="daterange" v-model="dateRange" unlink-panels :clearable="false"
                start-placeholder="Start date" end-placeholder="End date" :default-time="defaultTime" />
            <el-button icon="Search" @click="searchDetect" />
        </div>

        <el-divider />

        <el-table :data="tableData" >
            <el-table-column prop="detectId" label="id" width="100"/>
            <el-table-column prop="areaName" label="厂区" />
            <el-table-column prop="create_time" label="记录时间" :formatter="formatDate" />
            <el-table-column prop="fireNum" label="识别火焰数" align="center"/>
            <el-table-column prop="smokeNum" label="识别浓烟数" align="center"/>
            <el-table-column prop="resultImgUrl" label="结果图片地址"width="450" />
            <el-table-column align="center" label="更多信息">
                <template #default="scope">
                    <el-button link type="primary" @click.prevent="detail(scope.row.detectId)">
                        <el-icon size="large">
                            <Postcard />
                        </el-icon>
                    </el-button>
                </template>
            </el-table-column>
        </el-table>
        <el-pagination :current-page="searchForm.pageNum" :page-size="searchForm.pageSize"
            :page-sizes="[10, 20, 30, 40]" layout="->,total, sizes, prev, pager, next, jumper" :total="total"
            @size-change="handleSizeChange" @current-change="handleCurrentChange" />

    </el-card>
</template>
<script setup>
import userApi from "../../api/api"
import { ref, reactive, onMounted } from 'vue';
import { useRouter } from 'vue-router'

const router = useRouter();
let tableData = ref([]);
const dateRange = ref([new Date(2025, 2, 30, 0, 0, 0), new Date()])
let total = ref(0);

onMounted(() => {
    getAreaList();
    getDetectList();
})

const searchForm = reactive({
    pageNum: 1,
    pageSize: 10,
    areaId: -1,
    dateFrom: '',
    dateTo: ''
})
const areaList = ref([]);
const detail = (detectId) => {
    router.push({ path: '/detect/detail', query: { detectId: detectId } });
}
const getAreaList = async () => {
    const res = await userApi.getAreaOptList();
    areaList.value = res.data.areaList;
};
const getDetectList = async () => {
    searchForm.dateFrom = dateRange.value[0];
    searchForm.dateTo = dateRange.value[1];

    const res = await userApi.getDetectList(searchForm);
    tableData.value = res.data.data;
    total.value = res.data.total;
};
const searchDetect = () => {
    console.log(searchForm);
    searchForm.pageNum = 1;
    getDetectList();
}
const handleSizeChange = (pageSize) => {
    searchForm.pageSize = pageSize;
    getDetectList();
}
const handleCurrentChange = (pageNum) => {
    searchForm.pageNum = pageNum;
    getDetectList();
}

const formatDate = (row, column) => {
    // 获取单元格数据
    let data = row[column.property];
    if (data == null) {
        return null;
    }
    let dt = new Date(data);
    return dt.getFullYear() + '-' + (dt.getMonth() + 1) + '-' + dt.getDate() + ' ' + dt.getHours() + ':' + dt.getMinutes() + ':' + dt.getSeconds()
}
function renderTime(date) {
    var newdate = new Date(date).toJSON();
    return new Date(+new Date(newdate) + 8 * 3600 * 1000).toISOString().replace(/T/g, ' ').replace(/\.[\d]{3}Z/, '')
}
</script>

<style scoped>
.search {

    .el-select {
        width: 30%;
        padding-left: 30px;
    }

    .onSubmit {
        size: large;
        margin-left: 30px;
    }
}
</style>