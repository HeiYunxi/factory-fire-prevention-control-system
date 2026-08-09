<template>
    <div>
        <el-dialog title="添加用户" v-model="dialogVisible" @close="resetForm()">
            <el-form :model="userAddDetail" :rules="rules" ref="userAddFormRef">

                <el-form-item prop="account" label="账&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;号:">
                    <el-input v-model="userAddDetail.account" style="width:300px" placeholder="请输入账号"
                        class="input-with-select"></el-input>
                </el-form-item>

                <el-form-item prop="userName" label="用户姓名:">
                    <el-input v-model="userAddDetail.userName" style="width:300px" placeholder="请输入姓名"
                        class="input-with-select"></el-input>
                </el-form-item>

                <el-form-item prop="phone" label="手机号码:">
                    <el-input v-model="userAddDetail.phone" style="width:300px" placeholder="请输入手机号"
                        class="input-with-select"></el-input>
                </el-form-item>

                <el-form-item prop="email" label="电子邮箱:">
                    <el-input v-model="userAddDetail.email" style="width:300px" placeholder="请输入邮箱"
                        class="input-with-select"></el-input>
                </el-form-item>

                <el-form-item prop="password" label="密&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;码:">
                    <el-input v-model="userAddDetail.password" type="password" style="width:300px"
                        placeholder="请输入密码"></el-input>
                </el-form-item>

                <el-form-item prop="verifyPwd" label="确认密码:">
                    <el-input v-model="userAddDetail.verifyPwd" type="password" style="width:300px"
                        placeholder="请确认密码"></el-input>
                </el-form-item>
                <el-button type="primary" @click="onSubmit()">保存</el-button>
                <el-button type="primary" @click="resetForm()">重置</el-button>
            </el-form>
        </el-dialog>
    </div>
</template>

<script setup>
import { onBeforeMount, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from "element-plus";
import userApi from "../api/api";

const router = useRouter();
const userAddDetail = reactive({
    userId: '', userName: '', account: '', email: '', password: '', phone: '',verifyPwd:''
})

onBeforeMount(async () => {
    userAddDetail.userName = '';
    userAddDetail.account = '';
    userAddDetail.password = '';
    userAddDetail.email = '';
    userAddDetail.phone = '';
})

const userAddFormRef = ref();
const verifyPwd = () => {
    return (rule, value, callback) => {
        if (value !== userAddDetail.password && userAddDetail.password !== '') {
            callback(new Error('两次输入密码不一致!'))
        }
        else {
            callback()
        }
    }
}
const rules = reactive({
    account: [{ required: true, message: "账号不能为空", trigger: "change" },
    {
        validator: async function (rule, value, callback) {
            console.log(value)
            let res = await userApi.signUpCheck({ account: value });
            console.log(res)

            console.log(res.data)

            if (res.data != null) {
                if (res.data) {
                    if (res.data.data == 0) {
                        callback(new Error("该账号已注册"));
                    }
                }
            } else {
                callback();
            }
        },
        trigger: "change"
    }],
    userName: [{ required: true, message: "姓名不能为空", trigger: "blur" }],
    password: [{ required: true, message: "密码不能为空", trigger: "blur" },
    {
            type: 'string',
            message: '密码不能包含空格',
            trigger: 'blur',
            transform(value) {
                if (value && value.indexOf(' ') === -1) {
                    return value
                } else {
                    return false
                }
            }
        },
        {
            trigger: 'blur',
            validator: (rule, value, callback) => {
                var passwordreg = /(?=.*\d)(?=.*[a-zA-Z])(?=.*[^a-zA-Z0-9]).{6,16}/
                if (!passwordreg.test(value)) {
                    callback(new Error('密码必须由数字、字母、特殊字符组合,请输入6-16位'))
                } else {
                    callback()
                }
            }
        }],
    phone: [
        { required: true, message: "请输入手机号码", trigger: "blur" },
        {
            validator: function (rule, value, callback) {
                if (/^1[34578]\d{9}$/.test(value) == false) {
                    callback(new Error("手机号格式错误"));
                } else {
                    callback();
                }
            },
            trigger: "change"
        }
    ],
    email: [
        { required: true, message: "请输入邮箱", trigger: "blur" },
        {
            validator: function (rule, value, callback) {
                if (
                    /^\w{1,64}@[a-z0-9\-]{1,256}(\.[a-z]{2,6}){1,2}$/i.test(value) == false
                ) {
                    callback(new Error("邮箱格式错误"));
                } else {
                    callback();
                }
            },
            trigger: "change"
        }
    ],
    verifyPwd: [
        { required: true, message: "请确认密码", trigger: "change" },
        {
            trigger: "change", validator: verifyPwd()
        }
    ]
});

const onSubmit = () => {
    if (!userAddFormRef) return;
    userAddFormRef.value.validate(async (valid) => {
        if (valid) {
            const res = await userApi.saveUser(userAddDetail);

            if (res.data != null) {
                if (res.data) {
                    if (res.data.data == 0) {
                        ElMessage.error("该账号已注册");
                    } else {
                        ElMessage.info("新增用户成功");
                    }
                } else {
                    ElMessage.error("新增失败");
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

    if (!userAddFormRef) return;
    userAddFormRef.value.resetFields();
};

const dialogVisible = ref(false)

const showUserAddDialog = () => {
    dialogVisible.value = true
}

const closeUserAddDialog = () => {
    dialogVisible.value = false
}

//定义暴露出去的函数和变量
defineExpose({
    showUserAddDialog, dialogVisible, closeUserAddDialog,
})
</script>



<style scoped></style>
