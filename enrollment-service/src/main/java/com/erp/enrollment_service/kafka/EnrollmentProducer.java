package com.erp.enrollment_service.kafka;


import org.apache.kafka.common.protocol.types.Field;
import org.springframework.kafka.core.KafkaTemplate;

public class EnrollmentProducer {

    private static KafkaTemplate<String , String> kafkaTemplate;
    public EnrollmentProducer(KafkaTemplate<String ,String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public static void sendEnrollmentNotification(String msg){
        kafkaTemplate.send("enrollment-topic",msg);
    }
}
