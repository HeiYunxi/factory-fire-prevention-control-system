package backend.controller;

import backend.entity.Area;
import backend.entity.Device;
import backend.entity.DeviceType;
import backend.entity.Menu;
import backend.service.IAreaService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * back-end - AreaController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Controller
@RequestMapping(value = "area")
public class AreaController {
    @Autowired
    IAreaService iAreaService;

    @RequestMapping(value = "/list")
    @ResponseBody
    public Map<String, Object> getAreaList(@RequestBody Map<String, Object> map) {
        int pageNum = map.get("pageNum").toString() == null ? 0 : Integer.parseInt(map.get("pageNum").toString());
        int pageSize = map.get("pageSize").toString() == null ? 0 : Integer.parseInt(map.get("pageSize").toString());
        String areaName = map.get("areaName").toString() == null ? "" : map.get("areaName").toString();
        int managerId = map.get("managerId").toString() == null ? -1 : Integer.parseInt(map.get("managerId").toString());

        Area area = new Area();
        area.setManagerId(managerId);

        area.setAreaName(areaName);


        PageInfo<Area> areaListInfo = iAreaService.getAreaByHelperList(pageNum, pageSize, area);

        List<Area> pageList = areaListInfo.getList();
        Map<String, Object> res = new HashMap<>();
        res.put("data", pageList);
        res.put("total", areaListInfo.getTotal());
        return res;
    }

    @RequestMapping(value = "/add")
    @ResponseBody
    public Map<String, Object> saveArea(@RequestBody Area area) {
        if (null != area) {
            if (null != area.getAreaName() && null != area.getAreaName()) {
                //向下层传递
                int flag = iAreaService.saveArea(area);
                Map<String, Object> map = new HashMap<>();
                map.put("data", flag);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }

    @RequestMapping(value = "/update")
    @ResponseBody
    public Map<String, Object> updateArea(@RequestBody Area area) {
        if (null != area) {
            if (null != String.valueOf(area.getAreaId()) && !"".equals(String.valueOf(area.getAreaId()))) {
                //向下层传递
                int flag = iAreaService.updateArea(area);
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
    public Map<String, Object> deleteArea(@RequestBody Area area) {
        Map<String, Object> res = new HashMap<>();
        int areaId = area.getAreaId();

        //先查看该区域是否有设备
        List<Map> areaDevice = iAreaService.getAreaDevice(areaId);
        if (!areaDevice.isEmpty()) {
            System.out.println("进入1");
            //该区域有设备，不可删除，返回res提示
            res.put("data", -1);
            res.put("msg", "该区域有启用中的设备，不可删除");
            return res;
        } else {
            System.out.println("进入2");
            int flag = iAreaService.deleteArea(area);
            res.put("data", flag);
            return res;
        }
    }

    @RequestMapping(value = "/getAreaOptList")
    @ResponseBody
    public Map<String, Object> getAreaOptList() {

        List areaList = iAreaService.getAreaOptList();
        Map<String, Object> res = new HashMap<>();
        res.put("areaList", areaList);
        return res;
    }
    @RequestMapping(value = "/getAreaAndManagerByAreaId")
    @ResponseBody
    public Map<String, Object> getAreaAndManagerByAreaId(@RequestBody Area area) {
        if (null != area) {
            if (null != String.valueOf(area.getAreaId()) && !"".equals(String.valueOf(area.getAreaId()))) {
                List<Map> areaDetail = iAreaService.getAreaAndManagerByAreaId(area);
                Map<String, Object> map = new HashMap<>();
                map.put("data", areaDetail);
                return map;
            } else {
                return null;
            }
        }
        return null;
    }


}
