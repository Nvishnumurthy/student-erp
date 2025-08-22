package com.erp.notification_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;

public class EnrollmentConsumer {

    @KafkaListener(topics = "enrollment-topic" , groupId = "notification-group")
    public void consume(String msg){
                System.out.println("Notification received "+msg);
    }
}
