package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Services.NotificationService;
import com.Backend.Net4Molly.Services.ParticipantService;
import com.Backend.Net4Molly.models.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@CrossOrigin
@RequestMapping("/notification")
public class NotificationController {

    private final NotificationService notificationService;
    private final ParticipantService participantService;
    @Autowired
    public NotificationController(NotificationService notificationService, ParticipantService participantService) {
        this.notificationService = notificationService;
        this.participantService = participantService;
    }
    @GetMapping("/all/{id_client}")
   public ResponseEntity<Collection<Notification>> getAllNotifications(@PathVariable long id_client){
        return ResponseEntity.ok(notificationService.getAllNotifications(id_client));
    }
    @PostMapping("NotifyAll/{id_course}")
    public ResponseEntity<String> NotifyAll(@PathVariable long id_course,
                          @RequestBody String description){
    this.participantService.diffuseNotification(id_course,description);
    return ResponseEntity.ok("Notification sent");
    }


}
