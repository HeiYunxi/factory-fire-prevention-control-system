package backend.service.impl;

import backend.entity.Area;
import backend.entity.Menu;
import backend.mapper.MenuMapper;
import backend.service.IAreaService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import backend.mapper.AreaMapper;


/**
 * back-end - AreaServiceImpl
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
@Transactional
public class AreaServiceImpl implements IAreaService {

    @Autowired
    AreaMapper areaMapper;

    @Override
    public PageInfo<Area> getAreaByHelperList(int pageNum, int pageSize, Area area) {
        PageHelper.startPage(pageNum, pageSize);
        //分页查询
        List<Area> areaList = areaMapper.queryAreaList(area);
        //得到分页的结果对象
        PageInfo<Area> areaPageInfo = new PageInfo<>(areaList);
        return areaPageInfo;
    }

    @Override
    public int saveArea(Area area) {
       area.setCreate_time(new Date());
       area.setUpdate_time(new Date());
       return areaMapper.saveArea(area);
    }

    @Override
    public int updateArea(Area area) {
        area.setUpdate_time(new Date());
        return areaMapper.updateArea(area);
    }

    @Override
    public int deleteArea(Area area) {
        return areaMapper.deleteArea(area);
    }

    @Override
    public List<Map> getAreaDevice(int areaId) {
        return areaMapper.getAreaDevice(areaId);
    }

    @Override
    public List<Map> getAreaOptList() {
        return areaMapper.getAreaOptList();
    }

    @Override
    public Integer getAreaByUser(int userId) {
        return areaMapper.getAreaByUser(userId);
    }

    @Override
    public List<Map> getAreaAndManagerByAreaId(Area area) {
        return areaMapper.getAreaAndManagerByAreaId(area);
    }

}
