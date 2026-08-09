package backend.service.impl;

import backend.entity.User;
import backend.mapper.RoleMapper;
import backend.mapper.UserMapper;
import backend.service.IUserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import static backend.utils.Constant.USER_VISITOR;
import static backend.utils.Constant.avatarFilesHttpPath;

/**
 * back-end - UserServiceImpl
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
@Transactional
public class UserServiceImpl implements IUserService {
    @Autowired
    UserMapper userMapper;
    @Autowired
    RoleMapper roleMapper;

    //用户注册 实现
    @Override
    public int saveUserInfo(User user) {
        int num;
        //在数据库中查询该账号是否已存在
        String accountName = user.getAccount();
        User flag = userMapper.getUserByAccount(accountName);
        if (flag != null) {
            return 0;
        } else {
            user.setCreate_time(new Date());
            user.setUpdate_time(new Date());
            user.setAvatar_url(avatarFilesHttpPath +"avator.jpg");
            user.setRoleId(USER_VISITOR);
            num = userMapper.saveUserInfo(user);
            int userId = userMapper.getUserByAccount(accountName).getUserId();

            HashMap map = new HashMap();
            map.put("userId", userId);
            map.put("roleId", USER_VISITOR);

            return num;
        }
    }

    @Override
    public PageInfo<Map> getUserByHelprList(int currentPage, int pageSize, User user) {
        PageHelper.startPage(currentPage, pageSize);
        //分页查询
        List<Map> userList =userMapper.queryUserList(user);
        //得到分页的结果对象
        PageInfo<Map> userPageInfo = new PageInfo<>(userList);
        return userPageInfo;
    }

    @Override
    public int delete(User user) {
        return userMapper.delete(user);
    }

    @Override
    public Map detail(User user) {
        return userMapper.detail(user);
    }

    @Override
    public int update(User user) {
        user.setUpdate_time(new Date());
        return userMapper.update(user);
    }

    @Override
    public User getUserByLoginInfo(Map<String, Object> map) {
        return userMapper.getUserByLoginInfo(map);
    }

    @Override
    public User getUserByAccount(String account) {
        return userMapper.getUserByAccount(account);
    }

    @Override
    public List getAreaManager(){
        return userMapper.getAreaManager();
    }

    @Override
    public User getUserName(User user) {
        return userMapper.getUserName(user);
    }
}
