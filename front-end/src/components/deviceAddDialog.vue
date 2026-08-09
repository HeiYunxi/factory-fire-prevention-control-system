<template>
    <div>
        <el-dialog title="添加设备" v-model="dialogVisible" @close="resetForm()">
            <el-form :model="addForm" ref="formRef" :rules="rules">

                <el-form-item prop="deviceName" label="设备名称:">
                    <el-input v-model="addForm.deviceName" placeholder="请输入设备名称"></el-input>
                </el-form-item>
                <el-form-item prop="deviceNo" label="设备编号:">
                    <el-input v-model="addForm.deviceNo" placeholder="请输入设备编号"></el-input>
                </el-form-item>
                <el-form-item prop="deviceInfo" label="设备描述:">
                    <el-input v-model="addForm.deviceInfo" placeholder="请填写设备描述"></el-input>
                </el-form-item>

                <el-form-item prop="typeId" label="设备类型:">
                    <el-select v-model="addForm.typeId" filterable placeholder="请选择设备类型">
                        <el-option v-for="item in typeList" :key="item.deviceTypeId" :label="item.typeName"
                            :value="item.deviceTypeId" />
                    </el-select>
                </el-form-item>

                <el-form-item prop="period" label="检查周期:">
                    <el-space>
                        <el-input-number v-model="addForm.period_month" :min="0">
                            <template #suffix>
                                <span>月</span>
                            </template>
                        </el-input-number>
                        <el-input-number v-model="addForm.period_day" :min="0" :max="30">
                            <template #suffix>
                                <span>日</span>
                            </template>
                        </el-input-number>
                    </el-space>
                </el-form-item>

                <el-form-item prop="expirationDate" label="有效期至:">
                    <el-date-picker v-model="addForm.expirationDate" type="date" placeholder="Pick a day"
                        :disabled-date="disabledDate" :shortcuts="shortcuts" :size="size" />
                </el-form-item>

                <el-form-item prop="enable" label="状态:">
                    <el-switch v-model="enable" style="margin-left: 24px" inline-prompt active-text="启用"
                        inactive-text="关闭" />
                </el-form-item>
                <el-form-item prop="area" label="使用厂区:" v-if="enable">
                    <el-select v-model="deviceArea.areaId" filterable placeholder="请分配使用厂区">
                        <el-option v-for="areaIdItem in areaList" :key="areaIdItem.areaId" :label="areaIdItem.areaName"
                            :value="areaIdItem.areaId" />
                    </el-select>
                </el-form-item>

                <el-button type="primary" @click="onSubmit()">保存</el-button>
                <el-button type="primary" @click="resetForm()">重置</el-button>
            </el-form>
        </el-dialog>
    </div>

</template>

<script setup>
import { ref, reactive, onMounted, onBeforeMount } from 'vue'
import { ElDialog, ElMessage } from 'element-plus'
import userApi from "../api/api";

const formRef = ref();
const enable = ref(false);
const areaId = ref();


const addForm = reactive({
    deviceName: '', deviceNo: '', deviceInfo: '', typeId: '', period_month: 0, period_day: 0, expirationDate: '', initiation: 1
});
const deviceArea = reactive({
    deviceId: '', areaId: ''
});

const rules = reactive({
    deviceName: [{ required: true, message: "请填写设备名称", trigger: "blur" }],
    deviceNo: [{ required: true, message: "请填写设备编号", trigger: "blur" }],
    deviceInfo: [{ required: true, message: "请填写设备描述", trigger: "blur" }],
    typeId: [{ required: true, message: "请选择设备类型", trigger: "blur" }],
    period: [{
        validator: function (rule, value, callback) {
            if (addForm.period_month == 0 && addForm.period_day == 0) {
                callback(new Error("请填写检查周期"));
            } else {
                callback();
            }
        },
        trigger: "change"
    }],
    expirationDate: [{ required: true, message: "请选择有效期", trigger: "blur" }],
    area: [{
        validator: function (rule, value, callback) {
            if (!deviceArea.areaId) {
                callback(new Error("请选择分配厂区"));
            } else {
                callback();
            }
        }, trigger: "blur"
    }],
});
onBeforeMount(async () => {
    addForm.deviceName = '';
    addForm.deviceNo = '';
    addForm.deviceInfo = '';
    addForm.typeId = '';
    addForm.period_month = 0;
    addForm.period_day = 0;
    addForm.expirationDate = '';
})
onMounted(() => {
    getDeviceType();
});

const typeList = ref([]);
const areaList = ref([]);
// 调用后端getTypeList方法，需要有key为typeName的map类型参数（用于设备类型卡片中的模糊查找），
// 这里需要显示所有类型，构造空input作为参数
const input = reactive({
    typeName: ''
})
const getDeviceType = async () => {
    const typeListRes = await userApi.getTypeList(input);
    const areaListRes = await userApi.getAreaOptList();
    typeList.value = typeListRes.data.data;
    areaList.value = areaListRes.data.areaList;
};

const onSubmit = () => {
    console.log(enable.value);
    if (enable.value) {
        addForm.initiation = 2;
    }
    if (!formRef) return;
    formRef.value.validate(async (valid) => {
        if (valid) {
            console.log(addForm);

            const res = await userApi.saveDevice(addForm);
            console.log(res.data);
            if (res.data != null) {
                if (res.data.data == 0) {
                    ElMessage.error("该设备已存在（设备编号重复）");
                } else {
                    if (res.data) {
                        ElMessage.success("新增设备成功");
                        deviceArea.deviceId = res.data.deviceId;
                        console.log("新增设备成功");
                        if (enable.value) {
                            const deviceAreaRes = await userApi.saveDeviceArea(deviceArea);
                            if (deviceAreaRes.data != null) {
                                if (res.data.data == 1) {
                                    ElMessage.success("设备分配成功");
                                }
                            }
                        }
                        closeDialog();

                    } else {
                        ElMessage.error("新增设备失败");
                    }
                }
            } else {
                ElMessage.error("服务器内部错误");
            }
        } else {
            return false;
        }
    });
};
const resetForm = () => {
    console.log("reset")
    if (!formRef) return;
    formRef.value.resetFields();
};

const dialogVisible = ref(false)

const showDialog = () => {
    dialogVisible.value = true
}

const closeDialog = () => {
    resetForm();
    dialogVisible.value = false;
}

//定义暴露出去的函数和变量
defineExpose({
    showDialog, dialogVisible, closeDialog,
})
</script>



<style scoped></style>
