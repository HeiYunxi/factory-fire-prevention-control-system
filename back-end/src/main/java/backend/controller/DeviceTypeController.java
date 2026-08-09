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

/**
 * back-end - DeviceTypeController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Controller
@RequestMapping("deviceType")
public class DeviceTypeController {
    @Autowired
    IDeviceTypeService iDeviceTypeService;
    @Autowired
    IDeviceService iDeviceService;

    @RequestMapping(value = "/add")
    @ResponseBody
    public Map<String, Object> saveDeviceType(@RequestBody DeviceType deviceType){
        if (null != deviceType) {
            DeviceType repeatType = iDeviceTypeService.checkRepeatTypeByName(deviceType.getTypeName());
            Map<String, Object> map = new HashMap<>();
            System.out.println("repeatType");

            if(repeatType!=null){
                map.put("data", 0);//有重复设备类型，data=0

                return map;
            }else{
                if (null != deviceType.getTypeName() && null != deviceType.getTypeName()) {
                    //向下层传递
                    int flag = iDeviceTypeService.saveDeviceType(deviceType);

                    map.put("data", flag);
                    return map;
                } else {
                    return null;
                }
            }
        }
        return null;
    }

    @RequestMapping(value = "/detail")
    @ResponseBody
    public Map<String, Object> getDeviceType(@RequestBody Map<String, Object> map) {
        int deviceTypeId = map.get("deviceTypeId").toString() == null ? 0 : Integer.parseInt(map.get("deviceTypeId").toString());

        DeviceType deviceType = new DeviceType();
        deviceType.setDeviceTypeId(deviceTypeId);

        DeviceType typeDetail = iDeviceTypeService.getDeviceType(deviceType);

        Map<String, Object> res = new HashMap<>();
        res.put("data", typeDetail);
        return res;
    }

    @RequestMapping(value = "/update")
    @ResponseBody
    public Map<String, Object> updateDeviceType(@RequestBody DeviceType deviceType) {
        if (null != deviceType) {
            if (null != String.valueOf(deviceType.getDeviceTypeId()) && !"".equals(String.valueOf(deviceType.getDeviceTypeId()))) {
                //向下层传递
                int flag = iDeviceTypeService.updateDeviceType(deviceType);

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
    public Map<String, Object> deleteDeviceType(@RequestBody DeviceType deviceType) {
        Map<String, Object> res = new HashMap<>();
        int typeId = deviceType.getDeviceTypeId();

//先查看该类型是否有设备
        Device device = new Device();
        device.setTypeId(typeId);
        List<Map> typeDevice = iDeviceService.getTypeDevice(device);
        if (!typeDevice.isEmpty()) {
            System.out.println("进入1");
            //该类型有设备，不可删除，返回res提示
            res.put("data", -1);
            res.put("msg", "该类型有设备，不可删除");
            return res;
        } else {
            System.out.println("进入2");
            int flag = iDeviceTypeService.deleteDeviceType(deviceType);
            res.put("data", flag);
            return res;
        }
    }

    @RequestMapping(value = "/getTypeList")
    @ResponseBody
    public Map<String, Object> getTypeList(@RequestBody Map<String, Object> map){
        String typeName = map.get("typeName").toString() == null ? "" : map.get("typeName").toString();

        DeviceType deviceType = new DeviceType();
        deviceType.setTypeName(typeName);

        List<Map> typeList = iDeviceTypeService.getTypeList(deviceType);

        Map<String, Object> res = new HashMap<>();
        res.put("data",typeList);
        return res;
    }
}
