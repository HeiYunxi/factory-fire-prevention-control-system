package backend.entity;

import java.util.Date;

/**
 * back-end - area
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class Area {
    private int areaId;
    private String areaName;
    private String description;
    private String areaPosition;
    private int managerId;
    private Date create_time;
    private Date update_time;

    public Area() {}

    public Area(int areaId, String areaName, String description,String areaPosition, int managerId, Date create_time, Date update_time) {
        this.areaId = areaId;
        this.areaName = areaName;
        this.description = description;
        this.areaPosition = areaPosition;
        this.managerId = managerId;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public int getAreaId() {
        return areaId;
    }

    public void setAreaId(int areaId) {
        this.areaId = areaId;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAreaPosition() {
        return areaPosition;
    }

    public void setAreaPosition(String areaPosition) {
        this.areaPosition = areaPosition;
    }

    public int getManagerId() {
        return managerId;
    }

    public void setManagerId(int managerId) {
        this.managerId = managerId;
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
