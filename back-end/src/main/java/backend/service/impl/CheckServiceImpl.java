package backend.service.impl;

import backend.entity.Check;
import backend.entity.Device;
import backend.mapper.AreaMapper;
import backend.mapper.CheckMapper;
import backend.mapper.DeviceMapper;
import backend.service.ICheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import static backend.utils.Constant.*;
import static backend.utils.DateUtils.addDaysToDate;
import static backend.utils.DateUtils.addDaysToMonth;

/**
 * back-end - CheckServiceImpl
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
@Transactional
public class CheckServiceImpl implements ICheckService {

    @Autowired
    CheckMapper checkMapper;
    @Autowired
    DeviceMapper deviceMapper;

    @Override
    public List<Map> getCheckList(Check check,int userId) {
        return checkMapper.getCheckList(check,userId);
    }

    @Override
    public int finishCheck(Check check) {
        Date date = new Date();
        check.setFinishDate(date);
        check.setUpdate_time(date);
        check.setCheckStatus(FinishCheck);
        return checkMapper.update(check);
    }

    @Override
    public int logFix(Check check) {
        Date date = new Date();
        check.setCheckStatus(toCheck);
        check.setCheckType(Fix);
        check.setCreate_time(date);
        check.setUpdate_time(date);
        check.setDeadlineDate(addDaysToDate(date,5));
        return checkMapper.logFix(check);
    }

    @Override
    public int logExp(Check check) {
        Date date = new Date();
        check.setCheckStatus(Exp);
        check.setCheckType(Exp);
        check.setCreate_time(date);
        check.setUpdate_time(date);
        return checkMapper.logExp(check);
    }

    @Override
    public int logNextCheck(Check check) {

        int deviceId = check.getDeviceId();
        //获取当前ID设备的检查周期
        Device device = new Device();
        device.setDeviceId(deviceId);
        Map periodMap = deviceMapper.getPeriod(device);
        int periodDay = Integer.parseInt(periodMap.get("period_day").toString());
        int periodMonth = Integer.parseInt(periodMap.get("period_month").toString());

        Date date = new Date();
        Date deadlineDate =  addDaysToMonth(addDaysToDate(date,periodDay),periodMonth);
        check.setDeadlineDate(deadlineDate);
        check.setCheckStatus(toCheck);
        check.setCheckType(DailyCheck);
        check.setCreate_time(date);
        check.setUpdate_time(date);

        return checkMapper.createCheck(check);
    }

    @Override
    public List<Map> getDeviceCheckLog(Check check) {
        return checkMapper.getDeviceCheckLog(check);
    }
}
