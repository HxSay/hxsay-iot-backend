package com.hxsay.monitor.parses;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.time.Instant;
import java.time.ZoneId;

public class RopewayMessageParser {
    public RopewayParsedMessage parseMessage(byte[] buffer) {
        RopewayParsedMessage message = new RopewayParsedMessage();
        ByteBuffer byteBuffer = ByteBuffer.wrap(buffer).order(ByteOrder.LITTLE_ENDIAN);

        // 字段 1：ropewayId
        message.ropewayId = byteBuffer.getShort() & 0xFFFF;

        // 字段 2：ssId
        message.ssId = byteBuffer.getShort() & 0xFFFF;

        // 字段 3：latitude
        message.latitude = byteBuffer.getInt();

        // 字段 4：longitude
        message.longitude = byteBuffer.getInt();

        // 字段 5：ellipsoidAltitude
        message.ellipsoidAltitude = byteBuffer.getInt();

        // 字段 6：altitude
        message.altitude = byteBuffer.getInt();

        // 字段 7：northSpeed
        message.northSpeed = byteBuffer.getShort();

        // 字段 8：eastSpeed
        message.eastSpeed = byteBuffer.getShort();

        // 字段 9：southSpeed
        message.southSpeed = byteBuffer.getShort() & 0xFFFF;

        // 字段 10：speed
        message.speed = byteBuffer.getShort() & 0xFFFF;

        // 字段 11：distance
        message.distance = byteBuffer.getInt();

        // 字段 12：rollAngle
        message.rollAngle = byteBuffer.getShort() & 0xFFFF;

        // 字段 13：pitchAngle
        message.pitchAngle = byteBuffer.getShort();

        // 字段 14：courseAngle
        message.courseAngle = byteBuffer.getInt();

        // 字段 15：createTime
        int createTimeStamp = byteBuffer.getInt();
        message.createTime = Instant.ofEpochSecond(createTimeStamp).atZone(ZoneId.systemDefault()).toLocalDateTime();

        return message;
    }
}