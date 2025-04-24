package com.hxsay.device.inspection.service;

import com.hxsay.device.inspection.dao.InspectionRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author hxsay
 * @since 2025-04-22
 */
public interface IInspectionRecordService extends IService<InspectionRecord> {
    void addDeviceInspectionRecord(@RequestBody InspectionRecord record);
}
