package com.Backend.Net4Molly.auth;

import com.Backend.Net4Molly.Controller.PostController;
import com.Backend.Net4Molly.Services.PostService;
import com.Backend.Net4Molly.models.Json.PostBody;
import com.Backend.Net4Molly.models.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api/v1/auth")
//@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;
    private final PostService postService;
    private final PostController postController;
    @Autowired
    AuthenticationController(AuthenticationService authenticationService,PostService postService,PostController postController)
    {
        this.authenticationService=authenticationService;
        this.postService=postService;
        this.postController=postController;
    }
@PostMapping("/Register")
    public ResponseEntity<String> register
        (@RequestBody RegisterRequest request)
{
    return  ResponseEntity.ok(authenticationService.register(request));
}
    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> register
            (@RequestBody AuthenticationRequest request,
             @RequestParam(required = false) boolean admin)
    {
       var AuthenticationResponse = authenticationService.authenticate(request,admin)  ;
       if(AuthenticationResponse==null)
           return ResponseEntity.status(403).build();
        return  ResponseEntity.ok(AuthenticationResponse);
    }
    @GetMapping("/getId/{email}")
    public ResponseEntity<Long> getId(@PathVariable String email)
    {
        return  ResponseEntity.ok(authenticationService.getIdClient(email));
    }
    @PostMapping(value = "/addPost")
    public  ResponseEntity<Long> addpost( @RequestBody PostBody postBody)
    {
        return ResponseEntity.ok( this.postService.addPost(postBody.content,postBody.client_id,postBody.label,postBody.type));
    }
    @GetMapping("/getAllPosts")
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }
    }

