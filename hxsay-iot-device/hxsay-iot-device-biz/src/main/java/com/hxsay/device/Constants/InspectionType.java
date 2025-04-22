package com.hxsay.device.Constants;

/**
 * 巡检计划类型枚举类
 */
public enum InspectionType {
    DAILY_CHECK(1, "日检"),
    WEEKLY_CHECK(2, "周检"),
    MONTHLY_CHECK(3, "月检"),
    HALF_YEAR_CHECK(4, "半年检"),
    YEARLY_CHECK(5, "年检");

    private int code;
    private String description;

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

    // 根据code获取对应的枚举实例
    public static InspectionType getByCode(int code) {
        for (InspectionType type : InspectionType.values()) {
            if (type.getCode() == code) {
                return type;
            }
        }
        return null;
    }
}