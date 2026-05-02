package com.narendra.voting_system.Service;

import com.narendra.voting_system.Controller.VoteStreamController;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.function.Function;
import java.util.function.Supplier;

@Service
public class VoteStreamingService {

    private final VoteStreamController voteStreamController;
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final RedisService redisService;

    public VoteStreamingService(VoteStreamController voteStreamController, SimpMessagingTemplate simpMessagingTemplate, RedisService redisService) {
        this.voteStreamController = voteStreamController;
        this.simpMessagingTemplate = simpMessagingTemplate;
        this.redisService = redisService;
    }

    // listen to kafka and stream
    @KafkaListener(topics = "test", groupId = "stream")
    public void streamVotes(ConsumerRecord<String, String> record){

        System.out.println("--------STREAM---------");
        System.out.println("key: ");
        System.out.println(record.key());
        System.out.println("val: ");
        System.out.println(record.value());
        System.out.println("--------------");
        int votedActorId = Integer.parseInt(record.value());

        redisService.incrementVoteCount("actor"+votedActorId);

        System.out.println("from redis: ");
        System.out.println(redisService.getAllVoteCounts());


        simpMessagingTemplate.convertAndSend("/topic/values", redisService.getAllVoteCounts());

    }
}
