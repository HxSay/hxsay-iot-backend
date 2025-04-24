package hxsay.iot.common.mongodb;

import lombok.Data;

@Data
public class MongoConstants {
    /**
     * 巡检mongo数据库名称
     */
    public static final String INSPECTION_DATABASE = "inspection_database";
    /**
     * 日常巡检记录数据库表名称
     */
    public static final String DAILY_INSPECTION_RECORD_COLLECTION = "daily_inspection_record_collection";
}
