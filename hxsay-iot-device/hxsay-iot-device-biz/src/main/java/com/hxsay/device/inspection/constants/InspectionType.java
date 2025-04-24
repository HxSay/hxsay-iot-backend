package com.hxsay.device.inspection.constants;

public enum InspectionType {
    DAILY_INSPECTION(1, "日检"),
    WEEKLY_INSPECTION(2, "周检"),
    MONTHLY_INSPECTION(3, "月检"),
    SEMIANNUAL_INSPECTION(4, "半年检"),
    ANNUAL_INSPECTION(5, "年检");

    private final int code;
    private final String description;

    InspectionType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static InspectionType getByCode(int code) {
        for (InspectionType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("未找到对应巡检类型的代码: " + code);
    }
}