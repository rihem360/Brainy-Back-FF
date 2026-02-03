package com.Backend.Net4Molly.Controller;
import com.Backend.Net4Molly.Services.ReactionsService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/reaction")
public class ReactionController {
    private final ReactionsService reactionService;
    @Autowired
    public ReactionController(ReactionsService reactionService) {
        this.reactionService = reactionService;
    }

    @PostMapping("/add")
    public void addReaction(@RequestParam long idPost , @RequestParam long idClient)
    {
        this.reactionService.add(idPost , idClient);
    }
    @GetMapping("/getNbLikes/{id}")
    public ResponseEntity<Integer> getNbLikes(@PathVariable long id)
    {
        return ResponseEntity.ok().body( this.reactionService.getNbLikes(id));
    }
    @GetMapping("/isLiked/{idPost}/{idClient}")
    public boolean isLiked(@PathVariable long idPost , @PathVariable long idClient)
    {
        return this.reactionService.isLiked(idPost , idClient);
    }
    @Transactional
    @DeleteMapping("/delete/{idPost}/{idClient}")
    public void deleteReaction(@PathVariable long idPost , @PathVariable long idClient)
    {
        this.reactionService.deleteReaction(idPost , idClient);
    }
    @GetMapping("/usernames/{postId}")
    public ResponseEntity<List<String>> getUsernames(@PathVariable long postId)
    {
        return  ResponseEntity.ok().body(reactionService.getAllUserNames(postId));
    }



}
