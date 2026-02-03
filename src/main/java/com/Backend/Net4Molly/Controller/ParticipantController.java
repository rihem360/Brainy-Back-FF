package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Services.ParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/participant")
public class ParticipantController {
    private  final ParticipantService participantService;
    @Autowired
    public ParticipantController(ParticipantService participantService) {
        this.participantService = participantService;
    }
    @PostMapping("/participate/{post_id}/{user_id}")
    public ResponseEntity<String> Participate(@PathVariable long post_id, @PathVariable  long user_id) {
      var isOk =   participantService.Participate(post_id, user_id);
      if(isOk){
            return  ResponseEntity.ok("Participation added successfully");
      }
        return  ResponseEntity.badRequest().body("Participation already exists");
    }
    @GetMapping("/allparticipant/{id_formation}")
    public ResponseEntity<List<String>> getAllParticipantByFormationId(@PathVariable long id_formation){
        return ResponseEntity.ok(participantService.getAllUsernameByPostId(id_formation));
    }

    @DeleteMapping("/unparticipate/{post_id}/{user_id}")
    public ResponseEntity<String> UnParticipate(@PathVariable long post_id, @PathVariable  long user_id) {
        participantService.UnParticipate(post_id, user_id);
        return  ResponseEntity.ok("Participation deleted successfully");
    }


}
