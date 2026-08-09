package backend.service;

import backend.entity.User;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * back-end - IUserService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface IUserService {
    /**
     * 用户注册（新增用户）
     */
    int saveUserInfo(User user);

    /**
     * 用户列表 - 分页查询
     */
    PageInfo<Map> getUserByHelprList(int currentPage, int pageSize,User user);

    /**
     * 删除用户条目
     */
    int delete(User user);

    /**
     * 用户明细信息
     */
    Map detail(User user);

    /**
     * 修改用户信息
     */
    int  update(User user);

    /**
     * 根据用户账号获取用户实体
     */
    User getUserByAccount(String account);

    /**
     * 根据用户登录信息获取用户实体
     */
    User getUserByLoginInfo(Map<String, Object> map);

    List getAreaManager();

    User getUserName(User user);
}
