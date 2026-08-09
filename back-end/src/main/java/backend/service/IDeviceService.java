package backend.service;

import backend.entity.Area;
import backend.entity.Device;
import backend.entity.DeviceType;
import backend.entity.User;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * back-end - IDeviceService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface IDeviceService {

    int saveDevice(Device device);
    int updateDevice(Device device);
    int deleteDevice(Device device);
    int selectLastId();
    Device checkRepeatByNo(String deviceNo);
    PageInfo<Map> getDeviceByHelperList(int currentPage, int pageSize, Device device);
    int saveDeviceArea(int deviceId, int areaId);
    int deleteDeviceArea(int deviceId);
    List<Map> deviceListByArea(Area area);
    int logDeviceFix(Device device);
    int logDeviceExp(Device device);
    int logDeviceEnable(Device device);
    Map getDevice(Device device);
    Map getInitiation(Device device);
    List<Map> getTypeDevice(Device device);
}
