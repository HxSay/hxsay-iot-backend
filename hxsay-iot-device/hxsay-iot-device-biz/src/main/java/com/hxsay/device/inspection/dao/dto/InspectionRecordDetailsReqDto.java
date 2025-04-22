package com.hxsay.device.inspection.dao.dto;

import com.hxsay.device.inspection.dao.InspectionRecordDetail;
import lombok.Data;

import java.util.List;

@Data
public class InspectionRecordDetailsReqDto {
    private Long deviceId;
    private Long deviceName;
    private List<InspectionRecordDetail> detailsList;
}
