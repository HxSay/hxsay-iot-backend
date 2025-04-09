package com.hxsay.device.Constants;

public enum DeviceNodeEnum {
    ROOT(0, "根设备"),
    CHILD(1, "子设备"),
    LEAF(2,"不可再分设备");

    private int code;
    private String desc;

    DeviceNodeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
