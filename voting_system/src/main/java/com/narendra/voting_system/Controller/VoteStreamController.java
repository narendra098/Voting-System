package com.narendra.voting_system.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.util.stream.Stream;


@Controller
public class VoteStreamController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;


    @GetMapping(value = "/stream")
    public String streamScreen(){
        return "streamscreen";
    }

    @GetMapping("/home")
    public String startStream() {

        return "index";
    }

}
