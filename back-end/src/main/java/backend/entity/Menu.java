package backend.entity;

import java.util.Date;

/**
 * back-end - Menu
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class Menu {
    // 菜单主键id
    private int menuId;
    // 中文名称
    private String cname;
    // 英文名称
    private String ename;
    // 接口路径
    private String path;
    // 菜单图标
    private String icon;
    //父菜单id
    private int pid;
    //排序
    private int sort;
    //创建时间
    private Date create_time;
    //修改时间
    private Date update_time;

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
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
