package backend.service.impl;

import backend.entity.News;
import backend.mapper.DataViewMapper;
import backend.service.IDataViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * back-end - DataViewServiceImpl
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
public class DataViewServiceImpl implements IDataViewService {
    @Autowired
    DataViewMapper dataViewMapper;

    @Override
    public Map<String, Object> getUserNum() {
        HashMap<String, Object> res = new HashMap<>();
        res.put("userNum", dataViewMapper.getUserNum());
        return res;
    }

    @Override
    public Map<String, Object> getBarData() {
        HashMap<String, Object> res = new HashMap<>();
        res.put("data", dataViewMapper.getBarData());
        return res;
    }

    @Override
    public Map<String, Object> getPieData() {
        HashMap<String, Object> res = new HashMap<>();
        res.put("data", dataViewMapper.getPieData());
        return res;
    }

    @Override
    public Map<String, Object> getColumnarData() {
        HashMap<String, Object> res = new HashMap<>();
        res.put("data", dataViewMapper.getColumnarData());
        return res;
    }

    @Override
    public Map<String, Object> getLineData() {
        HashMap<String, Object> res = new HashMap<>();
        res.put("data", dataViewMapper.getLineData());
        return res;
    }

    @Override
    public Map<String, Object> getLineData2() {
        HashMap<String, Object> res = new HashMap<>();
        res.put("data", dataViewMapper.getLineData2());
        return res;
    }


}
