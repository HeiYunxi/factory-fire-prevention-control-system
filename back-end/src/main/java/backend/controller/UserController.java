package backend.controller;

import backend.entity.Menu;
import backend.service.IAreaService;
import backend.service.IMenuService;
import backend.service.IRoleService;
import backend.utils.TokenUtil;
import com.alibaba.fastjson.JSONObject;
import backend.utils.MD5Utils;

import backend.entity.User;
import backend.service.IUserService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * back-end - UserController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Controller
@RequestMapping("user")
public class UserController {
    /* 自动注解-Service层 UserService */
    @Autowired
    IUserService iUserService;

    /* 自动注解-Service层 MenuService */
    @Autowired
    IMenuService iMenuService;

    @Autowired
    IRoleService iRoleService;

    @Autowired
    IAreaService iAreaService;
    /**
     * 登录
     * @param user
     * @param session
     * @return
     */
    @PostMapping("/signIn")
    @ResponseBody
    public Object signIn(@RequestBody User user, HttpSession session) {
        Map<String, Object> params = new HashMap<>();
        params.put("account", user.getAccount());
        String pwd = MD5Utils.encryptMD5AndSalt(user.getPassword(), MD5Utils.DEFAULT_SALT);
        System.out.println(pwd);
        params.put("password", pwd);
        //用户账户密码验证
        User User = iUserService.getUserByLoginInfo(params);


        JSONObject jsonObject = new JSONObject();
        if (User != null) {
            System.out.println(User.getUserId());
            //获取当前用户的权限
            int roleId = iRoleService.getRoleByUserId(User.getUserId());//roleId用于判断管理员和发布员
            System.out.printf("roleId"+roleId);
            List<Menu> menus = iMenuService.listByUserId(User.getUserId());


            jsonObject.put("userId", User.getUserId());
            jsonObject.put("roleId", roleId);
            String token = TokenUtil.sign(User);
            jsonObject.put("token", token);
            jsonObject.put("userName", User.getUserName());
            jsonObject.put("avatar", User.getAvatar_url());
            System.out.println( User.getAvatar_url());
            jsonObject.put("user", User);
            jsonObject.put("menus", menus);
            jsonObject.put("msg", "登录成功");
            jsonObject.put("code", 200);
            session.setAttribute("user", jsonObject);

        } else {
            jsonObject.put("msg", "账号或密码错误");
            jsonObject.put("code", 500);
        }
        System.out.println(jsonObject.toString());
        return jsonObject;
    }

    /**
     * 验证是否有重复账号
     */
    @RequestMapping(value = "/signUpCheck")
    @ResponseBody
    public Map<String, Object> signUpCheck(@RequestBody User user) {
        User flag = iUserService.getUserByAccount(user.getAccount());
        Map<String, Object> map = new HashMap<>();
        if (flag != null) {
            map.put("data", 0);//有重复账号，data=0
            return map;
        }
        map.put("data", 1);//没有重复账号（可注册或新增） data=1
        return map;
    }

    /**
     * 用户注册（新增用户）
     *
     * @param user 用户实体类
     * @return Map (data,条数)
     * @path user/saveUserInfo
     */
    @RequestMapping(value = "/saveUserInfo")
    @ResponseBody
    public Map<String, Object> saveUserInfo(@RequestBody User user) {
        if (null != user) {
            if (null != user.getAccount() && null != user.getPassword() && !"".equals(user.getAccount()) && !"".equals(user.getPassword())) {
                //密码加密
                String pwd = MD5Utils.encryptMD5AndSalt(user.getPassword(), MD5Utils.DEFAULT_SALT);
                user.setPassword(pwd);
                //向下层传递
                int flag = iUserService.saveUserInfo(user);
                Map<String, Object> map = new HashMap<>();
                map.put("data", flag);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }
    @RequestMapping(value = "/delete")
    @ResponseBody
    public Map<String, Object> delete(@RequestBody User user) {
        if (null != user) {
            if (null != String.valueOf(user.getUserId()) && !"".equals(String.valueOf(user.getUserId()))) {
                Map<String, Object> map = new HashMap<>();

                //查看该用户有无厂区负责
                int userId = user.getUserId();
                int areaNum = iAreaService.getAreaByUser(userId).intValue();
                if (areaNum == 0) {
                    int flag = iUserService.delete(user);
                    map.put("data", flag);
                    return map;
                } else {
                    map.put("data", -1);
                    map.put("error", "该用户负责部分厂区，请先检查");
                    return map;
                }
            } else {
                return null;
            }
        }
        return null;
    }
    /**
     * 用户详情信息
     *
     * @param user 用户实体类
     * @return Map {data，用户信息列表}
     * @path user/detail
     */
    @RequestMapping(value = "/detail")
    @ResponseBody
    public Map<String, Object> detail(@RequestBody User user) {
        if (null != user) {
            //用户ID不为空时，向下层传达查询用户信息列表
            if (null != String.valueOf(user.getUserId()) && !"".equals(String.valueOf(user.getUserId()))) {
                Map userDetail = iUserService.detail(user);
                Map<String, Object> map = new HashMap<>();
                map.put("data", userDetail);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }

    @RequestMapping(value = "/getUserMenu")
    @ResponseBody
    public Map<String, Object> getUserMenu(@RequestBody Map<String, Object> map) {
        int userId = map.get("userId").toString() == null ? 0 : Integer.parseInt(map.get("userId").toString());
//        List<Menu> menuList = iMenuService.getMenuFrist();
        List<Menu> menuList = iMenuService.getUserMenuFrist(userId);

        Map<String, Object> maps = new HashMap<>();

        List list=getTreeOrder(menuList, userId);
        maps.put("data", list);
        return maps;
    }

    /**
     * 遍历组装第一级节点
     *
     * @param menuList 菜单列表
     * @param userId 用户Id
     * @return maps {id，label，elIcon}
     */
    private List<Map> getTreeOrder(List<Menu> menuList, int userId) {
        List list = new ArrayList();


        for (int i = 0; i < menuList.size(); i++) {
            Map<String, Object> map = new HashMap<>();

            Menu menu = (Menu) menuList.get(i);
            System.out.println(menu.getCname().toString());

            map.put("id", menu.getPath());
            map.put("label", menu.getCname());
            map.put("elIcon", menu.getIcon());
            getTreeSon(menu, map, userId);

            list.add(map);
        }
        return list;
    }

    /**
     * 生成所有的非一级节点
     *
     * @param map 菜单列表（添加子菜单）
     * @param userId 用户Id
     */
    private void getTreeSon(Menu menu, Map<String, Object> map, int userId) {
        Map<String, Object> sonmap = new HashMap<>();
        sonmap.put("menuId", menu.getMenuId());
        sonmap.put("userId", userId);
        List<Menu> sonmenuList = iMenuService.getRoleMenuSon(sonmap);
        if (null != sonmenuList && sonmenuList.size() > 0) {
            List arr = new ArrayList();

            for (int j = 0; j < sonmenuList.size(); j++) {
                Map<String, Object> map1 = new HashMap<>();
                Menu menus = (Menu) sonmenuList.get(j);
                map1.put("id", menus.getPath());
                map1.put("label", menus.getCname());
                map1.put("elIcon", menus.getIcon());
                arr.add(map1);
                getTreeSon(menus, map1, userId);
            }
            map.put("children", arr);
        }
    }

    /**
     * 用户列表 - 分页查询
     *
     * @param map {pageNum，pageSize，account}
     * @return res {data，total}
     * @path user/list
     */
    @RequestMapping(value = "/list")
    @ResponseBody
    public Map<String, Object> getUserByHelprList(@RequestBody Map<String, Object> map) {
        //获取分页以及用户账号信息
        int pageNum = map.get("pageNum").toString() == null ? 0 : Integer.parseInt(map.get("pageNum").toString());
        int pageSize = map.get("pageSize").toString() == null ? 0 : Integer.parseInt(map.get("pageSize").toString());
        String userName = map.get("userName").toString() == null ? "" : map.get("userName").toString();
        //封装用户
        User user = new User();
        user.setUserName(userName);
        //下层传递，分页查询
        PageInfo<Map> userPageInfo = iUserService.getUserByHelprList(pageNum, pageSize, user);
        //得到分页中的user条目对象
        List<Map> pageList = userPageInfo.getList();
        Map<String, Object> res = new HashMap<>();
        res.put("data", pageList);
        res.put("total", userPageInfo.getTotal());
        return res;
    }


    @RequestMapping(value = "/getAreaManager")
    @ResponseBody
    public Map<String, Object> getAreaManager() {

        List managerList = iUserService.getAreaManager();
        Map<String, Object> res = new HashMap<>();
        res.put("data", managerList);
        return res;
    }

    @RequestMapping(value = "/getUserName")
    @ResponseBody
    public Map<String, Object> getUserName(@RequestBody User user) {
        User resUser = iUserService.getUserName(user);
        String userName = resUser.getUserName();
        Map<String, Object> res = new HashMap<>();
        res.put("userName", userName);
        return res;
    }

    /**
     * 更新用户数据
     *
     * @param user 用户实体类
     * @return map {data，操作条目数}
     * @path user/update
     */
    @RequestMapping(value = "/update")
    @ResponseBody
    public Map<String, Object> update(@RequestBody User user) {
        if (null != user) {
            if (null != String.valueOf(user.getUserId()) && !"".equals(String.valueOf(user.getUserId()))) {
                int flag = iUserService.update(user);
                Map<String, Object> map = new HashMap<>();
                map.put("data", flag);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }
}
