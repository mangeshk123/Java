package net.codebison.employee_kafka_demo.kafka;

import net.codebison.employee_kafka_demo.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class JsonKafkaConsumer {
    private static Logger logger = LoggerFactory.getLogger(JsonKafkaConsumer.class);
    @KafkaListener(topics = "javademo_json", groupId = "myGroup")
    public void consume(User message){
        logger.info(String.format("Message Received %s",message.toString()));
    }
}
