package backend.entity;

import java.util.Date;

/**
 * back-end - DeviceType
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class DeviceType {
    private int deviceTypeId;
    private String typeName;
    private String description;
    private Date create_time;
    private Date update_time;

    public int getDeviceTypeId() {
        return deviceTypeId;
    }

    public void setDeviceTypeId(int deviceTypeId) {
        this.deviceTypeId = deviceTypeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
