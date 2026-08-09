package backend.service.impl;

import backend.entity.Role;
import backend.entity.User;
import backend.mapper.RoleMapper;
import backend.service.IRoleService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import static backend.utils.Constant.MANAGER;
import static backend.utils.Constant.NEWS_AUTHOR;

/**
 * back-end - RoleService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
@Transactional
public class RoleServiceImpl implements IRoleService {
    @Autowired
    RoleMapper roleMapper;

    public int saveRoleInfo(Role role) {
        role.setCreate_time(new Date());
        role.setUpdate_time(new Date());
        return roleMapper.saveRoleInfo(role);
    }

    @Override
    public int getRoleByUserId(int userId) {
        List<Role> roles = roleMapper.getRoleByUserId(userId);
        for (Role role1 : roles) {
            if (role1.getRoleId() == MANAGER) {
                return MANAGER;
            }
        }
        for (Role role2 : roles) {
            if (role2.getRoleId() == NEWS_AUTHOR) {
                return NEWS_AUTHOR;
            }
        }
        return 4;
    }


    /**
     * 分页查询用户信息
     *
     * @param currentPage
     * @param pageSize
     * @param role
     * @return
     */
    public PageInfo<Role> getRoleByHelprList(int currentPage, int pageSize, Role role) {

        PageHelper.startPage(currentPage, pageSize);
        //分页查询
        List<Role> roleList = roleMapper.queryRoleList(role);
        //得到分页的结果对象
        PageInfo<Role> rolePageInfo = new PageInfo<>(roleList);
        return rolePageInfo;
    }

    /**
     * 删除用户
     *
     * @param role
     * @return
     */
    public int delete(Role role) {
        return roleMapper.delete(role);
    }

    /**
     * 用户明细信息
     *
     * @param role
     * @return
     */
    public List<Role> detail(Role role) {
        return roleMapper.detail(role);
    }

    /**
     * 修改用户信息
     *
     * @param role
     * @return
     */
    public int update(Role role) {
        role.setUpdate_time(new Date());
        return roleMapper.update(role);
    }

    /**
     * 查询用户的角色
     *
     * @param userId
     * @return
     */
    public List<Role> roleList(int userId) {
        return roleMapper.roleList(userId);
    }

    /**
     * 查询指定用户角色信息
     *
     * @param userId
     * @return
     */
    public List<Role> userRoleList(int userId) {
        return roleMapper.userRoleList(userId);
    }


    /**
     * 插入用户角色信息
     *
     * @param userId
     * @param roleId
     * @return
     */
    public int updateUserRole(int userId, int roleId) {
        User user = new User();
        user.setUserId(userId);
        user.setRoleId(roleId);
        user.setUpdate_time(new Date());
        return roleMapper.updateUserRole(user);
    }

    /**
     * 查询角色对应所有用户ID
     *
     * @param roleId
     * @return
     */
    public List<User> getRoleUserList(int roleId) {
        return roleMapper.getRoleUserList(roleId);
    }


    @Override
    public List getUserByRole(int roleId) {
        return roleMapper.getUserByRole(roleId);
    }

}
