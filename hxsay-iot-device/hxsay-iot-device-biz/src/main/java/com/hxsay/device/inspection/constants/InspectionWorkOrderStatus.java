package com.hxsay.device.inspection.constants;

public enum InspectionWorkOrderStatus {
    UNKNOWN_STATUS(-1, "未知状态"),
    INITIALIZED(0, "初始化"),
    ISSUED(1, "已下发"),
    SUBMITTED(2, "已提交"),
    APPROVED(3, "已审核"),
    COMPLETED(4, "已完成");

    private final int code;
    private final String description;

    InspectionWorkOrderStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static InspectionWorkOrderStatus getByCode(int code) {
        for (InspectionWorkOrderStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未找到对应巡检工单状态的代码: " + code);
    }
}    