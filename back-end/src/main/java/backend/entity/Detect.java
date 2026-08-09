package backend.entity;

import java.util.Date;

/**
 * back-end - Detect
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class Detect {
    private int detectId;
    private int areaId;
    private int fireNum;
    private  int smokeNum;
    private String detectionStr;
    private String inputImgUrl;
    private String resultImgUrl;
    private Date create_time;

    public Detect() {
    }

    public Detect(int areaId, int fireNum, int smokeNum, String detectionStr, String inputImgUrl, String resultImgUrl) {
        this.areaId = areaId;
        this.fireNum = fireNum;
        this.smokeNum = smokeNum;
        this.detectionStr = detectionStr;
        this.inputImgUrl = inputImgUrl;
        this.resultImgUrl = resultImgUrl;
    }

    public int getDetectId() {
        return detectId;
    }

    public void setDetectId(int detectId) {
        this.detectId = detectId;
    }

    public int getAreaId() {
        return areaId;
    }

    public void setAreaId(int areaId) {
        this.areaId = areaId;
    }

    public int getFireNum() {
        return fireNum;
    }

    public void setFireNum(int fireNum) {
        this.fireNum = fireNum;
    }

    public int getSmokeNum() {
        return smokeNum;
    }

    public void setSmokeNum(int smokeNum) {
        this.smokeNum = smokeNum;
    }

    public String getDetectionStr() {
        return detectionStr;
    }

    public void setDetectionStr(String detectionStr) {
        this.detectionStr = detectionStr;
    }

    public String getInputImgUrl() {
        return inputImgUrl;
    }

    public void setInputImgUrl(String inputImgUrl) {
        this.inputImgUrl = inputImgUrl;
    }

    public String getResultImgUrl() {
        return resultImgUrl;
    }

    public void setResultImgUrl(String resultImgUrl) {
        this.resultImgUrl = resultImgUrl;
    }

    public Date getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Date create_time) {
        this.create_time = create_time;
    }
}
