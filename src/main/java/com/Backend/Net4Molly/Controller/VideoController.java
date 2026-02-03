package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Services.VideoService;
import com.Backend.Net4Molly.models.Video;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collection;

@CrossOrigin
@RestController
@RequestMapping("/videos")
public class VideoController {
    @Autowired
    private VideoService videoService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadVideo(@RequestParam("file") MultipartFile file) {
        try {
            videoService.storeVideo(file);
            return ResponseEntity.status(HttpStatus.OK).body("Video uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload video");
        }
    }
    @PostMapping("/uploadVideo")
    public ResponseEntity<String> uploadVideoPost(@RequestParam("file") MultipartFile file ,
                                                  @RequestParam("id_post") long idpost) {
        try {
            videoService.storeVideoPost(file,idpost);
            return ResponseEntity.status(HttpStatus.OK).body("Video uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload video");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getVideo(@PathVariable Long id) {
        Video video = videoService.getVideo(id);
        if (video == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + video.getName() + "\"")
                .body(video.getData());
    }

    @GetMapping("/all")
    public ResponseEntity<Collection<Video>> getAll() {
        return ResponseEntity.ok().body(videoService.getAll());
    }
}
