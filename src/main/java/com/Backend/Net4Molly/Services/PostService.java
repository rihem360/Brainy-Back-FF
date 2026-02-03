package com.Backend.Net4Molly.Services;
import com.Backend.Net4Molly.Repository.ClientRepository;
import com.Backend.Net4Molly.Repository.ImageRepository;
import com.Backend.Net4Molly.Repository.ParticipantRepo;
import com.Backend.Net4Molly.Repository.PostRepository;
import com.Backend.Net4Molly.models.Post;
import com.Backend.Net4Molly.models.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import javax.sql.DataSource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class PostService {
    public String getCurrentTime() {
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String formattedTime = currentTime.format(formatter);
        return formattedTime;
    }
    private final PostRepository postRepository;
    private final DataSource dataSource;
    private final ParticipantRepo participantRepo;
    private final ClientRepository clientRepository;
    private final ImageRepository imageRepository;
    private final FriendsListService friendsListService;

    @Autowired
    public PostService(PostRepository postRepository, DataSource dataSource, ParticipantRepo participantRepo, ClientRepository clientRepository, ImageRepository imageRepository, FriendsListService friendsListService) {
        this.postRepository = postRepository;
        this.dataSource = dataSource;
        this.participantRepo = participantRepo;
        this.clientRepository = clientRepository;
        this.imageRepository = imageRepository;
        this.friendsListService = friendsListService;
    }

    public List<Post> getAllPosts() {

        return postRepository.findAll();
    }

    public Post getPostById(Long id) {
        return postRepository.findById(id).orElse(null);
    }

@Transactional
    public long addPost(String content, Long client_id, String label, String type) {
        Post post = new Post();
        post.setContent(content);
        post.setUser(this.clientRepository.findClientByclientId(client_id));
        post.setDate_publication(this.getCurrentTime());
        post.setLabel(label);
        post.setType("post");
        post.setExpired(false);
         postRepository.save(post);
         return post.getId();
    }

    public long addFormation(String content, Long client_id, String label , String categorie) {
        Post post = new Post();
        post.setContent(content);
        post.setUser(this.clientRepository.findClientByclientId(client_id));
        post.setDate_publication(this.getCurrentTime());
        post.setLabel(label);
        post.setType("formation");
        post.setCategorie(categorie);
        post.setExpired(false);
        postRepository.save(post);
        return post.getId();
    }



    @Transactional
    public List<Post> getAllPostsByUserId(Long id) {

        return postRepository.findAllByClientId(id);
    }

    //delete post
    public String deletePost(Long id) {
        postRepository.deleteById(id);
        return "Post deleted successfully";
    }

    @Transactional
    public void UpdatePost(
            Long idPost,
            String content,
            String label,
            String type
    ) {
        Post post = postRepository.findById(idPost).orElse(null);
        if (content != null && content.length() > 0)
            post.setContent(content);
        if (label != null && label.length() > 0)
            post.setLabel(label);
        if (type != null && type.length() > 0)
            post.setType(type);
    }

    @Transactional
    public Collection<Post> getPostsByType(String post) {

        return postRepository.findAllByType(post);
    }
    public String deleteFormation(Long id) {
        postRepository.deleteById(id);
        return "Formation deleted successfully";
    }
    public List<Post> getAllFormationsByCategorie(String categorie) {
        return this.postRepository.findAllByCategorie(categorie) ;
    }

    public int getNumberOfPosts() {
        var i =  postRepository.getNumberOfPostsByType("post");
        if (i == 0) {
            return 0;
        }
        return i;
    }
    public int getNumberOfCourses() {

         var  i = postRepository.getNumberOfPostsByType("formation");
         if (i == 0) {
             return 0;
         }
            return i;
    }
    public List<Post> getMostLikedPosts() {
        return postRepository.getMostReactedPosts();
    }
    public List<Post> getMostCommentedPosts() {
        return postRepository.findMostCommentedPosts();
    }
    public List<Post> findMostParticipatedPosts() {
        return postRepository.findMostParticipatedCourses();
    }
    public List<Post> GetAllPostsByIdClient(Long id) {
        Collection<User> friendsList = this.friendsListService.getFriendsList(id);
        List<Post> posts = new ArrayList<Post>() ;
         for (User friend : friendsList) {
            posts.addAll(this.postRepository.findAllByClientId(friend.getClientId()));
        }
         if(posts.size() == 0){
             return postRepository.findAll();
         }
         else
         {
             List<Post> otherposts = postRepository.findAll();
             posts.addAll(otherposts);
         }
        return posts ;
    }
    @Transactional
    public void SetExpired(Long idCourse) {
        Post post = postRepository.findById(idCourse).orElse(null);
        post.setExpired(true);
        System.out.println("The Course is set to "+post.isExpired());
    }
}
