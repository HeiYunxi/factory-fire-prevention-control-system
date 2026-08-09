package backend.mapper;

import backend.entity.Role;
import backend.entity.User;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * back-end - RoleMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component
public interface RoleMapper {
    int saveRoleInfo(Role role);

    List getRoleByUserId(int userId);

    /**
     * 分页查询
     *
     * @param role
     * @return
     */
    List<Role> queryRoleList(Role role);

    /**
     * 删除用户
     *
     * @param role
     * @return
     */
    int delete(Role role);

    /**
     * 角色明细信息
     *
     * @param role
     * @return
     */
    List<Role> detail(Role role);

    /**
     * 用户信息更新
     *
     * @param role
     * @return
     */
    int update(Role role);

    /**
     * 查询所有的角色
     *
     * @param userId
     * @return
     */
    List<Role> roleList(int userId);

    /**
     * 查询指定用户角色信息
     *
     * @param userId
     * @return
     */
    List<Role> userRoleList(int userId);


    /**
     * 保存用户角色信息
     *
     * @param map
     * @return
     */
    int updateUserRole(User user);


    /**
     * 查询角色对应所有用户ID
     * @param roleId
     * @return
     */
    List<User>  getRoleUserList(int roleId);


    List getUserByRole(int roleId);
}
