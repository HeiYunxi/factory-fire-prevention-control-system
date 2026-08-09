<template>
    <el-card>
        <template #header>
            <el-page-header @click="router.go(-1)"></el-page-header>
        </template>
        <el-descriptions title="设备信息" border>
            <el-descriptions-item label="设备名称">{{ DeviceData.deviceName }}</el-descriptions-item>
            <el-descriptions-item label="设备信息">{{ DeviceData.deviceInfo }}</el-descriptions-item>
            <el-descriptions-item label="设备编号">{{ DeviceData.deviceNo }}</el-descriptions-item>
            <el-descriptions-item label="启用状态">
                <el-tag v-if="DeviceData.initiation == 1" type="info" disable-transitions>
                    <el-icon>
                        <WarnTriangleFilled />
                    </el-icon> 设备停用
                </el-tag>
                <el-tag v-else-if="DeviceData.initiation == 2" type="success" disable-transitions>
                    <el-icon>
                        <SuccessFilled />
                    </el-icon> 设备启用
                </el-tag></el-descriptions-item>
            <el-descriptions-item label="设备当前状态">
                <el-tag v-if="DeviceData.initiation == 1 && DeviceData.deviceStatus == 2" type="info"
                    disable-transitions>
                    <el-icon>
                        <WarnTriangleFilled />
                    </el-icon> 关闭 故障
                </el-tag>
                <el-tag v-else-if="DeviceData.initiation == 1 && DeviceData.deviceStatus == 1" type="info"
                    disable-transitions>
                    关闭 正常
                </el-tag>
                <el-tag v-else-if="DeviceData.initiation == 1 && DeviceData.deviceStatus == 3" type="info"
                    disable-transitions>
                    关闭 临期
                </el-tag>
                <el-tag v-else-if="DeviceData.deviceStatus == 1" type="success" disable-transitions>
                    <el-icon>
                        <SuccessFilled />
                    </el-icon> 正常
                </el-tag>
                <el-tag v-else-if="DeviceData.deviceStatus == 2" type="warning" disable-transitions>
                    <el-icon>
                        <WarnTriangleFilled />
                    </el-icon> 故障
                </el-tag>
                <el-tag v-else-if="DeviceData.deviceStatus == 3" type="primary" disable-transitions>
                    <el-icon>
                        <AlarmClock />
                    </el-icon> 临期
                </el-tag>
            </el-descriptions-item>
            <!-- <el-descriptions-item label="设备截止日期">{{ DeviceData.expirationDate }}</el-descriptions-item>        -->
        </el-descriptions>

        <el-table :data="tableData" border class="table">
            <el-table-column prop="checkId" label="id" v-if="show" />
            <el-table-column prop="checkType" label="检查类型">
                <template #default="scope">
                    <el-text v-if="scope.row.checkType == 1" type="primary">
                        日常巡检
                    </el-text>
                    <el-text v-else-if="scope.row.checkType == 2" type="warning">
                        故障维修
                    </el-text>
                    <el-text v-else-if="scope.row.checkType == 3" type="danger">
                        临期登记
                    </el-text>
                </template>
            </el-table-column>
            <el-table-column prop="checkNote" label="记录信息" />

            <el-table-column prop="checkStatus" label="检查状态">
                <template #default="scope">
                    <el-tag v-if="scope.row.checkStatus == 1" type="primary" disable-transitions>
                        <el-icon>
                            <Clock />
                        </el-icon> 未完成
                    </el-tag>
                    <el-tag v-else-if="scope.row.checkStatus == 2" type="success" disable-transitions>
                        <el-icon>
                            <SuccessFilled />
                        </el-icon> 已完成
                    </el-tag>
                    <el-tag v-else-if="scope.row.checkStatus == 3" type="primary" disable-transitions>
                        <el-icon>
                            <AlarmClock />
                        </el-icon> 临期关闭
                    </el-tag>
                </template>
            </el-table-column>
            <el-table-column prop="create_time" label="记录时间" :formatter="formatDate" />
            <el-table-column prop="finishDate" label="检查完成日期" />
            <el-table-column prop="deadlineDate" label="截至日期" />
            <el-table-column prop="checkArea" label="检查所在厂区" />
            <el-table-column prop="userName" label="检查员" />



        </el-table>
    </el-card>
</template>

<script setup>
import userApi from "../../api/api";
import { useRoute, useRouter } from 'vue-router'
import { onBeforeMount, reactive, ref } from "vue";
const route = useRoute();
const router = useRouter();

let deviceId = ref();


let tableData = ref([]);//设备检查记录
let DeviceData = reactive({//设备信息
    deviceName: '',
    deviceNo: '',
    deviceInfo: '',
    deviceStatus: '',
    initiation: '',
    expirationDate: '',
    create_time: '',
})

onBeforeMount(async () => {
    if (null != route.query.deviceId) {
        deviceId.value = route.query.deviceId;
    }
    if (null == route.query.deviceId) {
        deviceId.value = sessionStorage.getItem("deviceId");
    }

    getDevice({ deviceId: deviceId.value });
    getDeviceCheckLog({ deviceId: deviceId.value });
})

const getDevice = async (deviceId) => {
    const res = await userApi.getDevice(deviceId);
    DeviceData.deviceName = res.data.data.deviceName;
    DeviceData.deviceInfo = res.data.data.deviceInfo;
    DeviceData.deviceNo = res.data.data.deviceNo;
    DeviceData.deviceStatus = res.data.data.deviceStatus;
    DeviceData.initiation = res.data.data.initiation;
    DeviceData.expirationDate = res.data.data.expirationDate;
}
const getDeviceCheckLog = async (deviceId) => {
    const res = await userApi.getDeviceCheckLog(deviceId);
    tableData.value = res.data.data;
    console.log(res);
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
</script>

<style scoped>
.table {
    margin-top: 15px;
    height: 570px;
}
</style>