package com.hxsay.device.dao.param;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SparePartStockInParam {
    private Long sparePartId;

    private String sparePartNo;

    private String sparePartName;

    /**
     * 入库备件数量
     */
    private Integer stockInQuantity;

    /**
     * 仓库位置
     */
    private String storageLocation;

    /**
     * 库存更新时间
     */
    @TableField("last_update_time")
    private LocalDateTime lastUpdateTime;
}
