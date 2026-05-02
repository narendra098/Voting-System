package com.narendra.voting_system.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Component
public class ConsumerService {

   @KafkaListener(topics="test")
   public void listen(String message){
       System.out.println("RECEIVED: "+message);
   }
}
