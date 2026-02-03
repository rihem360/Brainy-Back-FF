package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.MessageRepository;
import com.Backend.Net4Molly.models.Message.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MessageService{

private final MessageRepository messageRepository;
@Autowired
    MessageService(MessageRepository messageRepository){

    this.messageRepository = messageRepository;
}

public void saveMessage(String senderName,String targetUserName,String message){
    Message msg = new Message();
    msg.setSenderName(senderName);
    msg.setTargetUserName(targetUserName);
    msg.setMessage(message);
    msg.setDate(LocalDateTime.now().toString());
    messageRepository.save(msg);
}

public void saveMessages(List<Message> messages) {
       for (Message message : messages) {
           Message msg = new Message();
              msg.setSenderName(message.getSenderName());
              msg.setTargetUserName(message.getTargetUserName());
              msg.setMessage(message.getMessage());
              msg.setDate(LocalDateTime.now().toString());
                messageRepository.save(msg);
       }
}
public List<Message> getConversation(String senderName,String targetUserName){
    return messageRepository.findAllBySenderNameAndTargetUserName(senderName,targetUserName);
}
{

}


}
