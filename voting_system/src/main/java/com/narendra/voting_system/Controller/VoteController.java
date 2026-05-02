package com.narendra.voting_system.Controller;

import com.narendra.voting_system.Dto.VotedRequestDto;
import com.narendra.voting_system.Service.KafkaService;
import com.narendra.voting_system.Service.RedisService;
import com.narendra.voting_system.Service.VoteService;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.security.oauth2.core.user.OAuth2User;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
public class VoteController {

    private final VoteService voteService;
    private final RedisService redisService;
    private final KafkaService kafkaService;

    public VoteController(VoteService voteService, RedisService redisService, KafkaService kafkaService) {
        this.voteService = voteService;
        this.redisService = redisService;
        this.kafkaService = kafkaService;
    }

    //@PreAuthorize("isAuthenticated()")
//    @GetMapping("/vote/{actorId}")
//    public String voteToActor(@AuthenticationPrincipal OAuth2User principal, @PathVariable int actorId){
//        return voteService.voteToFavActor(principal, actorId);
//    }

    @GetMapping("/votescreen")
    public String voteScreen(HttpServletResponse httpServletResponse,
                             @CookieValue(value = "uid", required = false) String uid,
                             Model model) {
        //System.out.println(redisService.getNextId());
        if(uid == null){
            uid = redisService.getNextId().toString();
            Cookie cookie = new Cookie("uid", uid);
            cookie.setPath("/");
            cookie.setMaxAge(60*60*24*30);
            httpServletResponse.addCookie(cookie);
        }
        model.addAttribute("userId", uid);
        return "votingscreen";
    }

    @PostMapping("/vote")
    @ResponseBody
    public ResponseEntity<String> voteToActor(@RequestParam Integer userId, @RequestParam Integer votedActorId){
        if(redisService.doesUserExistsInRedis(userId.toString())){
            return ResponseEntity.badRequest().body("Already Voted");
        }else{
            // saving to redis
            redisService.storeUserIdInRedis(userId.toString());
            // send to kafka
            System.out.println("FROM Controller: ");
            System.out.println("uid: "+userId);
            System.out.println("voted: "+votedActorId);
            kafkaService.pushDataToKafka(userId.toString(), votedActorId.toString());
            return ResponseEntity.ok("Voted");
        }
    }

}
