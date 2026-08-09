package backend.service.impl;

import backend.entity.DeviceType;
import backend.mapper.AreaMapper;
import backend.mapper.DeviceTypeMapper;
import backend.service.IDeviceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * back-end - DeviceTypeServiceImpl
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Service
@Transactional
public class DeviceTypeServiceImpl implements IDeviceTypeService {

    @Autowired
    DeviceTypeMapper deviceTypeMapper;

    @Override
    public int saveDeviceType(DeviceType deviceType) {
        deviceType.setCreate_time(new Date());
        deviceType.setUpdate_time(new Date());
        return deviceTypeMapper.saveDeviceType(deviceType);
    }

    @Override
    public DeviceType getDeviceType(DeviceType deviceType) {
        return deviceTypeMapper.getDeviceType(deviceType);
    }

    @Override
    public int updateDeviceType(DeviceType deviceType) {
        deviceType.setUpdate_time(new Date());
        return deviceTypeMapper.updateDeviceType(deviceType);
    }

    @Override
    public int deleteDeviceType(DeviceType deviceType) {
        return deviceTypeMapper.deleteDeviceType(deviceType);
    }

    @Override
    public DeviceType checkRepeatTypeByName(String typeName) {
        return  deviceTypeMapper.checkRepeatTypeByName(typeName);
    }

    @Override
    public List getTypeList(DeviceType deviceType) {
        return  deviceTypeMapper.getTypeList(deviceType);
    }
}
