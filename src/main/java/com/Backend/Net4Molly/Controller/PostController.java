package com.Backend.Net4Molly.Controller;
import com.Backend.Net4Molly.Services.PostService;
import com.Backend.Net4Molly.models.Json.PostBody;
import com.Backend.Net4Molly.models.Post;
import com.Backend.Net4Molly.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/posts")
@CrossOrigin
public class PostController {
    private final PostService postService;
    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }
    @GetMapping("/getAllPosts")
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }
    @GetMapping("/getPostById/{id}")
    public ResponseEntity<Post> getPostById( @PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }
    @PostMapping(value = "/addPost")
    public  ResponseEntity<Long> addpost( @RequestBody PostBody postBody)
    {
        return ResponseEntity.ok( this.postService.addPost(postBody.content,postBody.client_id,postBody.label,postBody.type));
    }

    @GetMapping("/getAllPostsByUserId/{id}") //recup allles posts d'un user
    public ResponseEntity<List<Post>> getAllPostsByUserId( @PathVariable Long id) {
        return ResponseEntity.ok(postService.getAllPostsByUserId(id));
    }
    @DeleteMapping("/deletePost/{id}")
    public ResponseEntity<String> deletePost(@PathVariable  Long id) {
        return ResponseEntity.ok(postService.deletePost(id));
    }
    @DeleteMapping("/deleteFormation/{id}")
    public ResponseEntity<String> deleteFormation(@PathVariable Long id) {

        return ResponseEntity.ok(postService.deleteFormation(id));
    }
    @PutMapping("/updatePost/{id}")
    public ResponseEntity<String> updatePost(@PathVariable Long id,
                                             @RequestParam(required = false , defaultValue = "") String content,
                                             @RequestParam(required = false,defaultValue = "") String label,
                                             @RequestParam(required = false,defaultValue = "") String type
    ) {
        postService.UpdatePost(id,content,label,type);
        return ResponseEntity.ok("Post updated successfully");
    }

    @PostMapping(value = "/addFormation")
    public  ResponseEntity<Long> addFormation(@RequestParam String content,
                                           @RequestParam Long client_id,
                                           @RequestParam String label,
                                              @RequestParam String categorie
    )
    {
        return ResponseEntity.ok().body(this.postService.addFormation(content,client_id,label,categorie));
    }
    @PutMapping("IsExpired/{idCourse}")
    public ResponseEntity<String> IsExpired(
            @PathVariable Long idCourse
    )
    {
        this.postService.SetExpired(idCourse);
        return ResponseEntity.ok().body("Course is expired");
    }

    @GetMapping("/P")
    public ResponseEntity<Collection<Post>> getPosts() {
        return ResponseEntity.ok(postService.getPostsByType("post"));
    }
    @GetMapping("/F")
    public ResponseEntity<Collection<Post>> getFormations() {
        return ResponseEntity.ok(postService.getPostsByType("formation"));
    }


    @GetMapping("getAllFormationsByCategorie/{categorie}")
    public ResponseEntity<List<Post>> getAllFormationsByCategorie(@PathVariable String categorie )
    {
        return ResponseEntity.ok().body(this.postService.getAllFormationsByCategorie(categorie)) ;
    }
    @GetMapping("GetAllPostsByIdClient/{id}")
    public ResponseEntity<List<Post>> GetAllPostsByIdClient(@PathVariable Long id )
    {
        return ResponseEntity.ok().body(this.postService.GetAllPostsByIdClient(id)) ;
    }
    @GetMapping("MostLikedPosts")
    public ResponseEntity<List<Post>> getMostLikedPosts()
    {
        return ResponseEntity.ok().body(this.postService.getMostLikedPosts()) ;
    }

    @GetMapping("MostParticipatedPosts")
    public ResponseEntity<List<Post>> getMostParticipatedPosts()
    {
        return ResponseEntity.ok().body(this.postService.findMostParticipatedPosts()) ;
    }

    @GetMapping("MostCommentedPosts")
    public ResponseEntity<List<Post>> getMostCommentedPosts()
    {
        return ResponseEntity.ok().body(this.postService.getMostCommentedPosts()) ;
    }

}
