package backend.service;

import backend.entity.Area;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * back-end - IAreaService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface IAreaService {
    PageInfo<Area> getAreaByHelperList(int pageNum, int pageSize, Area area);
    int saveArea(Area area);
    int updateArea(Area area);
    int deleteArea(Area area);
    List<Map> getAreaDevice(int areaId);
    List<Map> getAreaAndManagerByAreaId(Area area);
    List getAreaOptList();
    Integer getAreaByUser(int userId);
}
