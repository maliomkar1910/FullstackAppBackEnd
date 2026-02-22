package com.Practice.FullstackApp.Controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Practice.FullstackApp.Entity.Message;
import com.Practice.FullstackApp.Repository.MessageRepository;

@RestController // Tells Spring this handles API requests
@RequestMapping("/api/messages") // The base URL for this controller
@CrossOrigin(origins = "http://localhost:3000") // IMPORTANT: Allows your React app to talk to Spring Boot
public class MessageController {

    @Autowired
    private MessageRepository messageRepository;

    @PostMapping // Listens for HTTP POST requests (used for creating data)
    public Message saveMessage(@RequestBody Message message) {
        // @RequestBody takes the JSON sent by React and turns it into a Java Message object
        return messageRepository.save(message); // Saves it to Postgres!
    }
    @GetMapping
    public List<Message> getMessages() {
        return messageRepository.findAll();
    }

}
