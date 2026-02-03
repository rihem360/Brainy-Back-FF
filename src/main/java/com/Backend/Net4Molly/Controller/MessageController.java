package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Services.MessageService;
import com.Backend.Net4Molly.models.Message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageController {
    private final MessageService messageService;
    @Autowired
    MessageController(MessageService messageService){
        this.messageService = messageService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> SaveMessage(
            @RequestBody List<Message> messageList
            ){
        messageService.saveMessages(messageList);
        return ResponseEntity.ok("Message saved");
    }
    @GetMapping("/get/{senderName}/{targetUserName}")
    public ResponseEntity<List<Message>> getConversation(
            @PathVariable String senderName,
            @PathVariable String targetUserName
    ){
        return ResponseEntity.ok(messageService.getConversation(senderName,targetUserName));
    }


}
