package com.Backend.Net4Molly.Controller;
import com.Backend.Net4Molly.Services.CommentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@CrossOrigin
@RequestMapping("/comments")
public class CommentsController {
    private final CommentsService commentsService;

    @Autowired
    public CommentsController(CommentsService commentsService) {
        this.commentsService = commentsService;
    }


    @GetMapping("/getAllCommentsByPostId/{id}")
    public void getAllCommentsByPostId(@PathVariable Long id){
        commentsService.getAllCommentsByPostId(id);
    }

    @PostMapping("/addComment/{idPost}/{idUser}")
    public void addComment(
            @RequestBody String content,
            @PathVariable Long idPost,
            @PathVariable Long idUser
    ){
         this.commentsService.addComment(content,idPost,idUser);
    }

    @DeleteMapping("/deleteComment/{id}")
    public void deleteComment( @PathVariable  Long id){
        commentsService.deleteComment(id);
    }

    @PutMapping("/updateComment/{id}/{content}")
    public ResponseEntity<String> updateComment(
          @PathVariable  Long id ,
          @PathVariable  String content
    ){
        commentsService.updateComment(id,content);
        return ResponseEntity.ok("Comment updated");
    }


}
