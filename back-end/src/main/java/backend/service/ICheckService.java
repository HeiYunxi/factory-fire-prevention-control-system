package backend.service;

import backend.entity.Check;
import backend.entity.Device;

import java.util.List;
import java.util.Map;

/**
 * back-end - ICheckService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface ICheckService {
    List<Map> getCheckList(Check check,int userId);
    int finishCheck(Check check);
    int logFix(Check check);
    int logExp(Check check);
    int logNextCheck(Check check);
    List<Map> getDeviceCheckLog(Check check);
}
