package backend.entity;

import java.util.Date;

/**
 * back-end - Chcek
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class Check {
    private int checkId;
    private int deviceId;
    private int checkStatus;
    private  int checkType;
    private Date deadlineDate;
    private String checkNote;
    private Date finishDate;
    private Date create_time;
    private Date update_time;
    private String userName;//记录检查员
    private String checkArea;//记录检查时所在厂区

    public Check() {
    }

    public Check(int deviceId, int checkStatus, int checkType, Date deadlineDate, Date create_time, Date update_time) {
        this.deviceId = deviceId;
        this.checkStatus = checkStatus;
        this.checkType = checkType;
        this.deadlineDate = deadlineDate;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public Date getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(Date update_time) {
        this.update_time = update_time;
    }

    public int getCheckType() {
        return checkType;
    }

    public void setCheckType(int checkType) {
        this.checkType = checkType;
    }

    public Date getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Date create_time) {
        this.create_time = create_time;
    }

    public Date getFinishDate() {
        return finishDate;
    }

    public void setFinishDate(Date finishDate) {
        this.finishDate = finishDate;
    }

    public String getCheckNote() {
        return checkNote;
    }

    public void setCheckNote(String checkNote) {
        this.checkNote = checkNote;
    }

    public Date getDeadlineDate() {
        return deadlineDate;
    }

    public void setDeadlineDate(Date deadlineDate) {
        this.deadlineDate = deadlineDate;
    }

    public int getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(int checkStatus) {
        this.checkStatus = checkStatus;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public int getCheckId() {
        return checkId;
    }

    public void setCheckId(int checkId) {
        this.checkId = checkId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getCheckArea() {
        return checkArea;
    }

    public void setCheckArea(String checkArea) {
        this.checkArea = checkArea;
    }
}
