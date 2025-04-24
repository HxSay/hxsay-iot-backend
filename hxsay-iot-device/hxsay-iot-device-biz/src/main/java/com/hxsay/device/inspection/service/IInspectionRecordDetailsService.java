package com.hxsay.device.inspection.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.inspection.dao.InspectionRecordDetail;
import com.hxsay.device.inspection.dao.dto.InspectionRecordDetailsReqDto;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-22
 */
public interface IInspectionRecordDetailsService extends IService<InspectionRecordDetail> {
    void addInspectionDetails(InspectionRecordDetailsReqDto dto);
    /**
     * 根据设备id查询巡检项配置
     */
    List<InspectionRecordDetail> getInspectionRecordDetailByDeviceId(Long companyId,Long deviceId);
    void isDetailIdExist(String checkItemIds);
}
