package backend.mapper;

import backend.entity.Check;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * back-end - CheckMapper
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
@Component
public interface CheckMapper {
    int createCheck(Check check);
    List<Map> getCheckList(@Param("check")Check check, @Param("userId")int userId);
   int logFix(Check check);
    int logExp(Check check);
   int update(Check check);
    List<Map> getDeviceCheckLog(Check check);
    Check getLastCheck(Check check);
}
