package com.hxsay.device.utils;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
class Graphic {
    private List<ConnectionPoint> connectionPoints;
    private List<Connection> connections;

    public Graphic() {
        this.connectionPoints = new ArrayList<>();
        this.connections = new ArrayList<>();
    }

    public void addConnectionPoint(ConnectionPoint point) {
        connectionPoints.add(point);
    }

    public List<ConnectionPoint> getConnectionPoints() {
        return connectionPoints;
    }

    public void connect(ConnectionPoint from, Graphic target, ConnectionPoint to) {
        if (connectionPoints.contains(from) && target.getConnectionPoints().contains(to)) {
            Connection connection = new Connection(this, from, target, to);
            connections.add(connection);
            System.out.println("Connected: " + from.getId() + " of " + this + " to " + to.getId() + " of " + target);
        } else {
            System.out.println("Invalid connection points.");
        }
    }

    @Override
    public String toString() {
        return "ConcreteGraphic";
    }
}