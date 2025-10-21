package com.alvis.start_spring.controllers;

import com.alvis.start_spring.entities.Message;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {
    @RequestMapping("/message")
    public Message getMessage() {
        return new Message("Hello, World2222!");
    }
}
