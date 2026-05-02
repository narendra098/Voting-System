package com.narendra.voting_system.Service;

//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class VoteService {

     private final RedisService redisService;
    private final KafkaTemplate<String, Integer> kafkaTemplate;

    public VoteService(RedisService redisService, KafkaTemplate<String, Integer> kafkaTemplate) {
        this.redisService = redisService;
        this.kafkaTemplate = kafkaTemplate;
    }



    public void testVoteToFavActor(){
        HashMap<String, Integer> map = new HashMap<>();
        map.put("john.doe@gmail.com", 1);
        map.put("emma.watson@yahoo.com", 2);
        map.put("alex.smith@outlook.com", 3);
        map.put("sophia.jones@gmail.com", 2);
        map.put("michael.brown@hotmail.com", 1);

        map.put("linda.green@gmail.com", 3);
        map.put("david.clark@yahoo.com", 2);
        map.put("olivia.white@outlook.com", 1);
        map.put("james.hall@gmail.com", 3);
        map.put("isabella.lewis@yahoo.com", 2);

        map.put("charles.king@gmail.com", 1);
        map.put("mia.turner@outlook.com", 3);
        map.put("henry.adams@yahoo.com", 2);
        map.put("ava.scott@gmail.com", 1);
        map.put("ethan.walker@hotmail.com", 3);

        map.put("amelia.harris@gmail.com", 2);
        map.put("daniel.evans@yahoo.com", 1);
        map.put("grace.morris@outlook.com", 3);
        map.put("lucas.baker@gmail.com", 2);
        map.put("zoe.martin@yahoo.com", 1);

//        map.entrySet().stream()
//                .forEach(entry -> kafkaTemplate.send("test", entry.getKey(), entry.getValue()));

    }
}
