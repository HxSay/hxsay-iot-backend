package com.hxsay.monitor.parses;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * 解析吊箱定位倾角度的解析器
 */
public class PLCMsgParser {

    public void parseMessage(byte[] buffer) {
        ByteBuffer byteBuffer = ByteBuffer.wrap(buffer).order(ByteOrder.LITTLE_ENDIAN);

        // 字段 1：ropewayId
        int ropewayId = byteBuffer.getShort() & 0xFFFF;
        System.out.println("ropewayId: " + ropewayId);

        // 字段 2：ssId
        int ssId = byteBuffer.getShort() & 0xFFFF;
        System.out.println("ssId: " + ssId);

        // 字段 3：latitude
        int latitude = byteBuffer.getInt();
        System.out.println("latitude: " + latitude);

        // 字段 4：longitude
        int longitude = byteBuffer.getInt();
        System.out.println("longitude: " + longitude);

        // 字段 5：ellipsoidAltitude
        int ellipsoidAltitude = byteBuffer.getInt();
        System.out.println("ellipsoidAltitude: " + ellipsoidAltitude);

        // 字段 6：altitude
        int altitude = byteBuffer.getInt();
        System.out.println("altitude: " + altitude);

        // 字段 7：northSpeed
        short northSpeed = byteBuffer.getShort();
        System.out.println("northSpeed: " + northSpeed);

        // 字段 8：eastSpeed
        short eastSpeed = byteBuffer.getShort();
        System.out.println("eastSpeed: " + eastSpeed);

        // 字段 9：southSpeed
        int southSpeed = byteBuffer.getShort() & 0xFFFF;
        System.out.println("southSpeed: " + southSpeed);

        // 字段 10：speed
        int speed = byteBuffer.getShort() & 0xFFFF;
        System.out.println("speed: " + speed);

        // 字段 11：distance
        int distance = byteBuffer.getInt();
        System.out.println("distance: " + distance);

        // 字段 12：rollAngle
        int rollAngle = byteBuffer.getShort() & 0xFFFF;
        System.out.println("rollAngle: " + rollAngle);

        // 字段 13：pitchAngle
        short pitchAngle = byteBuffer.getShort();
        System.out.println("pitchAngle: " + pitchAngle);

        // 字段 14：courseAngle
        int courseAngle = byteBuffer.getInt();
        System.out.println("courseAngle: " + courseAngle);

        // 字段 15：createTime
        int createTimeStamp = byteBuffer.getInt();
        LocalDateTime createTime = Instant.ofEpochSecond(createTimeStamp).atZone(ZoneId.systemDefault()).toLocalDateTime();
        System.out.println("createTime: " + createTime);
    }
}    