package backend.controller;

import ai.onnxruntime.OrtException;
import backend.detector.Detector;
import backend.entity.Area;
import backend.entity.Detect;
import backend.service.ICheckService;
import backend.service.IDetectService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import static backend.detector.Detector.detect;
import static backend.utils.Constant.RLTIMGHttpPath;
import static backend.utils.DateUtils.dateToYMDHMS;
import static backend.utils.DateUtils.formatConvert;

/**
 * back-end - DetectController
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Controller
@RequestMapping(value = "detector")
public class DetectController {
    @Autowired
    IDetectService iDetectService;

    @RequestMapping(value = "/detect")
    @ResponseBody
    public Map<String, Object> detectImg(@RequestBody Map<String, Object> map) throws OrtException {
        String path = map.get("path").toString() == null ? "" : map.get("path").toString();
        String http = map.get("http").toString() == null ? "" : map.get("http").toString();
        int areaId = map.get("areaId").toString() == null ? 0 : Integer.parseInt(map.get("areaId").toString());

        //识别
        Map<String, Object> detectRes = detect(path);
        String resultName = detectRes.get("resultName").toString();//结果文件名

        //结果
        String detectionStr = detectRes.get("detectionStr").toString();//结果描述  label clsId x0 y0 x1 y1 score
        int fireNum = Integer.parseInt(detectRes.get("fireNum").toString());//fire数量
        int smokeNum = Integer.parseInt(detectRes.get("smokeNum").toString());//smoke数量
        String inputImgUrl = http;//输入Url
        String resultImgUrl = RLTIMGHttpPath + resultName;//结果Url

        //int areaId,int fireNum,int smokeNum,String detectionStr,String inputImgUrl,String resultImgUrl
        Detect detect = new Detect(areaId, fireNum, smokeNum, detectionStr, inputImgUrl, resultImgUrl);

        //存储结果
        int flag = iDetectService.saveDetect(detect);


        Map<String, Object> res = new HashMap<>();
        res.put("inputImgUrl", inputImgUrl);
        res.put("resultImgUrl", resultImgUrl);
        res.put("fireNum", fireNum);
        res.put("smokeNum", smokeNum);
        res.put("result", detectionStr);
        res.put("data", flag);
        return res;
    }

    @RequestMapping(value = "/list")
    @ResponseBody
    public Map<String, Object> getDetectList(@RequestBody Map<String, Object> map) throws ParseException {


        int pageNum = map.get("pageNum").toString() == null ? 0 : Integer.parseInt(map.get("pageNum").toString());
        int pageSize = map.get("pageSize").toString() == null ? 0 : Integer.parseInt(map.get("pageSize").toString());
        int areaId = map.get("areaId").toString() == null ? -1 : Integer.parseInt(map.get("areaId").toString());
        String dateFrom = map.get("dateFrom").toString() == "" ? "1970-1-1 00:00:01" : dateToYMDHMS(formatConvert(map.get("dateFrom").toString()));
        String dateTo = map.get("dateTo").toString() == "" ? "9999-12-31 23:59:59" : dateToYMDHMS(formatConvert(map.get("dateTo").toString()));


        Map<String, Object> detectMap = new HashMap<>();
        detectMap.put("areaId", areaId);
        detectMap.put("dateFrom", dateFrom);
        detectMap.put("dateTo", dateTo);
        PageInfo<Map> detectListInfo = iDetectService.getDetectByHelperList(pageNum, pageSize, detectMap);

        List<Map> pageList = detectListInfo.getList();
        Map<String, Object> res = new HashMap<>();
        res.put("data", pageList);
        res.put("total", detectListInfo.getTotal());
        return res;
    }

    @RequestMapping(value = "/detail")
    @ResponseBody
    public Map<String, Object> getDetectDetail(@RequestBody Detect detect) {
        Map<String, Object> detectRes = new HashMap<>();
        detectRes  = iDetectService.getDetectDetail(detect);
        return detectRes;
    }

    @RequestMapping(value = "/getDetectMainList")
    @ResponseBody
    public Map<String, Object> getDetectMainList() {
        //下层传递，分页查询
        List<Map> mainDetectList = iDetectService.getDetectMainList();
        Map<String, Object> res = new HashMap<String, Object>();
        res.put("data", mainDetectList);
        return res;
    }
}
