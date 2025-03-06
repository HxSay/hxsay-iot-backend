package com.hxsay.module.system.dao.constants;

import lombok.Data;
import lombok.Getter;

import java.util.Arrays;

@Getter
public enum MenuTypeEnum {
    DIRECTORY(0, "目录"), 
    MENU(1, "菜单"),
    BUTTON(2, "按钮");

    private final int code;
    private final String desc;

    MenuTypeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    // 根据code反查枚举
    public static MenuTypeEnum getByCode(int code) {
        return Arrays.stream(values())
            .filter(e -> e.code == code)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("无效菜单类型码:" + code));
    }
}