<template>
    <div>
        <el-dialog title="添加类别" v-model="typeDialogVisible" @close="resetForm()">
            <el-form :model="deviceType" ref="formRef" :rules="rules">

                <el-form-item prop="typeName" label="类别名称:">
                    <el-input v-model="deviceType.typeName" placeholder="请输入类别名称"></el-input>
                </el-form-item>

                <el-form-item prop="description" label="类别描述:">
                    <el-input v-model="deviceType.description" placeholder="请填写类别描述"></el-input>
                </el-form-item>


                <el-button type="primary" @click="onSubmit()">保存</el-button>
                <el-button type="primary" @click="resetForm()">重置</el-button>
            </el-form>
        </el-dialog>
    </div>

</template>

<script setup>
import { ref, reactive, onBeforeMount } from 'vue'
import { ElDialog,ElMessage } from 'element-plus'

import userApi from "../api/api";


const formRef = ref();
const deviceType = reactive({
    typeName: '', description: ''
})
const rules = reactive({
    typeName: [{ required: true, message: "请填写设备类型名", trigger: "blur" }],
    description: [{ required: true, message: "请填写设备类型描述", trigger: "blur" }],
});
onBeforeMount(async () => {
    deviceType.typeName = '';
    deviceType.description = '';
})


const onSubmit = () => {
    if (!formRef) return;
    formRef.value.validate(async (valid) => {
        if (valid) {
            const res = await userApi.saveDeviceType(deviceType);
            
            console.log(res.data.data);

            if (res.data != null) {
                console.log(res.data.data);

                if (res.data.data == 0) {
                    ElMessage.error("设备类型创建重复");
                } else {
                    if (res.data) {
                        ElMessage.success("设备类型创建成功");
                    } else {
                        ElMessage.error("设备类型创建失败");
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


const typeDialogVisible = ref(false)

const showTypeDialog = () => {
    typeDialogVisible.value = true
}

const closeTypeDialog = () => {
    typeDialogVisible.value = false
}

//定义暴露出去的函数和变量
defineExpose({
    showTypeDialog, typeDialogVisible, closeTypeDialog,
})
</script>



<style scoped></style>
