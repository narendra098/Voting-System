package com.narendra.voting_system.Service;

import jakarta.annotation.PostConstruct;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RedisService {

    private final StringRedisTemplate redisTemplate;
    private final String key = "user:lastId";
    private final String actor1key = "actor1:count";
    private final String actor2key = "actor2:count";
    private final String actor3key = "actor3:count";
    private final String actor4key = "actor4:count";

    public RedisService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Boolean doesUserExistsInRedis(String userId){
        return redisTemplate.hasKey(userId);
    }

    public void storeUserIdInRedis(String userId){
        redisTemplate.opsForValue().set(userId, "stored");
    }

    public void storeVoteCounts(String actorName, Integer count){

    }



    @PostConstruct
    public void init(){
        if(!redisTemplate.hasKey(key)){
            redisTemplate.opsForValue().set(key, "99");
        }
        if(!redisTemplate.hasKey("actor_keys")) {
            redisTemplate.opsForHash().put("actor_votes", "actor1", "0");
            redisTemplate.opsForHash().put("actor_votes", "actor2", "0");
            redisTemplate.opsForHash().put("actor_votes", "actor3", "0");
            redisTemplate.opsForHash().put("actor_votes", "actor4", "0");
        }
    }

    public Long getNextId(){
        return redisTemplate.opsForValue().increment(key);
    }

    public void incrementVoteCount(String actorId){
        redisTemplate.opsForHash().increment("actor_votes", actorId, 1);
    }

    public Map<String, Integer> getAllVoteCounts() {
        Map<Object, Object> entries = redisTemplate.opsForHash().entries("actor_votes");
        Map<String, Integer> result = new HashMap<>();
        entries.forEach((k, v) -> result.put((String) k, Integer.parseInt(v.toString())));
        return result;
    }

    public String checkAndStoreUserId(String userId){
        Boolean exists = redisTemplate.hasKey(userId);
        if(exists){
            return "Already Voted!!!";
        } else{
            redisTemplate.opsForValue().set(userId, "stored in redis");
            return "Yay, Voted!!";
        }
    }

}
