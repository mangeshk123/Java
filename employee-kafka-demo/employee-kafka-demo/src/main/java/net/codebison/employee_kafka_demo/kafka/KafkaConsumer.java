package net.codebison.employee_kafka_demo.kafka;

import net.codebison.employee_kafka_demo.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private static final Logger Log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "javademo", groupId = "myGroup")
    public void consume(String message){
        Log.info(String.format("Message Received %s",message));
    }
}
