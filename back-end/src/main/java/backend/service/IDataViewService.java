package backend.service;

import backend.entity.News;

import java.util.Map;

/**
 * back-end - IDataViewService
 * TODO
 *
 * @author HeiYunxi 黑昀熙
 * @version 1.0
 */
public interface IDataViewService {
    Map<String,Object> getUserNum();
    Map<String, Object> getBarData();

    Map<String, Object> getPieData();

    Map<String, Object> getColumnarData();

    Map<String, Object> getLineData();
    Map<String, Object> getLineData2();
}
