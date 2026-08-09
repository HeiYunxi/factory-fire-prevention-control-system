import http from '../utils/http.js'


//----------------------------------------User----------------------------------------
const signIn = (data) => {
    return http.post("/user/signIn", data);
};
const signUp = (data) => {
    return http.post("/user/saveUserInfo", data);
};
const signUpCheck = (data) => {
    return http.post("/user/signUpCheck", data);
};
const getUserMenu = (data) => {
    return http.post("/user/getUserMenu", data);
};
const getUserList = (data) => {
    return http.post("/user/list", data);
};
const saveUser = (data) => {
    return http.post("/user/saveUserInfo", data);
};
const updateUser = (data) => {
    return http.post("/user/update", data);
};
const delUser = (data) => {
    return http.post("/user/delete", data);
};
const getUserDetail = (data) => {
    return http.post("/user/detail", data);
};
const getAreaManager = () => {
    return http.post("/user/getAreaManager");
};
const getUserName = (data) => {
    return http.post("/user/getUserName",data);
};
const avatarUpload = (data) => {
    return http.post("/Files/avatarUpload",data);
};
//----------------------------------------Role----------------------------------------
const getRoleMap = (data) => {
    return http.post("/role/roleList", data);
};
const getUserRole = (data) => {
    return http.post("/role/userRoleList", data);
};
const saveUserRole = (data) => {
    return http.post("/role/saveUserRole", data);
};
const getRoleList = (data) => {
    return http.post("/role/list", data);
};
const saveRole = (data) => {
    return http.post("/role/saveRoleInfo", data);
};
const updateRole = (data) => {
    return http.post("/role/update", data);
};
const getRoleDetail = (data) => {
    return http.post("/role/detail", data);
};
//查询某个角色下的用户ID
const getRoleUserList = (data) => {
    return http.post("/role/getRoleUserList", data);
};
//获取当前roleId的所有用户账号、姓名、角色名
const getUserByRole = (data) => {
    return http.post("/role/getUserByRole", data);
};
//----------------------------------------Menu----------------------------------------
const getMenuAll = () => {
    return http.get("/menu/getMenuAll");
};
const getRoleMenu = (data) => {
    return http.post("/menu/getRoleMenu", data);
};
const saveRoleMenu = (data) => {
    return http.post("/menu/saveRoleMenu", data);
};
const getMenuList = (data) => {
    return http.post("/menu/list", data);
};
const updateMenu = (data) => {
    return http.post("/menu/update", data);
};
const delMenu = (data) => {
    return http.post("/menu/delete", data);
};
const saveMenu = (data) => {
    return http.post("/menu/saveMenuInfo", data);
};
const getMenuDetail = (data) => {
    return http.post("/menu/detail", data);
};

//----------------------------------------Area----------------------------------------

const getAreaList = (data) => {
    return http.post("/area/list", data);
};
const saveArea = (data) => {
    return http.post("/area/add", data);
};
const updateArea = (data) => {
    return http.post("/area/update", data);
};
const deleteArea = (data) => {
    return http.post("/area/delete", data);
};
const getAreaOptList= (data) => {
    return http.get("/area/getAreaOptList", data);
};
const getAreaAndManagerByAreaId= (data) => {
    return http.post("/area/getAreaAndManagerByAreaId",data);
};
//----------------------------------------Device----------------------------------------

const saveDevice = (data) => {
    return http.post("/device/add", data);
};
const updateDevice = (data) => {
    return http.post("/device/update", data);
};
const deleteDevice = (data) => {
    return http.post("/device/delete", data);
};
const getDeviceList = (data) => {
    return http.post("/device/getDeviceList", data);
};
const saveDeviceArea = (data) => {
    return http.post("/device/saveDeviceArea", data);
};
const deleteDeviceArea = (data) => {
    return http.post("/device/deleteDeviceArea", data);
};
const  getDeviceListByArea = (data) => {
    return http.post("/device/getDeviceListByArea", data);
};
const getDevice = (data) => {
    return http.post("/device/detail", data);
};
const getDeviceById = (data) => {
    return http.post("/device/getDeviceById", data);
};
//----------------------------------------DeviceType----------------------------------------
const saveDeviceType = (data) => {
    return http.post("/deviceType/add", data);
};
const getDeviceType = (data) => {
    return http.post("/deviceType/detail", data);
};
const updateDeviceType = (data) => {
    return http.post("/deviceType/update", data);
};
const deleteDeviceType = (data) => {
    return http.post("/deviceType/delete", data);
};
const getTypeList = (data) => {
    return http.post("/deviceType/getTypeList", data);
};



const getCheckList = (data) => {
    return http.post("/check/list", data);
};
const logFix = (data) => {
    return http.post("/check/logFix", data);
};
const logExp =(data)=>{
     return http.post("/check/logExp", data);
}
const finishCheck = (data) => {
    return http.post("/check/finishCheck", data);
};
const logNextCheck = (data) =>{
    return http.post("/check/logNextCheck", data);
}
const getDeviceCheckLog = (data) =>{
    return http.post("/check/getDeviceCheckLog", data);
}
//----------------------------------------News----------------------------------------

const getMainNewsList = () => {
    return http.get("/news/getMainNewsList");
};
const loadMainNewsList = (data) => {
    return http.post("/news/loadMainNewsList",data);
};
const getNewsList = (data) => {
    return http.post("/news/getNewsList", data);
};
const saveNewsInfo = (data) => {
    return http.post("/news/saveNewsInfo", data);
};
const saveImgUrl = (data) => {
    return http.post("/news/saveImgUrl", data);
};
const saveAttachmentUrl = (data) => {
    return http.post("/news/saveAttachmentUrl", data);
};
const updateNewsInfo = (data) => {
    return http.post("/news/updateNewsInfo", data);
};

const deleteNews = (data) => {
    return http.post("/news/delete", data);
};
const imgUpload = (data) => {
    return http.post("/Files/imgUpload", data);
};
const getNewsDetail = (data) => {
    return http.post("/news/getNewsDetail", data);
};
const publishNews= (data) => {
    return http.post("/news/publishNews", data);
};
const getNewsData = (data) => {
    return http.post("/news/getNewsData",data );
}
const getNewsLineData = (data) => {
    return http.post("/news/getNewsLineData",data );
}

const detectUpload= (data) => {
    return http.post("/Files/detectUpload", data);
};
const detect= (data) => {
    return http.post("/detector/detect", data);
};
const getDetectDetail= (data) => {
    return http.post("/detector/detail", data);
};
const getDetectList= (data) => {
    return http.post("/detector/list", data);
};

const getDetectMainList= () => {
    return http.get("/detector/getDetectMainList");
};

const getUserNum = () => {
    return http.get("/data/getUserNum");
}
const getBarData = () => {
    return http.get("/data/getBarData");
}

const getPieData = () => {
    return http.get("/data/getPieData");
}

const getColumnarData = () => {
    return http.get("/data/getColumnarData" );
}

const getLineData = () => {
    return http.get("/data/getLineData" );
}
const getLineData2 = () => {
    return http.get("/data/getLineData2" );
}


export default {
    signIn,     //登录
    signUp,      //注册
    signUpCheck, //注册检查--验证是否有重复账号
    getUserList, 
    saveUser, 
    delUser, 
    getUserDetail,
    updateUser, 
    getUserMenu, //获取当前User的菜单
    getAreaManager, //获取AreaManager用户ID和用户名
    getUserName,//获取用户姓名
    avatarUpload,

    getRoleMap, 
    getUserRole, 
    saveUserRole, 
    saveRole,
    getRoleDetail,
    getRoleList,
    updateRole,
    getRoleUserList,
    getUserByRole,

    getMenuAll,
    getRoleMenu,
    saveRoleMenu,
    getMenuList,
    
    delMenu,
    getMenuDetail,
    updateMenu,
    saveMenu,
    
    getAreaList,
    saveArea,
    updateArea,
    deleteArea,
    getAreaAndManagerByAreaId,

    saveDevice,
    updateDevice,
    deleteDevice,
    getDeviceList,
    saveDeviceArea,
    deleteDeviceArea,
    getDeviceListByArea,
    getDevice,
    getDeviceById,

    saveDeviceType,
    getDeviceType,
    updateDeviceType,
    deleteDeviceType,
    getTypeList,

    getCheckList,
    logFix,
    logExp,
    finishCheck,
    logNextCheck,
    getDeviceCheckLog,

    getMainNewsList,//初次加载新闻主页列表
    loadMainNewsList,//加载新闻主页列表，前端无限滚动，每次获取10条，newsId、title、Author、img...
    getNewsList,
    saveNewsInfo,
    updateNewsInfo,
    deleteNews,
    saveAttachmentUrl,
    imgUpload,//上传封面图片
    saveImgUrl,//保存封面图片url
    getNewsDetail,
    publishNews,//发布新闻（更改发布状态status）
    getNewsData,
    getNewsLineData,

    detectUpload,
    detect,
    getDetectDetail,
    getDetectList,
    getAreaOptList,//获取AreaID和Name 下拉列表
    getDetectMainList,

    getUserNum,
    getBarData,
    getPieData,
    getColumnarData,
    getLineData,
    getLineData2,
    
}