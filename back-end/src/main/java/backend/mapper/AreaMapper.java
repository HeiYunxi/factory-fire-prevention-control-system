package backend.mapper;

import backend.entity.Area;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * back-end - areaMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component

public interface AreaMapper {

    List<Area> queryAreaList(Area area);
    int saveArea(Area area);
    int updateArea(Area area);
    int deleteArea(Area area);
    List<Map> getAreaDevice(int areaId);
    List<Map> getAreaOptList();
    List<Map> getAreaAndManagerByAreaId(Area area);
    Integer getAreaByUser(int userId);
}
