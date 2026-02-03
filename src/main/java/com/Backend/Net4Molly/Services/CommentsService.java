package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.CommentsRepository;
import com.Backend.Net4Molly.models.Comments;
import com.Backend.Net4Molly.models.Post;
import com.Backend.Net4Molly.models.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Service;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class CommentsService {

    private  final CommentsRepository commentsRepository;
    private final  ClientService ClientService;
    private final PostService postService;
    private final NotificationService notificationService;


    @Autowired
    public CommentsService(CommentsRepository commentsRepository, com.Backend.Net4Molly.Services.ClientService clientService, PostService postService, NotificationService notificationService) {
        this.commentsRepository = commentsRepository;
        ClientService = clientService;
        this.postService = postService;
        this.notificationService = notificationService;
    }
    public void addComment(String content, Long idPost, Long idUser){
        User user = ClientService.getClientById(idUser); //hedha eli 3mal el commentaire
        Post post = postService.getPostById(idPost); //hedheya l id ta3 el post eli alih el comment

        Comments comments = new Comments();
        comments.setContent(content);
        comments.setPost(post);
        comments.setUser(user);
        comments.setDate_comment(new Date().toString());

        this.notificationService.addNotificationComment(idUser,idPost);
        commentsRepository.save(comments);
    }
    @Transactional
    public void deleteComment(Long id){
        commentsRepository.deleteById(id);
    }
    public List<Comments> getAllCommentsByPostId(Long id){
       return  commentsRepository.findAllByPostId(id);
    }
    @Transactional
    public void updateComment( Long id ,String content){
        Comments comments = commentsRepository.findById(id).get();
        Date date = new Date();
        DateFormat dateFormat = new SimpleDateFormat("hh:mm:ss");
        String strDate = dateFormat.format(date);
        if(content != null)
        {
            comments.setContent(content);
            comments.setDate_comment(strDate);
        }
    }

}
