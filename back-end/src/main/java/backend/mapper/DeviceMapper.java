package backend.mapper;

import backend.entity.Area;
import backend.entity.Device;
import backend.entity.Role;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * back-end - DeviceMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component
public interface DeviceMapper {
    int saveDevice(Device device);
    int update(Device device);
    int delete(Device device);
    int updateStatus(Device device);
    int selectLastId();
    Device checkRepeatByNo(String deviceNo);
    List<Map> queryDeviceList(Device device);
    int deleteDeviceArea(Map map);
    int updateDeviceArea(Map map);
    List<Map> deviceListByArea(Area area);
    Map getPeriod(Device device);
    Map getDevice(Device device);
    Map getInitiation(Device device);
    List<Map> getTypeDevice(Device device);
}
