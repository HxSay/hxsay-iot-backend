package hxsay.iot.common.mongodb.service;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.result.InsertOneResult;
import jakarta.annotation.Resource;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.print.Doc;
import java.util.List;

@Component
public class HxMongoUtils {
    @Resource
    @Lazy
    MongoClient mongoClient;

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
}
