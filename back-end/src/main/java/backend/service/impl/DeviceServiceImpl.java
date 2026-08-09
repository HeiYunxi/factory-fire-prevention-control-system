package backend.service.impl;

import backend.entity.Area;
import backend.entity.Check;
import backend.entity.Device;
import backend.entity.User;
import backend.mapper.AreaMapper;
import backend.mapper.CheckMapper;
import backend.mapper.DeviceMapper;
import backend.service.ICheckService;
import backend.service.IDeviceService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import static backend.utils.Constant.*;
import static backend.utils.DateUtils.addDaysToDate;

/**
 * back-end - DeviceServiceImpl
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
@Transactional
public class DeviceServiceImpl implements IDeviceService {
    @Autowired
    DeviceMapper deviceMapper;
    @Autowired
    CheckMapper checkMapper;
    @Autowired
    AreaMapper areaMapper;

    @Autowired
    ICheckService iCheckService;

    @Override
    public int saveDevice(Device device) {
        device.setDeviceStatus(Regular);
        device.setCreate_time(new Date());
        device.setUpdate_time(new Date());

        return deviceMapper.saveDevice(device);
    }

    @Override
    public int updateDevice(Device device) {
        device.setUpdate_time(new Date());
        return deviceMapper.update(device);
    }

    @Override
    public int deleteDevice(Device device) {
        return deviceMapper.delete(device);
    }

    @Override
    public int selectLastId() {
        return deviceMapper.selectLastId();
    }

    @Override
    public Device checkRepeatByNo(String deviceNo) {
        return deviceMapper.checkRepeatByNo(deviceNo);
    }

    @Override
    public PageInfo<Map> getDeviceByHelperList(int currentPage, int pageSize, Device device) {
        PageHelper.startPage(currentPage, pageSize);
        //分页查询
        List<Map> deviceList =deviceMapper.queryDeviceList(device);
        for (Map deviceMap : deviceList) {
            if(deviceMap.get("period_day")!=null&&deviceMap.get("period_month")!=null){
                int day = Integer.parseInt(deviceMap.get("period_day").toString());
                int month = Integer.parseInt( deviceMap.get("period_month").toString());

                String period = month+"个月 "+day+"天";

                deviceMap.put("period",period);
            }else{
                deviceMap.put("period", "");
            }
        }
        //得到分页的结果对象
        PageInfo<Map> devicePageInfo = new PageInfo<>(deviceList);
        return devicePageInfo;
    }
    @Override
    public List<Map> deviceListByArea(Area area) {
        List<Map> deviceList =deviceMapper.deviceListByArea(area);
        for (Map deviceMap : deviceList) {
            if(deviceMap.get("period_day")!=null&&deviceMap.get("period_month")!=null){
                int day = Integer.parseInt(deviceMap.get("period_day").toString());
                int month = Integer.parseInt( deviceMap.get("period_month").toString());

                String period = month+"个月 "+day+"天";

                deviceMap.put("period",period);
            }else{
                deviceMap.put("period", "");
            }
        }
        return deviceList;
    }

    /**
     * 更改设备状态为故障
     * @param device
     * @return
     */
    @Override
    public int logDeviceFix(Device device) {
        device.setDeviceStatus(Fault);
        device.setUpdate_time(new Date());
        return deviceMapper.updateStatus(device);
    }

    @Override
    public int logDeviceExp(Device device) {
        device.setDeviceStatus(Exp);
        device.setUpdate_time(new Date());
        return deviceMapper.updateStatus(device);
    }

    @Override
    public int logDeviceEnable(Device device) {
        device.setDeviceStatus(Regular);
        device.setUpdate_time(new Date());
        return deviceMapper.updateStatus(device);
    }

    @Override
    public Map getDevice(Device device) {
        return deviceMapper.getDevice(device);
    }

    @Override
    public Map getInitiation(Device device) {
        return deviceMapper.getInitiation(device);
    }

    @Override
    public List<Map> getTypeDevice(Device device) {
        return deviceMapper.getTypeDevice(device);
    }

    /**
     * 分配某设备到厂区，更新下一次检查日期为三天后
     * @param deviceId
     * @param areaId
     * @return
     */
    @Override
    public int saveDeviceArea(int deviceId, int areaId) {

        Date date = new Date();
        Date nextCheckTime = addDaysToDate(date,3);

        HashMap map = new HashMap();
        map.put("deviceId", deviceId);
        map.put("areaId", areaId);
        int flag = deviceMapper.updateDeviceArea(map);
        Check check = new Check(deviceId,toCheck,DailyCheck,nextCheckTime,date,date);


        if(flag>0){
            //情况1：首次分配的设备，创建该设备Id的第一条巡查记录，并设置指定时间为三天后
            //情况2：转移的设备，转移前有未完成的例行巡查记录，终止检查记录，创建新的检查记录
            //情况3：转移的设备，转移前有未完成的检修记录，保持未完成的记录
            //如何判断？获取该设备Id在检查表中的最新记录
            // 若没有，则为情况1；若type为1，则为情况2；否则为情况3

            Check lastCheck = checkMapper.getLastCheck(check);
            System.out.println(lastCheck);
            if(lastCheck==null){
                System.out.println("首次分配的设备，创建该设备Id的第一条巡查记录，并设置指定时间为三天后");
                //情况1
                checkMapper.createCheck(check);
            }else if(lastCheck.getCheckType()==DailyCheck){
                //情况2 终止检查记录，创建新的检查记录
                System.out.println("转移的设备，转移前有未完成的例行巡查记录，终止检查记录，创建新的检查记录");
                lastCheck.setCheckNote("设备转移至新厂区");
                lastCheck.setUserName("管理员");
                lastCheck.setCheckArea("转移至新厂区");
                iCheckService.finishCheck(lastCheck);
                checkMapper.createCheck(check);
            }else if(lastCheck.getCheckType()==Fix){
                //情况3
                System.out.println("转移的设备，转移前有未完成的检修记录，保持未完成的记录");
            }
        }
        return flag;
    }

    @Override
    public int deleteDeviceArea(int deviceId) {
        HashMap map = new HashMap();
        map.put("deviceId", deviceId);
        return deviceMapper.updateDeviceArea(map);
    }


}
