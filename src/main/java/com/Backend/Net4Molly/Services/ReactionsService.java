package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.ReactionsRepo;
import com.Backend.Net4Molly.models.Reaction;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReactionsService {
    private  final NotificationService notificationService;
    private final ReactionsRepo reactionsRepo;
    private final PostService postService;
    private final  ClientService clientService;

    @Autowired
    public ReactionsService(NotificationService notificationService, ReactionsRepo reactionsRepo, PostService postService, ClientService clientService) {
        this.notificationService = notificationService;
        this.reactionsRepo = reactionsRepo;
        this.postService = postService;
        this.clientService = clientService;
    }

    public List<String> getAllUserNames(long postiD)
    {
         List<Reaction> liste = reactionsRepo.findAll() ;
         List<String> usernames = new ArrayList<String>();
        for(int i = 0 ; i<liste.toArray().length ; i++)
        {
         if(liste.get(i).getPost().getId()==postiD)
         {
             usernames.add(liste.get(i).getUser().getUsername()) ;
         }
        }
        return  usernames ;
    }
@Transactional
    public void add(long idPost, long idClient) {
        if(this.reactionsRepo.existsByPost_IdAndUser_Id(idPost, idClient)) {
            this.reactionsRepo.deleteByPost_IdAndUser_Id(idPost, idClient);
            return ;
        }
        Reaction reaction = new Reaction();
        reaction.setPost(this.postService.getPostById(idPost));
        reaction.setUser(clientService.getClientById(idClient));
        reaction.setDate(java.time.LocalDate.now().toString());
        this.notificationService.addNotificationPostLike(idClient, idPost);
        this.reactionsRepo.save(reaction);

    }
    public int getNbLikes(long id) {
        return this.reactionsRepo.countAllByPost_Id(id);
    }

    public boolean isLiked(long idPost, long idClient) {
        return this.reactionsRepo.existsByPost_IdAndUser_Id(idPost, idClient);
    }
    public void deleteReaction(long idPost, long idClient) {
        this.reactionsRepo.deleteByPost_IdAndUser_Id(idPost, idClient);
    }


    public void delete(long id, long idClient) {
        this.reactionsRepo.deleteByPost_IdAndUser_Id(id, idClient);
    }
}
