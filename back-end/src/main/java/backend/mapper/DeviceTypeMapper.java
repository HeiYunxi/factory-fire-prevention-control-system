package backend.mapper;

import backend.entity.DeviceType;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * back-end - DeviceTypeMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component

public interface DeviceTypeMapper {
   int saveDeviceType(DeviceType deviceType);
    DeviceType getDeviceType(DeviceType deviceType);
    int updateDeviceType(DeviceType deviceType);
    int deleteDeviceType(DeviceType deviceType);
    DeviceType checkRepeatTypeByName(String typeName);
    List getTypeList(DeviceType deviceType);
}
