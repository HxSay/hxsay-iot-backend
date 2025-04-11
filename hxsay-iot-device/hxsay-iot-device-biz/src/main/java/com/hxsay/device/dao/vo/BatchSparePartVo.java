package com.hxsay.device.dao.vo;

import com.hxsay.device.dao.pojo.SparePart;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BatchSparePartVo {
    private SparePart sparePart;
    private String errorMsg;
}
