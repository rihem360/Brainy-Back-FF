package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.NotificationRepo;
import com.Backend.Net4Molly.models.Notification;
import com.Backend.Net4Molly.models.Post;
import com.Backend.Net4Molly.models.TypeNotification;
import com.Backend.Net4Molly.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Service
public class NotificationService {
    private final NotificationRepo notificationRepo;
    private final ClientService clientService;
    private final PostService postService;
//    private final ParticipantService participantService;
    @Autowired
    public NotificationService(NotificationRepo notificationRepo, ClientService clientService, PostService postService) {
        this.notificationRepo = notificationRepo;
        this.clientService = clientService;
        this.postService = postService;
//        this.participantService = participantService;
    }
    public void addNotificationPostLike(long id_client , long id_post ){
        Post post = postService.getPostById(id_post);
        Notification notification = Notification.builder()
                    .description(clientService.getClientById(id_client).getUsername() + " liked your post")
                    .date(LocalDateTime.now().toString())
                    .user(post.getUser())
                    .post(postService.getPostById(id_post))
                    .type(TypeNotification.LIKE)
                .idInvitation(0)
                    .build();
           notificationRepo.save(notification);
        }
    public void addNotificationComment(long id_client , long id_post ){
        Post post = postService.getPostById(id_post);
        Notification notification = Notification.builder()
                .description(clientService.getClientById(id_client).getUsername() + " Comment your post")
                .date(LocalDateTime.now().toString())
                .user(post.getUser())
                .post(postService.getPostById(id_post))
                .type(TypeNotification.COMMENT)
                .idInvitation(0)
                .build();
        notificationRepo.save(notification);
    }
    public void addNotificationParticipation(long id_client , long id_post ){
        Post post = postService.getPostById(id_post);
        Notification notification = Notification.builder()
                .description(clientService.getClientById(id_client).getUsername() + " participate your course")
                .date(LocalDateTime.now().toString())
                .user(post.getUser())
                .post(postService.getPostById(id_post))
                .type(TypeNotification.PARTICIPATION)
                .idInvitation(0)
                .build();
        notificationRepo.save(notification);
    }
    public Collection<Notification> getAllNotifications(long id_client) {
        return notificationRepo.findAllByUserId(id_client);
    }
    public void addNotificationFriendRequest(Long id, Long friendId,long idInvitation) {
        User sender = clientService.getClientById(id);
        User receiver = clientService.getClientById(friendId);
        Notification notification = Notification.builder()
                .description(sender.getUsername() + " sent you a friend request")
                .date(LocalDateTime.now().toString())
                .user(receiver)
                .type(TypeNotification.INVITATION)
                .idInvitation(idInvitation)
                .build();
        notificationRepo.save(notification);
    }
    public void saveNotification(Notification notification) {
        notificationRepo.save(notification);
    }


    public void deleteNotificationByIdInvitation(Long id) {
        notificationRepo.deleteByIdInvitation(id);
    }
}
