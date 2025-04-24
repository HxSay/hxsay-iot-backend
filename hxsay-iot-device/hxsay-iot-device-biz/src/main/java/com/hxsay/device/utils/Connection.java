package com.hxsay.device.utils;

// 连接类
class Connection {
    private Graphic source;
    private ConnectionPoint from;
    private Graphic target;
    private ConnectionPoint to;

    public Connection(Graphic source, ConnectionPoint from, Graphic target, ConnectionPoint to) {
        this.source = source;
        this.from = from;
        this.target = target;
        this.to = to;
    }

    public Graphic getSource() {
        return source;
    }

    public ConnectionPoint getFrom() {
        return from;
    }

    public Graphic getTarget() {
        return target;
    }

    public ConnectionPoint getTo() {
        return to;
    }
}
