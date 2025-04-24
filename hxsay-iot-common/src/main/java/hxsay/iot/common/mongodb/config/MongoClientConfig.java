package hxsay.iot.common.mongodb.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
public class MongoClientConfig {

    @Autowired
    private MongoDbConfigProperties mongoDbConfigProperties;

    @Bean
    public MongoClient mongoClient() {
        return MongoClients.create(mongoDbConfigProperties.getUri());
    }

}
