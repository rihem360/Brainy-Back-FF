package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.ParticipantRepo;
import com.Backend.Net4Molly.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ParticipantService {
    private final ParticipantRepo participantRepo;
    private final ClientService clientService;
    private final PostService postService;
    private final  NotificationService notificationService ;
    @Autowired
      ParticipantService(ParticipantRepo participantRepo, ClientService clientService, PostService postService, NotificationService notificationService) {
        this.participantRepo = participantRepo;
        this.clientService = clientService;
        this.postService = postService;
        this.notificationService = notificationService;
    }
    public boolean Participate(long post_id, long user_id) {

            Optional<Participant> participant1 = participantRepo.findById(new ReactionId(this.clientService.getClientById(user_id), this.postService.getPostById(post_id)));
            if(participant1.isPresent()) {
               return  false;
            }
            Participant participant = new Participant();
            participant.setUser(this.clientService.getClientById(user_id));
            participant.setPost(this.postService.getPostById(post_id));
            participant.setDate(LocalDateTime.now().toString());
            participantRepo.save(participant);
            notificationService.addNotificationParticipation(user_id,post_id);
            return true ;
    }
    public void UnParticipate(long post_id, long user_id) {
        Participant participant = new Participant();
        participant.setUser(this.clientService.getClientById(user_id));
        participant.setPost(this.postService.getPostById(post_id));
        participantRepo.delete(participant);
    }
    public boolean isParticipated(long post_id, long user_id) {
        Participant participant = new Participant();
        participant.setUser(this.clientService.getClientById(user_id));
        participant.setPost(this.postService.getPostById(post_id));
        var participate = participantRepo.findById(new ReactionId(participant.getUser(), participant.getPost()));
        return participate.isPresent();
    }
    public List<User> getAllByPostId(Long idCourse) {
        return participantRepo.getAllByPostId(idCourse);
    }
    public void deleteAllByPostId(Long postId) {
        participantRepo.deleteAllByPostId(postId);
    }
    public List<String> getAllUsernameByPostId(long postId) {
        return participantRepo.getAllUsernameByPostId(postId);
    }
    public void diffuseNotification(Long idCourse , String information  ){
        Post post = postService.getPostById(idCourse);
        User owner = post.getUser();
        List<User> participatedPeople = this.getAllByPostId(idCourse);
        for (User user : participatedPeople) {
            Notification notification = Notification.builder()
                    .description("Notification from "+owner.getUsername()+" : "+information )
                    .date(LocalDateTime.now().toString())
                    .user(user)
                    .post(post)
                    .type(TypeNotification.COURSE)
                    .build();
            notificationService.saveNotification(notification);
        }
   }



}
