package backend.service;

import backend.entity.DeviceType;

import java.util.List;

/**
 * back-end - IDeviceTypeService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface IDeviceTypeService {
    int saveDeviceType(DeviceType deviceType);
    DeviceType getDeviceType(DeviceType deviceType);
    int updateDeviceType(DeviceType deviceType);
    int deleteDeviceType(DeviceType deviceType);
    DeviceType checkRepeatTypeByName(String typeName);
    List getTypeList(DeviceType deviceType);
}
