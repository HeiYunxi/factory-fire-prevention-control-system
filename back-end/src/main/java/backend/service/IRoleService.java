package backend.service;

import backend.entity.Role;
import backend.entity.User;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * back-end - IRoleService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface IRoleService {
    int saveRoleInfo(Role role);

    /**
     * 删除用户
     * @param role
     * @return
     */
    int delete(Role role);

    int getRoleByUserId(int userId);

    PageInfo<Role> getRoleByHelprList(int currentPage, int pageSize, Role role);

    /**
     * 用户明细信息
     * @param role
     * @return
     */
    List<Role> detail(Role role);

    /**
     * 修改用户信息
     * @param role
     * @return
     */
    int  update(Role role);

    /**
     * 查询所有角色
     * @param userId
     * @return
     */
    List<Role> roleList(int userId);

    /**
     * 查询指定用户角色信息
     * @param userId
     * @return
     */
    List<Role>  userRoleList(int userId);


    /**
     * 插入用户角色信息
     * @param userId
     * @param list
     * @return
     */
    int updateUserRole(int userId,int roleId);

    /**
     * 查询角色对应所有用户ID
     * @param roleId
     * @return
     */
    List<User>  getRoleUserList(int roleId);


    List getUserByRole(int roleId);
}
