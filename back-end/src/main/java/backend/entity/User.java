package backend.entity;

import java.util.Date;

/**
 * back-end - User
 * 用户类
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class User {
    private int userId;
    private int roleId;
    private String account;
    private String userName;
    private String password;
    private String email;
    private String phone;
    private String avatar_url;
    private Date create_time;
    private Date update_time;


    public User(){}

    public User(int userId,int roleId, String account, String userName, String password, String email, String phone, String avatar_url,Date create_time, Date update_time) {
        this.userId = userId;
        this.roleId = roleId;
        this.account = account;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.avatar_url=avatar_url;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAvatar_url() {
        return avatar_url;
    }

    public void setAvatar_url(String avatar_url) {
        this.avatar_url = avatar_url;
    }

    public Date getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Date create_time) {
        this.create_time = create_time;
    }

    public Date getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(Date update_time) {
        this.update_time = update_time;
    }

}
