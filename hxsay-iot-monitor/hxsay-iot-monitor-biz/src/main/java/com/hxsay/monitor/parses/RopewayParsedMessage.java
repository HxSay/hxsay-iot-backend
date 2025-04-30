package com.hxsay.monitor.parses;

import java.time.LocalDateTime;

public class RopewayParsedMessage {
    int ropewayId;
    int ssId;
    int latitude;
    int longitude;
    int ellipsoidAltitude;
    int altitude;
    short northSpeed;
    short eastSpeed;
    int southSpeed;
    int speed;
    int distance;
    int rollAngle;
    short pitchAngle;
    int courseAngle;
    LocalDateTime createTime;

    // 可以添加构造函数或者 getter/setter 方法，这里省略了
}
