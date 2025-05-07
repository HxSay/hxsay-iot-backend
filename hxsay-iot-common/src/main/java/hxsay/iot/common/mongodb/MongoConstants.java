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

    /**
     * 周检记录数据库表名称
     */
    public static final String WEEKLY_INSPECTION_RECORD_COLLECTION = "weekly_inspection_record_collection";
    public static final String MONTHLY_INSPECTION_RECORD_COLLECTION = "monthly_inspection_record_collection";
    public static final String QUARTERLY_INSPECTION_RECORD_COLLECTION = "quarterly_inspection_record_collection";
    public static final String YEARLY_INSPECTION_RECORD_COLLECTION = "yearly_inspection_record_collection";

    /**
     * IOT数据相关DB
     */
    public static final String IOT_DATABASE = "iot_database";
}
