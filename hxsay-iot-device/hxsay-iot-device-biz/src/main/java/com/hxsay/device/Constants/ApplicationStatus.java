package com.hxsay.device.Constants;

public enum ApplicationStatus {
    UNKNOWN_STATUS(-1, "未知状态"),
    PENDING_REVIEW(0, "待审核"),
    REVIEWED(1, "已审核"),
    RECEIVED(2, "已领用");

    private final int code;
    private final String description;

    ApplicationStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static ApplicationStatus fromCode(int code) {
        for (ApplicationStatus status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知的状态码: " + code);
    }
}    