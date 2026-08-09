package backend.utils;

/**
 * back-end - Constant
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class Constant {
    //用户类型
    public static final int MANAGER =1;//用户类型 管理员
    public static final int AREA_MANAGER =2;//用户类型 厂区管理员
    public static final int NEWS_AUTHOR =3;//用户类型 新闻作者
    public static final int USER_VISITOR =4;//用户类型 访客

    //initiation
    public static final int DeviceDisable =1;//设备未启用
    public static final int DeviceEnable =2;//设备启用

    //deviceStatus
    public static final int Regular =1;//正常
    public static final int Fault =2;//故障

    //checkType
    public static final int DailyCheck =1;//日常巡检
    public static final int Fix =2;//设备修理
    public static final int Exp =3;//设备临期


    //checkStatus
    public static final int toCheck =1;//未完成
    public static final int FinishCheck =2;//已完成

    //用户头像的文件夹Url
    public static final String avatarFilesHttpPath ="http://localhost:8080/Files/avatar/";
    public static final String avatarPath = System.getProperty("user.dir") + "/Files/avatar/";

    //新闻封面保存的文件夹地址和Url（文件名为timestamp-fileName）
    public static final String newsImgPath = System.getProperty("user.dir") + "/Files/newsImg/";
    public static final String newsImgHttpPath ="http://localhost:8080/Files/newsImg/";


    //识别输入保存的文件夹地址和Url（后接timestamp/fileName）
    public static final String detectImgPath = System.getProperty("user.dir") + "/Files/detectImg/";
    public static final String detectImgHttpPath ="http://localhost:8080/Files/detectImg/";

    //识别结果保存的文件夹地址和Url（以时间戳命名的fileName）
    public static final String RLTIMGPath = System.getProperty("user.dir") + "/Files/resultImg/";
    public static final String RLTIMGHttpPath = "http://localhost:8080/Files/resultImg/";

}
