package com.hxsay.device.inspection.service;

import com.hxsay.device.inspection.dao.InspectionRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hxsay.device.inspection.dao.dto.InsRecordDto;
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
public interface IInspectionRecordService extends IService<InspectionRecord> {
    void addDeviceInspectionRecord( InspectionRecord record);
    void addDailyInspectionRecord(InsRecordDto dto);
    //todo 同理可开发，周巡检、月巡检、年巡检相关工单配置功能

    /**
     * 将当前用户所需要处理的巡检工单，拉取出来
     * @param userId
     * @param inspectionType
     * @param pageNum
     * @param pageSize
     * @return
     */
    List<InsRecordDto> listRecordByUserId(Long userId,
                                          Integer inspectionType,
                                          Integer pageNum,
                                          Integer pageSize);

    /**
     * 用户填报的工单，会生成一条新的mongdb记录，并且状态改成已填报
     * @param dto
     */
    void fillInspectionRecord(InsRecordDto dto);
    void auditRecord(InsRecordDto dto);

}
