package com.Backend.Net4Molly.Controller;
import com.Backend.Net4Molly.Services.ClientService;
import com.Backend.Net4Molly.Services.PostService;
import com.Backend.Net4Molly.Services.ReclamationService;
import com.Backend.Net4Molly.models.Post;
import com.Backend.Net4Molly.models.Reclamation;
import com.Backend.Net4Molly.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Collection;
import java.util.List;
@RestController
@CrossOrigin
@RequestMapping("/admin")
public class AdminController {
    private final ClientService clientService;
    private final PostService postService;
    private final ReclamationService reclamationService;
    @Autowired
    public AdminController( ClientService clientService, PostService postService, ReclamationService reclamationService) {
        this.clientService = clientService;
        this.postService = postService;
        this.reclamationService = reclamationService;
    }
    @GetMapping("/getNumberOfPosts")
    public ResponseEntity<Integer> getNumberOfPosts() {
        return ResponseEntity.ok().body(postService.getNumberOfPosts());
    }
    @GetMapping("getNumberOfCourses")
    public ResponseEntity<Integer> getNumberOfCourses() {
        return ResponseEntity.ok().body(postService.getNumberOfCourses());
    }
    @GetMapping("/getNumberOfUsers")
    public ResponseEntity<Integer> getNumberOfUsers() {
        return ResponseEntity.ok().body(clientService.getNumberOfUsers());
    }
    @GetMapping("/getNumberOfReclamations")
    public ResponseEntity<Integer> getNumberOfReclamations() {
        return ResponseEntity.ok().body(reclamationService.getNumberOfReclamations());
    }
    @GetMapping("/getAllPosts")
    public ResponseEntity<Collection<Post>> getPosts() {
        return ResponseEntity.ok(postService.getPostsByType("post"));
    }
    @GetMapping("/getAllCourses")
    public ResponseEntity<Collection<Post>> getFormations() {
        return ResponseEntity.ok(postService.getPostsByType("formation"));
    }
    @DeleteMapping("/deleteFormation/{id}")
    public ResponseEntity<String> deleteFormation(@PathVariable Long id) {

        return ResponseEntity.ok(postService.deleteFormation(id).toString());
    }
    @DeleteMapping(path="/deletePost/{id}", produces = "text/plain")
    public ResponseEntity<String> deletePost(@PathVariable  Long id) {
        return ResponseEntity.ok().body(postService.deletePost(id).toString());
    }
    @GetMapping("/getAllUsers")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok().body(clientService.getAllClients());
    }

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<String> blockUser(@PathVariable Long id) {
        clientService.deleteClientById(id);
        return ResponseEntity.ok().body("User deleted successfully");
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateReclamation(@PathVariable long id ){
        reclamationService.UpdateReclamation(id);
        return ResponseEntity.ok().body("Reclamation updated successfully");
    }
    @GetMapping("/getAllReclamations")
    public ResponseEntity<List<Reclamation>> getAllReclamationsByStatus() {
        return ResponseEntity.ok().body(reclamationService.getAllReclamationsByStatus());
    }
    @DeleteMapping("/deleteReclamation/{id}")
    public ResponseEntity<String> deleteReclamation(@PathVariable Long id) {
        reclamationService.deleteReclamationById(id);
        return ResponseEntity.ok().body("Reclamation deleted successfully");
    }




}
