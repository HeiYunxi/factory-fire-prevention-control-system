package backend.controller;

import backend.entity.Check;
import backend.entity.Device;
import backend.service.ICheckService;
import backend.service.IDeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * back-end - CheckController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Controller
@RequestMapping(value = "check")
public class CheckController {
    @Autowired
    ICheckService iCheckService;
    @Autowired
    IDeviceService iDeviceService;

    @RequestMapping(value = "/list")
    @ResponseBody
    public Map<String, Object> getCheckList(@RequestBody Map<String, Object> map) {
        int checkStatus = map.get("checkStatus").toString() == null ? 0 : Integer.parseInt(map.get("checkStatus").toString());
        int checkType = map.get("checkType").toString() == null ? 0 : Integer.parseInt(map.get("checkType").toString());
        int userId = map.get("userId").toString() == null ? 0 : Integer.parseInt(map.get("userId").toString());

        // checkStatus = toCheck 1未完成
        // checkStatus = FinishCheck 2完成
        // checkType = DailyCheck 1 巡检
        // checkType = Fix 2 修理
        Check check = new Check();
        check.setCheckStatus(checkStatus);
        check.setCheckType(checkType);

        List<Map> checkList = iCheckService.getCheckList(check,userId);


        Map<String, Object> res = new HashMap<>();
        res.put("data", checkList);
        return res;
    }
    @RequestMapping(value = "/finishCheck")
    @ResponseBody
    public Map<String, Object> finishCheck(@RequestBody Map<String, Object> map) {
        int checkId = map.get("checkId").toString() == null ? 0 : Integer.parseInt(map.get("checkId").toString());
        String checkNote=map.get("checkNote").toString()==null?"":map.get("checkNote").toString();
        String userName=map.get("userName").toString()==null?"":map.get("userName").toString();
        String checkArea=map.get("checkArea").toString()==null?"":map.get("checkArea").toString();


        Check check = new Check();
        check.setCheckId(checkId);
        check.setCheckNote(checkNote);
        check.setUserName(userName);
        check.setCheckArea(checkArea);
        int flag = iCheckService.finishCheck(check);

        Map<String,Object> res = new HashMap<>();
        res.put("finishCheck",flag);

        return res;
    }
    @RequestMapping(value = "/logFix")
    @ResponseBody
    public Map<String, Object> logFix(@RequestBody Map<String, Object> map) {
        int deviceId = map.get("deviceId").toString() == null ? 0 : Integer.parseInt(map.get("deviceId").toString());
        String checkNote=map.get("checkNote").toString()==null?"":map.get("checkNote").toString();


        Device device = new Device();
        device.setDeviceId(deviceId);
        iDeviceService.logDeviceFix(device);

        Check check = new Check();
        check.setDeviceId(deviceId);
        check.setCheckNote(checkNote);

        int flag = iCheckService.logFix(check);

        Map<String,Object> res = new HashMap<>();
        res.put("logFix",flag);

        return res;
    }
    @RequestMapping(value = "/logExp")
    @ResponseBody
    public Map<String, Object> logExp(@RequestBody Map<String, Object> map) {
        int deviceId = map.get("deviceId").toString() == null ? 0 : Integer.parseInt(map.get("deviceId").toString());
        String checkNote=map.get("checkNote").toString()==null?"":map.get("checkNote").toString();


        Device device = new Device();
        device.setDeviceId(deviceId);
        iDeviceService.logDeviceExp(device);

        Check check = new Check();
        check.setDeviceId(deviceId);
        check.setCheckNote(checkNote);

        int flag = iCheckService.logExp(check);

        Map<String,Object> res = new HashMap<>();
        res.put("logExp",flag);

        return res;
    }
    @RequestMapping(value = "/logNextCheck")
    @ResponseBody
    public Map<String, Object> logNextCheck(@RequestBody Map<String, Object> map) {
        int deviceId = map.get("deviceId").toString() == null ? 0 : Integer.parseInt(map.get("deviceId").toString());
        String checkNote=map.get("checkNote").toString()==null?"":map.get("checkNote").toString();

        Device device = new Device();
        device.setDeviceId(deviceId);
        iDeviceService.logDeviceEnable(device);

        Check check = new Check();
        check.setDeviceId(deviceId);
        check.setCheckNote(checkNote);
        int flag = iCheckService.logNextCheck(check);

        Map<String,Object> res = new HashMap<>();
        res.put("logNextCheck",flag);

        return res;
    }

    @RequestMapping(value = "/getDeviceCheckLog")
    @ResponseBody
    public Map<String, Object> getDeviceCheckLog(@RequestBody Map<String, Object> map) {
        int deviceId = map.get("deviceId").toString() == null ? 0 : Integer.parseInt(map.get("deviceId").toString());

        Check check = new Check();
        check.setDeviceId(deviceId);

        List<Map> checkList = iCheckService.getDeviceCheckLog(check);


        Map<String, Object> res = new HashMap<>();
        res.put("data", checkList);
        return res;
    }
}
