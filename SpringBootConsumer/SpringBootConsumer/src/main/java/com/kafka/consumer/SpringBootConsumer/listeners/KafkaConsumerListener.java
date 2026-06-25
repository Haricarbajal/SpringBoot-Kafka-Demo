package com.kafka.consumer.SpringBootConsumer.listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConsumerListener {
    private Logger LOGGER = LoggerFactory.getLogger(KafkaConsumerListener.class);


    @KafkaListener(topics = {"example-topic3"}, groupId = "group-id-ejemplo")//siempre se tiene que utilizar un group id para poder funcionar
    public void listener(String message){
        LOGGER.info("Mensaje Recibido es: " + message);
    }

}
