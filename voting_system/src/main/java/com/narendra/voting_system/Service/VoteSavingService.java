package com.narendra.voting_system.Service;

import com.narendra.voting_system.Entity.VotedData;
import com.narendra.voting_system.Repository.CountingRepository;
import com.narendra.voting_system.Repository.VotedDataRepository;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.annotation.KafkaListener;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.stereotype.Service;

@Service
public class VoteSavingService {

    private final VotedDataRepository votedDataRepository;
    private final CountingRepository countingRepository;
    private final RedisService redisService;

    public VoteSavingService(VotedDataRepository votedDataRepository, CountingRepository countingRepository, RedisService redisService) {
        this.votedDataRepository = votedDataRepository;
        this.countingRepository = countingRepository;
        this.redisService = redisService;
    }



    // listen to kafka and save data to db
    @Transactional
    @KafkaListener(topics = "test", groupId = "save")
    public void saveDataToDb(ConsumerRecord<String, String> record){
        System.out.println("--------SAVE---------");
        System.out.println("key: ");
        System.out.println(record.key());
        System.out.println("val: ");
        System.out.println(record.value());
        System.out.println("--------------");
        VotedData votedData = VotedData.builder().userId(Integer.parseInt(record.key())).votedActorId(Integer.parseInt(record.value())).build();
        votedDataRepository.save(votedData);
        System.out.println("SAVED TO DB....");
    }
}
