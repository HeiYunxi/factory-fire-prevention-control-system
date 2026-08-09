<template>
    <div class="body">
        <el-card class="tabsCard">
            <el-tabs v-model="tabsValue" class="demo-tabs" @tab-click="handleClick">

                <el-tab-pane label="待办巡查" name="1">
                    <div class="timeline">
                        <el-timeline style="max-width: 600px">
                            <el-timeline-item v-for="item in toDailyCheckList" :key="item.id"
                                :timestamp="item.deadlineDate" placement="top">
                                <el-card @click="openCheckDrawer(item)" style="width: 90%; padding: 0 10px">
                                    <h1>设备名称：{{ item.deviceName }}</h1>
                                    <p>设备编号：{{ item.deviceNo }}</p>
                                    <p>所在厂区：{{ item.areaName }}</p>
                                </el-card>
                            </el-timeline-item>
                            <el-timeline-item timestamp="9999/12/30" hide-timestamp placement="top">
                                没有更多了
                            </el-timeline-item>
                        </el-timeline>
                    </div>
                </el-tab-pane>
                <el-tab-pane label="待办修检" name="2">
                    <div class="timeline">
                        <el-timeline style="max-width: 600px">
                            <el-timeline-item v-for="item in toFix" :key="item.id" :timestamp="item.deadlineDate"
                                placement="top">
                                <el-card @click="openFixDrawer(item)" style="width: 90%; padding: 0 10px">
                                    <h4>设备名称：{{ item.deviceName }}</h4>
                                    <p>设备编号：{{ item.deviceNo }}</p>
                                    <p>所在厂区：{{ item.areaName }}</p>
                                    <p>故障信息：{{ item.checkNote }}</p>
                                </el-card>
                            </el-timeline-item>
                            <el-timeline-item timestamp="9999/12/30" hide-timestamp placement="top">
                                没有更多了
                            </el-timeline-item>
                        </el-timeline>
                    </div>
                </el-tab-pane>

            </el-tabs>
        </el-card>
        <el-card class="tableCard">
            <el-table :data="tableData" border height="76vh">
                <el-table-column prop="deviceId" label="id" v-if="show" />
                <el-table-column prop="deviceName" label="设备名称" />
                <el-table-column prop="deviceNo" label="设备编号" />
                <el-table-column prop="typeName" label="类型" />
                <el-table-column prop="deviceStatus" label="状态">
                    <template #default="scope">
                        <el-tag v-if="scope.row.deviceStatus == 1" type="success" disable-transitions>
                            <el-icon>
                                <SuccessFilled />
                            </el-icon> 正常
                        </el-tag>
                        <el-tag v-else-if="scope.row.deviceStatus == 2" type="warning" disable-transitions>
                            <el-icon>
                                <WarnTriangleFilled />
                            </el-icon> 故障
                        </el-tag>
                        <el-tag v-else-if="scope.row.deviceStatus == 3" type="primary" disable-transitions>
                            <el-icon>
                                <AlarmClock />
                            </el-icon> 临期
                        </el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="expirationDate" label="有效期至" sortable />
                <el-table-column prop="period" label="检查周期" />
                <el-table-column prop="areaName" label="所在厂区" />
                <el-table-column align="center" label="更多内容">
                    <template #default="scope">
                        <el-button link type="primary" @click.prevent="detailDevice(scope.row.deviceId)">
                            <el-icon>
                                <Postcard />
                            </el-icon>
                        </el-button>
                    </template>
                </el-table-column>
            </el-table>
        </el-card>
    </div>


    <el-drawer v-model="checkDrawer">
        <template #header>
            <h1>待办巡查</h1>
        </template>
        <template #default>
            <el-descriptions border column="2" label-width="80px">
                <el-descriptions-item label="设备">{{ checkDrawerItem.deviceName }}</el-descriptions-item>
                <el-descriptions-item label="设备编号">{{ checkDrawerItem.deviceNo }}</el-descriptions-item>
                <el-descriptions-item label="厂区" :span="2">{{ checkDrawerItem.areaName }}</el-descriptions-item>
                <el-descriptions-item label="厂区地址" :span="2">{{ checkDrawerItem.areaPosition }}</el-descriptions-item>
            </el-descriptions>
            <p>请在 <el-tag size="large" effect="plain">{{ checkDrawerItem.deadlineDate }}</el-tag> 前完成该设备的检查</p>
            <el-divider />
            <el-radio-group v-model="checkRadio">
                <el-radio value="1" size="large">正常运行</el-radio>
                <el-radio value="2" size="large">故障登记</el-radio>
                <el-radio value="3" size="large">临期登记</el-radio>
            </el-radio-group>
            <div v-if="checkRadio == 2">
                <div class="text">请填写故障信息</div>
                <el-input v-model="submitForm.checkNote" :rows="5" type="textarea"></el-input>
            </div>
        </template>
        <template #footer>
            <div style="flex: auto">
                <el-button @click="cancelClick">取消</el-button>
                <el-button type="primary" @click="confirmClick(checkRadio, checkDrawerItem)">提交</el-button>
            </div>
        </template>
    </el-drawer>

    <el-drawer v-model="fixDrawer">
        <template #header>
            <h1>检修待办</h1>
        </template>
        <template #default>
            <el-descriptions border column="2" label-width="80px">
                <el-descriptions-item label="设备">{{ fixDrawerItem.deviceName }}</el-descriptions-item>
                <el-descriptions-item label="设备编号">{{ fixDrawerItem.deviceNo }}</el-descriptions-item>
                <el-descriptions-item label="厂区" :span="2">{{ fixDrawerItem.areaName }}</el-descriptions-item>
                <el-descriptions-item label="厂区地址":span="2">{{ fixDrawerItem.areaPosition }}</el-descriptions-item>
            </el-descriptions>
            <p>请在 <el-tag size="large" effect="plain">{{ fixDrawerItem.deadlineDate }}</el-tag> 前完成该设备的修理</p>
            <el-divider />
            <el-descriptions border column="1">
                <el-descriptions-item label="登记时间">{{ renderTime(fixDrawerItem.create_time) }}</el-descriptions-item>
                <el-descriptions-item label="故障信息">{{ fixDrawerItem.checkNote }}</el-descriptions-item>
            </el-descriptions>
            <el-divider />
        </template>
        <template #footer>
            <div style="flex: auto">
                <el-button @click="fixCancelClick">取消</el-button>
                <el-button type="primary" @click="fixConfirmClick(fixDrawerItem)">完成俢检</el-button>
            </div>
        </template>
    </el-drawer>

</template>

<script setup>
import { ref, reactive, onBeforeMount, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import userApi from "../../api/api";
import { ElMessage } from 'element-plus';

const route = useRoute();

const checkDrawer = ref(false);
const fixDrawer = ref(false);

const checkDrawerItem = ref();
const fixDrawerItem = ref();
const checkRadio = ref('1')
const logFixRes = ref();
const logNextCheckRes = ref();
const logExpRes = ref();
const finishCheckRes = ref();

let finishList = ref([]);
let toDailyCheckList = ref([]);
let toFix = ref([]);
let tableData = ref([]);
let userId = ref();

const tabsValue = ref('1');
const submitForm = reactive({
    checkId: '',
    deviceId: '',
    userName: '',
    checkArea: '',
    checkNote: '',
    checkRadio: '1',
})
const checkPara = reactive({
    checkStatus: 0,//未完成1 完成2
    checkType: 0,//巡检1 修理2
    userId: ''
})
onBeforeMount(async () => {
    if (null != route.query.userId) {
        checkPara.userId = route.query.userId;
        userId.value = route.query.userId;
        sessionStorage.setItem("userId", route.query.userId);
    }
    if (null == route.query.userId) {
        checkPara.userId = sessionStorage.getItem("userId");
        userId.value = sessionStorage.getItem("userId");
    }


    const userNameRes = await userApi.getUserName({ userId: userId.value });
    submitForm.userName = userNameRes.data.userName;
    console.log(" userNameRes.userName " + userNameRes.data.userName)

    console.log(" submitForm.userName " + submitForm.userName)
    getDeviceListByArea({ managerId: checkPara.userId });
})
onMounted(() => {
    getToDailyCheckList();
    getCheckFinishList();
    getToFixList();
})
const detailDevice = (deviceId) => {
    router.push({ path: '/device/detail', query: { deviceId: deviceId } });
}
const getDeviceListByArea = async (managerId) => {
    const res = await userApi.getDeviceListByArea(managerId);
    tableData.value = res.data.data;
}
const getToDailyCheckList = async () => {
    checkPara.checkStatus = 1;
    checkPara.checkType = 1;
    const res = await userApi.getCheckList(checkPara);
    console.log(res.data.data);
    toDailyCheckList.value = res.data.data;
}
const getCheckFinishList = async () => {
    checkPara.checkType = 0;
    checkPara.checkStatus = 2;
    const res = await userApi.getCheckList(checkPara);
    console.log(res.data.data);

    finishList.value = res.data.data;
}
const getToFixList = async () => {
    checkPara.checkStatus = 1;
    checkPara.checkType = 2;
    const res = await userApi.getCheckList(checkPara);
    console.log(res.data.data);

    toFix.value = res.data.data;
}

const openCheckDrawer = (item) => {
    checkDrawer.value = true;
    checkDrawerItem.value = item;
    submitForm.checkArea = checkDrawerItem.value.areaName;
    console.log(checkDrawerItem.value);
}
const openFixDrawer = (item) => {
    fixDrawer.value = true;
    fixDrawerItem.value = item;
    submitForm.checkArea = fixDrawerItem.value.areaName;
    console.log(fixDrawerItem.value);
}
const confirmClick = async (checkRadio, checkDrawerItem) => {

    submitForm.checkId = checkDrawerItem.checkId;
    submitForm.deviceId = checkDrawerItem.deviceId;
    
    if (checkRadio == 2) {
        if (submitForm.checkNote==''||submitForm.checkNote==null) {
        ElMessage.error("请输入故障信息");
        return;
      }
        //故障 设置故障标签
        logFixRes.value = await userApi.logFix(submitForm);
        submitForm.checkNote = '完成例行检查，登记故障信息：' + submitForm.checkNote;
        finishCheckRes.value = await userApi.finishCheck(submitForm);
    } else if (checkRadio == 1) {
        //正常 一周期后进行巡查
        logNextCheckRes.value = await userApi.logNextCheck(submitForm);
        submitForm.checkNote = '例行检查正常';
        finishCheckRes.value = await userApi.finishCheck(submitForm);
    }
    else if (checkRadio == 3) {
        //临期 
        submitForm.checkNote = '设备临期，应关闭该设备';
        logExpRes.value = await userApi.logExp(submitForm);
        submitForm.checkNote = '完成例行检查，登记临期信息';
        finishCheckRes.value = await userApi.finishCheck(submitForm);
    }

    if (finishCheckRes.value != null) {
        if (finishCheckRes.value.data.finishCheck) {
            if (logFixRes.value != null) {
                if (logFixRes.value.data.logFix == 1) {
                    ElMessage.success("登记故障信息成功");
                }
            } else if (logNextCheckRes.value != null) {
                if (logNextCheckRes.value.data.logNextCheck == 1) {
                    ElMessage.success("登记正常信息成功");
                }
            } else if (logExpRes.value != null) {
                if (logExpRes.value.data.logExp == 1) {
                    ElMessage.success("登记临期信息成功");
                }
            }
            checkDrawer.value = false;
            getToDailyCheckList();
            getCheckFinishList();
            getToFixList();
            getDeviceListByArea({ managerId: checkPara.userId });

        } else {
            ElMessage.error("登记信息失败");
        }
    } else {
        ElMessage.error("服务器内部错误");
    }

}
const fixConfirmClick = async (fixDrawerItem) => {
    submitForm.checkId = fixDrawerItem.checkId;
    submitForm.deviceId = fixDrawerItem.deviceId;

    // submitForm.checkRadio=1;

    //正常  完成fix条目
    submitForm.checkNote = '完成故障检修：' + fixDrawerItem.checkNote;
    const finishFixRes = await userApi.finishCheck(submitForm);
    console.log(finishFixRes);

    //记录下一次巡检
    submitForm.checkNote = '';
    const logNextCheckRes = await userApi.logNextCheck(submitForm);
    console.log(logNextCheckRes);


    if (finishFixRes.data != null && logNextCheckRes.data != null) {
        if (finishFixRes.data.finishCheck == 1 && logNextCheckRes.data.logNextCheck == 1) {
            if (finishFixRes.data.finishCheck == 1 && logNextCheckRes.data.logNextCheck == 1) {
                ElMessage.success("检修完成登记成功");
            } else {
                ElMessage.warning("登记失败");
            }
            fixDrawer.value = false;
            getToDailyCheckList();
            getCheckFinishList();
            getToFixList();
            getDeviceListByArea({ managerId: checkPara.userId });

        }
    } else {
        ElMessage.error("服务器内部错误");
    }
}

function fixCancelClick() {
    fixDrawer.value = false;
}
function cancelClick() {
    checkDrawer.value = false;
}
function renderTime(date) {
    var newdate = new Date(date).toJSON();
    return new Date(+new Date(newdate) + 8 * 3600 * 1000).toISOString().replace(/T/g, ' ').replace(/\.[\d]{3}Z/, '')
}
</script>

<style scoped>
.body {
    display: flex;
}

.timeline {
    margin-top: 10px;
    height: 70vh;
    overflow-y: auto
}

.timeline::-webkit-scrollbar {
    width: 5px;
    height: 10px;
    background-color: #f5f5f5;
}

/* 滚动条thumb(滑块)样式 */
.timeline::-webkit-scrollbar-thumb {
    width: 5px;
    height: 10px;
    border-radius: 50px;
    background-color: #dbdbdb;
}

/* 滚动条hover状态下thumb(滑块)样式 */
.timeline::-webkit-scrollbar-thumb:hover {
    background-color: #cacaca;
}

/* 滚动条上下箭头样式 */
.timeline::-webkit-scrollbar-button {
    background-color: #e3e3e3;
    display: none;
}


.tabsCard {
    width: 40vw;
    height: 87vh;

}

.tableCard {
    width: 50vw;
    height: 87vh;
    margin-left: 10px;
}

.text {
    margin-top: 20px;
    margin-bottom: 10px;
}
</style>