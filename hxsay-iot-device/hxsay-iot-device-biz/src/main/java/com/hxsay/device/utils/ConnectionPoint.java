package com.hxsay.device.utils;

// 连接点类
class ConnectionPoint {
    //入口节点
    public static int POINT_IN = 1;
    //出口节点
    public static int POINT_OUT = 2;
    //道岔节点
    public static int POINT_CROSS = 3;
    private int id;

    public ConnectionPoint(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}