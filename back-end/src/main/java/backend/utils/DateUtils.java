package backend.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/**
 * back-end - DateUtils
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public class DateUtils {
    public static Date addDaysToDate(Date date,int numberOfDays) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, numberOfDays);
        return calendar.getTime();
    }
    public static Date addDaysToMonth(Date date,int numberOfMonth) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.MONTH, numberOfMonth);
        return calendar.getTime();
    }
    public static Date formatConvert (String preCallbackTime) throws ParseException {
        String TimeStart = preCallbackTime.replace("Z", " UTC");
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS Z");
        Date callbackTime = format.parse(TimeStart);    //Fri Dec 28 00:00:00 GMT+08:00 2018
        return  callbackTime;
    }

    public static String dateToYMDHMS (Date date) {
        // 创建SimpleDateFormat对象，指定日期格式
         SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        // 将日期格式化为字符串
         String formattedDate = sdf.format(date);
        // 输出格式化后的日期字符串
         System.out.println("Formatted Date: " + formattedDate);
         return formattedDate;
    }
}
