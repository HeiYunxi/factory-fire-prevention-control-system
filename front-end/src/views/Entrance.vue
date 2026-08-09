<template>
    <div class="body-bg">
        <div class="container" id="container">

            <!-- 注册 -->
            <div class="form-container sign-up-container">
                <el-form :model="sign_up_form" ref="signUpRuleFormRef" :rules="sign_up_rules">
                    <h1>注 册</h1>
                    <el-form-item prop="account">
                        <el-input v-model="sign_up_form.account" type="text" :prefix-icon="User"
                            placeholder="账号"></el-input>
                    </el-form-item>
                    <el-form-item prop="password">
                        <el-input v-model="sign_up_form.password" type="password" :prefix-icon="Lock"
                            placeholder="密码"></el-input>
                    </el-form-item>
                    <el-form-item prop="verifyPwd">
                        <el-input v-model="sign_up_form.verifyPwd" type="password" :prefix-icon="Key"
                            placeholder="确认密码"></el-input>
                    </el-form-item>
                    <el-button @click="signUpDetail_change">注册</el-button>
                </el-form>
            </div>

            <div class="form-container sign-up-details-container">
                <el-form :model="sign_up_details_form" ref="signUpDetailsRuleFormRef" :rules="sign_up_details_rules">
                    <h1>马上就好</h1>
                    <el-form-item prop="userName">
                        <el-input v-model="sign_up_details_form.userName" type="text" :prefix-icon="Stamp"
                            placeholder="姓名"></el-input>
                    </el-form-item>
                    <el-form-item prop="phone">
                        <el-input v-model="sign_up_details_form.phone" type="text" :prefix-icon="Phone"
                            placeholder="电话号码"></el-input>
                    </el-form-item>
                    <el-form-item prop="email">
                        <el-input v-model="sign_up_details_form.email" type="text" :prefix-icon="Message"
                            placeholder="电子邮箱"></el-input>
                    </el-form-item>
                    <div>
                        <!-- <el-button>登录</el-button> -->
                        <el-button @click="onSubmit()">注册</el-button>
                    </div>
                </el-form>
            </div>

            <!-- 登录 -->
            <div class="form-container sign-in-container">
                <el-form :model="sign_in_form" ref="ruleFormRef" :rules="sign_in_rules">
                    <h1>登 录</h1>
                    <el-form-item prop="account">
                        <el-input v-model="sign_in_form.account" type="text" :prefix-icon="User"
                            placeholder="账号"></el-input>
                    </el-form-item>
                    <el-form-item prop="password">
                        <el-input v-model="sign_in_form.password" type="password" :prefix-icon="Lock"
                            placeholder="密码"></el-input>
                    </el-form-item>
                    <el-button @click="signInOnSubmit()">登录</el-button>
                </el-form>
            </div>

            <!-- overlay -->
            <div class="overlay-container">
                <div class="overlay">
                    <div class="overlay-panel overlay-left">
                        <h1>已有账号？</h1>
                        <p>请使用您的账号登录</p>
                        <el-button class="ghost" @click="signInButton_change">登录</el-button>
                    </div>
                    <div class="overlay-panel overlay-right">
                        <h1>没有账号？</h1>
                        <p>立即注册，加入我们！</p>
                        <el-button class="ghost" @click="signUpButton_change">注册</el-button>
                    </div>
                    <div class="overlay-panel overlay-right-2">
                        <h1 class="helloMsg">欢迎访问&emsp;&emsp;&emsp;&emsp;<br>工厂火灾防控系统<br><br></h1>
                        <p class="signInMsg">已有账号？请登录 ↓</p>
                        <el-button class="ghost" @click="backSignIn">登录</el-button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script setup>
import userApi from "../api/api";
import router from "../router/routes";

import { User, Lock, Stamp, Key, Phone, Message } from '@element-plus/icons-vue'
import { reactive, ref } from 'vue';
import { ElMessage } from "element-plus";


//数据
//登录
const sign_in_form = reactive({
    account: '',
    password: '',
});
const ruleFormRef = ref();
//注册
const sign_up_form = ref({
    account: '', password: '', verifyPwd: ''
})
const sign_up_details_form = reactive({
    Id: '', account: '', password: '', userName: '', phone: '', email: ''
})
const signUpRuleFormRef = ref();
const signUpDetailsRuleFormRef = ref();


//验证规则
const sign_in_rules = reactive({
    password: [{ required: true, message: "密码不能为空", trigger: "blur" }],
    account: [{ required: true, message: "账号不能为空", trigger: "blur" }],
});

const verifyPwd = () => {
    return (rule, value, callback) => {
        if (value !== sign_up_form.value.password && sign_up_form.value.password !== '') {
            callback(new Error('两次输入密码不一致!'))
        }
        else {
            callback()
        }
    }
}
const sign_up_rules = reactive({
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
    password: [
        { required: true, message: '密码不能为空', transform: value => value, trigger: 'blur' },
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
    verifyPwd: [
        { required: true, message: "请确认密码", trigger: "change" },
        {
            trigger: "change", validator: verifyPwd()
        }
    ]
});

const sign_up_details_rules = reactive({
    userName: [{ required: true, message: "用户姓名不能为空", trigger: "blur" }],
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
            trigger: "blur"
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
            trigger: "blur"
        }
    ]
});




//按钮事件
const signInOnSubmit = () => {
    if (!ruleFormRef) return;
    ruleFormRef.value.validate(async (valid) => {
        if (valid) {
            const res = await userApi.signIn(sign_in_form);

            if (res.data != null) {
                if (res.data.code == 200) {
                    sessionStorage.setItem('avatar', res.data.avatar);
                    sessionStorage.setItem('roleId', res.data.roleId);
                    router.push({ path: "/home", query: { userId: res.data.userId, userName: res.data.userName } });
                } else {
                    ElMessage.error("账号密码错误");
                }
            } else {
                ElMessage.error("服务器内部错误");
            }
        } else {
            return false;
        }
    });
};

const signUpButton_change = () => {
    const container = document.getElementById("container");
    container.classList.add('right-panel-active');
};
const signUpDetail_change = () => {
    const container = document.getElementById("container");
    if (!signUpRuleFormRef) return;
    signUpRuleFormRef.value.validate(async (valid) => {
        if (valid) {
            const res = await userApi.signUpCheck(sign_up_form.value);
            if (res.data != null) {
                if (res.data) {
                    if (res.data.data == 0) {
                        ElMessage.error("该账号已注册");
                    }
                    else {
                        // container.classList.remove('right-panel-active');
                        container.classList.add('right-panel-info-active');
                        sign_up_details_form.account = sign_up_form.value.account;
                        sign_up_details_form.password = sign_up_form.value.password;
                    }
                }
            } else {
                ElMessage.error("服务器内部错误");
            }
        }
    })
};
const signInButton_change = () => {
    const container = document.getElementById("container");
    container.classList.remove('right-panel-active');
};
const onSubmit = () => {
    if (!signUpDetailsRuleFormRef) return;
    signUpDetailsRuleFormRef.value.validate(async (valid) => {
        if (valid) {
            const res = await userApi.signUp(sign_up_details_form);

            if (res.data != null) {
                if (res.data) {
                    if (res.data.data == 0) {
                        ElMessage.error("用户注册失败,该账号已注册");
                    }
                    else {
                        ElMessage.info("用户注册成功");
                        const signInRes = await userApi.signIn(sign_up_details_form);
                        if (signInRes.data != null) {
                            if (signInRes.data.code == 200) {
                                // proxy.$commonJs.changeView('/home');
                                router.push({ path: "/home", query: { userId: signInRes.data.userId, userName: signInRes.data.userName } });
                            } else {
                                ElMessage.error("账号密码错误");
                            }
                        } else {
                            ElMessage.error("服务器内部错误");
                        }
                    }
                } else {
                    ElMessage.error("用户注册失败");
                }
            } else {
                ElMessage.error("服务器内部错误");
            }
        } else {
            return false;
        }
    });
};
const backSignIn = () => {
    const container = document.getElementById("container");
    // container.classList.remove('right-panel-active');
    container.classList.remove('right-panel-info-active');
    container.classList.remove('right-panel-active');

    // if (!signUpRuleFormRef) return;
    signUpRuleFormRef.value.resetFields();
};

</script>

<style scoped>
/*reset*/
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

.body-bg {
    /* background: #f6f5f7; */
    /* background: url("../assets/img/bg.png"); */
    background: url("../assets/img/image.png");
    /* opacity: 0.75; */
    background-size: cover;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

h1 {
    font-weight: bold;
    margin-bottom: 10px;
}


p {
    font-size: 14px;
    font-weight: 100;
    line-height: 20px;
    letter-spacing: 0.5px;
    margin: 20px 0 30px;
}

.signInMsg {
    font-size: 14px;
    font-weight: 100;
    line-height: 20px;
    letter-spacing: 0.5px;
    margin: 20px 0 0px;
}

/*container*/
.container {
    background: #fff;
    border-radius: 10px;
    box-shadow: 0 14px 28px rgba(0, 0, 0, 0.25);
    position: relative;
    overflow: hidden;
    width: 768px;
    max-width: 100%;
    min-height: 480px;
}


::v-deep .form-container .el-form {
    background-color: #ffffff;
    display: flex;
    flex-direction: column;
    padding: 10px 30px;
    height: 100%;
    justify-content: center;
    align-items: center;
    text-align: center;
}

::v-deep .el-form-item__error {
    color: var(--el-color-danger);
    font-size: 10px;
    left: 0;
    line-height: 1;
    padding-top: 0px;
    position: absolute;
    top: 90%;
}

.form-container .el-input {
    background: #ffffff;
    border: none;
    padding: 3px 0px;
    margin: 9px 0;
    width: 100%;
    height: 50px;
}

::v-deep .form-container .el-input__inner {
    padding-right: 40px;
}

.el-button {
    border-radius: 20px;
    border: 1px solid #2b9cff;
    background: #2b9cff;
    color: #fff;
    font-size: 12px;
    font-weight: bold;
    margin-top: 10px;
    padding: 20px 50px;
    letter-spacing: 3px;
    transition: transform 80ms ease-in;
}

.el-button:hover {
    background: #2bbcffe7 !important;
    color: white !important;
    font-weight: bold;
    border-color: #2bbcffe7 !important;
}

.el-button:active {
    transform: scale(0.95);
}

.el-button.ghost {
    background: transparent;
    border-color: #fff;
}

.el-button.ghost:hover {
    background: transparent !important;
    border-color: #fff !important;
}

.form-container {
    position: absolute;
    top: 0;
    height: 100%;
    transition: all 0.6s ease-out;
}

/*sign in*/
.sign-in-container {
    left: 0;
    width: 50%;
    opacity: 1;
    z-index: 2;
}

/*sign up*/
.sign-up-container {
    left: 0;
    width: 50%;
    opacity: 0;
    z-index: 1;
}

/*sign up details*/
.sign-up-details-container {
    left: 0;
    width: 50%;
    opacity: 0;
    z-index: 0;
    transform: translateX(100%);
}

/*overlay container */
.overlay-container {
    position: absolute;
    top: 0;
    left: 50%;
    width: 50%;
    height: 100%;
    overflow: hidden;
    transition: transform 0.6s ease-in-out;
    z-index: 100;
}

.overlay {
    background: #2ca0fe;
    background: linear-gradient(to right, #077bff, #2ca0fe) no-repeat 0 0/cover;
    /*渐变*/
    color: #fff;
    height: 100%;
    width: 200%;
    position: relative;
    left: -100%;
    transform: translateX(0);
    transition: transform 0.6s ease-in-out;
}

.overlay-panel {
    position: absolute;
    top: 0;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    height: 100%;
    width: 50%;
    padding: 0 40px;
    text-align: center;
    transform: translateX(0);
    transition: transform 0.6s ease-in-out;
}

.overlay-right {
    right: 0;
    opacity: 1;
    transform: translateX(0);
}

.overlay-left {
    transform: translateX(-20%);
}

.overlay-right-2 {
    right: -60%;
    z-index: -1;
    transform: translateX(-20%);
}



/*animation */
/*move sign in to right*/
.container.right-panel-active .sign-in-container {
    opacity: 0;
    transform: translateX(100%);
}

/*move overlay to left*/
.container.right-panel-active .overlay-container {
    transform: translateX(-100%);
}

/*sign-up over sign-in*/
.container.right-panel-active .sign-up-container {
    opacity: 1;
    z-index: 5;
    transform: translateX(100%);
}

/*move overlay to right*/
.container.right-panel-active .overlay {
    transform: translateX(50%);
}

.container.right-panel-active .overlay-left {
    transform: translateX(0);
}

.container.right-panel-active .overlay-right {
    transform: translateX(20%);
}




/*move sign in to right*/
.container.right-panel-info-active .sign-in-container {
    opacity: 0;
    z-index: -1;
    transform: translateX(100%);
}

/*move overlay to right*/
.container.right-panel-info-active .overlay-container {
    transform: translateX(0);
}

/*sign-up to left and hide*/
.container.right-panel-info-active .sign-up-container {
    opacity: 0;
    z-index: -1;
    transform: translateX(-20%);
}

.container.right-panel-info-active .sign-up-details-container {
    opacity: 1;
    z-index: 5;
    transform: translateX(0);
}

.container.right-panel-info-active .overlay {
    transform: translateX(0%);
}

.container.right-panel-info-active .overlay-left {
    transform: translateX(-20%);
}

.container.right-panel-info-active .overlay-right {
    opacity: 1;
    transform: translateX(100%);
}

.container.right-panel-info-active .overlay-right-2 {
    z-index: -4;
    transform: translateX(-120%);
}
</style>