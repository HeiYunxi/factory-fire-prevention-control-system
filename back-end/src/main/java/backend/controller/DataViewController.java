package backend.controller;

import backend.entity.News;
import backend.service.IDataViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * back-end - DataViewController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@RestController
@RequestMapping("data")
public class DataViewController {
    @Autowired
    IDataViewService dataViewService;

    @RequestMapping("/getUserNum")
    public Map<String,Object> getUserNum(){
        return dataViewService.getUserNum();
    }

    /**
     * 柱状图：角色分配
     * @return
     */
    @RequestMapping("/getBarData")
    public Map<String,Object> getBarData(){
        return dataViewService.getBarData();
    }

    /**
     * 饼图数据：设备设备
     * @return
     */
    @RequestMapping("/getPieData")
    public Map<String,Object> getPieData(){
        return dataViewService.getPieData();
    }

    /**
     * 柱图数据：查询对应设备类型数量
     * @return
     */
    @RequestMapping("/getColumnarData")
    public Map<String,Object> getColumnarData(){
        return dataViewService.getColumnarData();
    }

    /**
     * 线图数据：获取故障处理时间
     * @return
     */
    @RequestMapping("/getLineData")
    public Map<String,Object> getLineData(){
        return dataViewService.getLineData();
    }

    @RequestMapping("/getLineData2")
    public Map<String,Object> getLineData2(){
        return dataViewService.getLineData2();
    }

}
