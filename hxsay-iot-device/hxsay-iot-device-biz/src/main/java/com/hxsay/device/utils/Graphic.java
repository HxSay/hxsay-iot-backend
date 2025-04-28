package com.hxsay.device.utils;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.hxsay.device.utils.ConnectionPoint.*;

@Data
class Graphic {
    //轨道图元
    public static int TYPE_TRACK = 0;
    public static int TYPE_CROSS = 1;
    public static int TYPE_OTHER = 2;

    /**
     * 0 - 轨道图元
     * 1 - 道岔图元
     * 2 - 其它图元
     */
    private String type;
    private String graphicId;
    private List<ConnectionPoint> connectionPoints;
    private List<Connection> connections;
    private List<Graphic> neighbors;

    public Graphic(int type) {
        this.graphicId = UUID.randomUUID().toString();
        this.connectionPoints = new ArrayList<>();
        if(type == TYPE_TRACK){
            this.type = "轨道图元";
            connectionPoints.add(new ConnectionPoint(POINT_IN));
            connectionPoints.add(new ConnectionPoint(POINT_OUT));
        }else if(type == TYPE_CROSS){
            this.type = "道岔图元";
            connectionPoints.add(new ConnectionPoint(POINT_IN));
            connectionPoints.add(new ConnectionPoint(POINT_OUT));
            connectionPoints.add(new ConnectionPoint(POINT_CROSS));
        }else {
            this.type = "其它图元";
        }
        this.connections = new ArrayList<>();
        this.neighbors = new ArrayList<>();
    }
    @JSONField(serialize = false)
    public void addConnectionPoint(ConnectionPoint point) {
        connectionPoints.add(point);
    }
    @JSONField(serialize = false)
    public List<ConnectionPoint> getConnectionPoints() {
        return connectionPoints;
    }
    @JSONField(serialize = false)
    public ConnectionPoint getOutPoint() {
        for (ConnectionPoint point : connectionPoints) {
            if (point.getId() == POINT_OUT) {
                return point;
            }
        }
        return null;
    }

    @JSONField(serialize = false)
    public ConnectionPoint getInPoint() {
        for (ConnectionPoint point : connectionPoints) {
            if (point.getId() == POINT_IN) {
                return point;
            }
        }
        return null;
    }

    @JSONField(serialize = false)
    public ConnectionPoint getCrossPoint() {
        for (ConnectionPoint point : connectionPoints) {
            if (point.getId() == POINT_CROSS) {
                return point;
            }
        }
        return null;
    }

    public void connect(ConnectionPoint from, Graphic target, ConnectionPoint to) {
        if (connectionPoints.contains(from) && target.getConnectionPoints().contains(to)) {
            Connection connection = new Connection(this, from, target, to);
            connections.add(connection);
            if(!neighbors.contains(target)){
                neighbors.add(target);
            }
        } else {
            System.out.println("Invalid connection points.");
        }
    }

    @Override
    public String toString() {
        return "ConcreteGraphic";
    }
}