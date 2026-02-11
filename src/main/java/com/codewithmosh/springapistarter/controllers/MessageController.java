package com.codewithmosh.springapistarter.controllers;

import com.codewithmosh.springapistarter.entities.Message;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    @RequestMapping("/hello")
    public Message sayHello() {
        //RESOURCE
        return new Message ("hello world","GG");
    }
}
