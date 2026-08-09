package backend.entity;

import java.util.Date;

/**
 * back-end - Device
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class Device {
    private int deviceId;
    private String deviceName;
    private String deviceNo;
    private String deviceInfo;
    private int typeId;
    private int initiation;//启用、停用
    private int deviceStatus;//故障、正常
    private Date expirationDate;
    private int period_day;//检查周期 日单位
    private int period_month;//检查周期 月单位
    private Date create_time;
    private Date update_time;

    public Device() {
    }

    public Device(int deviceId) {
        this.deviceId = deviceId;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceNo() {
        return deviceNo;
    }

    public void setDeviceNo(String deviceNo) {
        this.deviceNo = deviceNo;
    }

    public String getDeviceInfo() {
        return deviceInfo;
    }

    public void setDeviceInfo(String deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public int getTypeId() {
        return typeId;
    }

    public void setTypeId(int typeId) {
        this.typeId = typeId;
    }

    public int getDeviceStatus() {
        return deviceStatus;
    }

    public void setDeviceStatus(int deviceStatus) {
        this.deviceStatus = deviceStatus;
    }
    public int getInitiation() {
        return initiation;
    }

    public void setInitiation(int initiation) {
        this.initiation = initiation;
    }

    public Date getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
    }

    public int getPeriod_day() {
        return period_day;
    }

    public void setPeriod_day(int period_day) {
        this.period_day = period_day;
    }

    public int getPeriod_month() {
        return period_month;
    }

    public void setPeriod_month(int period_month) {
        this.period_month = period_month;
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
