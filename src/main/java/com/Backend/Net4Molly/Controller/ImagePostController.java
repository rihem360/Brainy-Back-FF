package com.Backend.Net4Molly.Controller;


import com.Backend.Net4Molly.Services.ImagePostService;
import com.Backend.Net4Molly.models.ImagePost;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/imagepost")
@CrossOrigin
public class ImagePostController {

    private final ImagePostService imagePostService;
@Autowired
    public ImagePostController(ImagePostService imagePostService) {
        this.imagePostService = imagePostService;
    }

    @PostMapping("/saveImagePost")
    public void saveImagePost(
            @RequestParam MultipartFile file, @RequestParam Long id

    ) throws IOException {
        this.imagePostService.saveImagepost(file,id);
    }

    @GetMapping("/getAllImagePost")
    public ResponseEntity<List<ImagePost>> getAllImagePost() {
       return ResponseEntity.ok(this.imagePostService.getAllImagePost());
    }

}
