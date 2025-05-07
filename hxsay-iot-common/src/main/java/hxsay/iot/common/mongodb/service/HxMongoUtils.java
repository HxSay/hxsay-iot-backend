package hxsay.iot.common.mongodb.service;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.result.InsertOneResult;
import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import jakarta.annotation.Resource;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import javax.print.Doc;
import java.sql.Date;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class HxMongoUtils {
    @Resource
    @Lazy
    MongoClient mongoClient;

    @Resource
    @Lazy
    MongoTemplate mongoTemplate;


    private final ConcurrentHashMap<String,Boolean> collectionCache = new ConcurrentHashMap<>();


    /**
     * 获取MongoDB数据库实例，collection
     */
    public MongoCollection<Document> getCollection(String dataBase, String collectionName) {
        MongoCollection<Document> collection = mongoClient.getDatabase(dataBase).getCollection(collectionName);
        return collection;
    }

    /**
     * 插入单个文档到制定的数据库和集合
     */
    public InsertOneResult insertOne(String dataBase, String collectionName, Document document) {
        MongoCollection<Document> collection = getCollection(dataBase, collectionName);
        InsertOneResult result = collection.insertOne(document);
        return result;
    }

    /**
     * 插入多个文档到制定的数据库和集合
     * @param dataBase
     * @param collectionName
     * @param document
     */
    public void insertMany(String dataBase, String collectionName, List< Document> document) {
        MongoCollection<Document> collection = getCollection(dataBase, collectionName);
        collection.insertMany(document);
    }
    /**
     * 根据过滤条件查询指定数据库和集合中的文档
     */
    public List<Document> find(String dataBase, String collectionName, Document filter) {
        MongoCollection<Document> collection = getCollection(dataBase, collectionName);
        List<Document> documents = collection.find(filter).into(null);
        return documents;
    }

    /**
     * 查询指定数据库和集合中的所有文档
     */
    public List<Document> findAll(String dataBase, String collectionName) {
        MongoCollection<Document> collection = getCollection(dataBase, collectionName);
        List<Document> documents = collection.find().into(null);
        return documents;
    }

    /**
     * 根据过滤条件更新指定数据库和集合中的单个文档
     */
    public void updateOne(String dataBase, String collectionName, Document filter, Document update) {
        MongoCollection<Document> collection = getCollection(dataBase, collectionName);
        collection.updateOne(filter, update);
    }
    /**
     * 根据过滤条件更新指定数据库和集合中的多个文档
     */
    public void updateMany(String dataBase, String collectionName, Document filter, Document update) {
        MongoCollection<Document> collection = getCollection(dataBase, collectionName);
        collection.updateMany(filter, update);
    }

    /**
     * 根据过滤条件删除指定数据库和集合中的单个文档
     */
    public void deleteOne(String dataBase, String collectionName, Document filter) {
        MongoCollection<Document> collection = getCollection(dataBase, collectionName);
        collection.deleteOne(filter);
    }

    /**
     * 根据过滤条件删除指定数据库和集合中的多个文档
     */
    public void deleteMany(String dataBase, String collectionName, Document filter) {
        MongoCollection<Document> collection = getCollection(dataBase, collectionName);
        collection.deleteMany(filter);
    }

    /**
     * 按周来查询数据
     * @param dataBase
     * @param collectionName
     * @param document
     */
    public void saveDataWeekly(String dataBase, String collectionName, List<Document> document){
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int week = calendar.get(Calendar.WEEK_OF_YEAR);
        String collectionNameWeekly = collectionName + "_" + year + "_" + week;
        insertMany(dataBase, collectionNameWeekly, document);

    }

    public void savteDataWeeklySafty(String dataBase, String collectionName, List<Document> document){
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int week = calendar.get(Calendar.WEEK_OF_YEAR);
        String collectionNameWeekly = collectionName + "_" + year + "_" + week;
        //检查集合是否已经在缓存当中
        if(!collectionCache.containsKey(collectionNameWeekly)){
            // 使用putIfAbsent方法，保证只有一个线程能够创建集合，如果集合已经存在，则不执行任何操作
            collectionCache.putIfAbsent(collectionNameWeekly,true);
        }
        //mongdb的本身插入操作是具有原子性的
        insertMany(dataBase, collectionNameWeekly, document);
    }

    /**
     * 根据某个固定的时间节点查询iot数据
     * @param topic
     * @param time
     * @return
     */
    public Document findDocByWeek(String topic, LocalDateTime time){
        Date date = Date.valueOf(time.toLocalDate());

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int year = calendar.get(Calendar.YEAR);
        int week = calendar.get(Calendar.WEEK_OF_YEAR);
        String collectionName = topic + "_" + year + "_" + week;
        //根据主键查询当前的秒数, 遍历每个文档，从 _id 中解析出时间并与目标时间比较
        Query query = new Query(
                Criteria.where("id").elemMatch(Criteria.where("timestamp").is(date.getTime()/1000))
        );

        Document document = mongoTemplate.findOne(query,
                Document.class,
                collectionName);
        if(document == null){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.MONGODB_FIND_ERROR);
        }
        return document;
    }
}
