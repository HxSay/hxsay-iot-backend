package com.hxsay.device.utils;

import lombok.Data;

// 连接类
@Data
class Connection {
    private String sourceId;
    private ConnectionPoint from;
    private String targetId;
    private ConnectionPoint to;

    public Connection(Graphic source, ConnectionPoint from, Graphic target, ConnectionPoint to) {
        this.sourceId = source.getGraphicId();
        this.from = from;
        this.targetId = target.getGraphicId();
        this.to = to;
    }

}
