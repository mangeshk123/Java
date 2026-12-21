package net.codebison.employee_kafka_demo.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic employeeDemoTopic(){
        return TopicBuilder.name("javademo")
                .build();
    }

    @Bean
    public NewTopic employeeJsonDemoTopic(){
        return TopicBuilder.name("javademo_json")
                .build();
    }
}
