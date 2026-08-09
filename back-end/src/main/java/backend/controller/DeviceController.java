package backend.controller;

import backend.entity.Area;
import backend.entity.Device;
import backend.entity.DeviceType;
import backend.entity.User;
import backend.service.IDeviceService;
import backend.service.IDeviceTypeService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static backend.utils.Constant.DeviceDisable;

/**
 * back-end - DeviceController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Controller
@RequestMapping("device")
public class DeviceController {
    @Autowired
    IDeviceService iDeviceService;

    @RequestMapping(value = "/add")
    @ResponseBody
    public Map<String, Object> saveDevice(@RequestBody Device device) {
        if (null != device) {
            Device repeatDevice = iDeviceService.checkRepeatByNo(device.getDeviceNo());
            Map<String, Object> map = new HashMap<>();

            if (repeatDevice != null) {
                map.put("data", 0);//有重复编号的设备，data=0
                return map;
            } else {
                if (null != device.getDeviceName() && null != device.getDeviceNo()) {
                    //向下层传递
                    int flag = iDeviceService.saveDevice(device);
                    if (flag != 0) {
                        int deviceId = iDeviceService.selectLastId();
                        System.out.println("deviceId=" + deviceId);
                        map.put("deviceId", deviceId);
                        map.put("data", flag);
                        return map;
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            }
        }
        return null;
    }

    @RequestMapping(value = "/update")
    @ResponseBody
    public Map<String, Object> updateDevice(@RequestBody Device device) {
        if (null != device) {
            if (null != String.valueOf(device.getDeviceId()) && !"".equals(String.valueOf(device.getDeviceId()))) {
                //向下层传递
                int flag = iDeviceService.updateDevice(device);

                Map<String, Object> map = new HashMap<>();
                map.put("data", flag);
                return map;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    @RequestMapping(value = "/delete")
    @ResponseBody
    public Map<String, Object> deleteDevice(@RequestBody Device device) {
        System.out.println(device.getDeviceId());
        Map<String, Object> res = new HashMap<>();
//先查看该设备是否启用
        Map initFlag = iDeviceService.getInitiation(device);
        System.out.println(initFlag.get("initiation"));
        if (Integer.parseInt(initFlag.get("initiation").toString()) == 2) {
            System.out.println("进入1");
            //设备启用，不可删除，返回res提示
            res.put("data", -1);
            res.put("msg", "设备启用，不可删除");
            return res;
        } else if (Integer.parseInt(initFlag.get("initiation").toString()) == 1) {
            System.out.println("进入2");
            int flag = iDeviceService.deleteDevice(device);
            res.put("data", flag);
            return res;
        }
        return null;
    }

    @RequestMapping(value = "/getDeviceList")
    @ResponseBody
    public Map<String, Object> getDeviceList(@RequestBody Map<String, Object> map) {
        int pageNum = map.get("pageNum").toString() == null ? 0 : Integer.parseInt(map.get("pageNum").toString());
        int pageSize = map.get("pageSize").toString() == null ? 0 : Integer.parseInt(map.get("pageSize").toString());
        String deviceName = map.get("deviceName").toString() == null ? "" : map.get("deviceName").toString();
        int typeId = map.get("typeId").toString() == null ? 0 : Integer.parseInt(map.get("typeId").toString());

        Device device = new Device();
        device.setDeviceName(deviceName);
        device.setTypeId(typeId);

        PageInfo<Map> devicePageInfo = iDeviceService.getDeviceByHelperList(pageNum, pageSize, device);

        List<Map> pageList = devicePageInfo.getList();
        Map<String, Object> res = new HashMap<>();
        res.put("data", pageList);
        res.put("total", devicePageInfo.getTotal());
        return res;
    }

    @RequestMapping(value = "/getDeviceListByArea")
    @ResponseBody
    public Map<String, Object> getDeviceListByAreaId(@RequestBody Area area) {

        List<Map> deviceList = iDeviceService.deviceListByArea(area);

        Map<String, Object> res = new HashMap<>();
        res.put("data", deviceList);
        return res;
    }

    //分配某设备到厂区
    @RequestMapping(value = "/saveDeviceArea")
    @ResponseBody
    public Map<String, Object> saveDeviceArea(@RequestBody Map<String, Object> map) {

        int deviceId = map.get("deviceId").toString() == null ? 0 : Integer.parseInt(map.get("deviceId").toString());
        int areaId = map.get("areaId").toString() == null ? 0 : Integer.parseInt(map.get("areaId").toString());
        System.out.println(deviceId);
        System.out.println(areaId);

        int flag = iDeviceService.saveDeviceArea(deviceId, areaId);

        Map<String, Object> res = new HashMap<>();
        res.put("data", flag);
        return res;
    }

    //删除设备与厂区对应关系（将设备分配到其他厂区时需要先解除之前绑定的关系）
    @RequestMapping(value = "/deleteDeviceArea")
    @ResponseBody
    public Map<String, Object> deleteDeviceArea(@RequestBody Map<String, Object> map) {

        int deviceId = map.get("deviceId").toString() == null ? 0 : Integer.parseInt(map.get("deviceId").toString());
        System.out.println(deviceId);

        int flag = iDeviceService.deleteDeviceArea(deviceId);

        Map<String, Object> res = new HashMap<>();
        res.put("data", flag);
        return res;
    }

    @RequestMapping(value = "/detail")
    @ResponseBody
    public Map<String, Object> getDevice(@RequestBody Map<String, Object> map) {
        int deviceId = map.get("deviceId").toString() == null ? 0 : Integer.parseInt(map.get("deviceId").toString());

        Device device = new Device();
        device.setDeviceId(deviceId);
        Map deviceDetail = iDeviceService.getDevice(device);

        Map<String, Object> res = new HashMap<>();
        res.put("data", deviceDetail);
        return res;
    }
}
