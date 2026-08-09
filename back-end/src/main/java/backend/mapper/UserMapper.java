package backend.mapper;

import backend.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * back-end - UserMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component
public interface UserMapper {
    int saveUserInfo(User user);

    User getUserByAccount(String account);

    User getUserByLoginInfo(Map<String,Object> map);

    List<Map> queryUserList(User user);

    /**
     * 删除用户
     * @param user
     * @return
     */
    int delete(User user);

    /**
     * 用户明细信息
     * @param user
     * @return
     */
    Map  detail(User user);

    /**
     * 用户信息更新
     * @param user
     * @return
     */
    int  update(User user);
    List getAreaManager();
    User getUserName(User user);
}
