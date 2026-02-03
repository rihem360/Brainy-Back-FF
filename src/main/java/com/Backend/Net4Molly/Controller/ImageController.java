package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Services.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/image")
public class ImageController {

    private final ImageService imageService;
    @Autowired
    ImageController(ImageService imageService){
        this.imageService = imageService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("imageFile") MultipartFile file , @RequestParam("id") long id) throws IOException {
                         imageService.saveImage(file,id);
        return  ResponseEntity.ok("Image uploaded successfully");
    }
    @PostMapping("/firstImage")
    public ResponseEntity<String> firstImage(@RequestParam("imageFile") MultipartFile file , @RequestParam("username") String username) throws IOException {
        imageService.saveFirstImage(file,username);
        return  ResponseEntity.ok("Image uploaded successfully");
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getImage(@PathVariable Long id) { //id de client
        return ResponseEntity.ok(imageService.getImageByClientId(id));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteImage(@PathVariable Long id) {
        imageService.deleteImage(id);
        return ResponseEntity.ok("Image deleted successfully");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateImage(@PathVariable Long id,
                                              @RequestParam("imageFile") MultipartFile file)
            throws IOException {
        imageService.updateImage(id,file);
        return ResponseEntity.ok("Image updated successfully");
    }
}

//    @PostMapping("/uploadImage")
//    public ResponseEntity<String> upload(@RequestParam("imageFile") MultipartFile file , @RequestParam("id") long id) throws IOException {
//        imageService.saveImagepost(file,id);
//        return  ResponseEntity.ok("Image uploaded successfully");
//    }
//    @GetMapping("/getImagesByPostId/{id}")
//    public ResponseEntity<List<ImageProfil>> getImagesByPostId(@PathVariable Long id) { //id de post
//        return ResponseEntity.ok(imageService.getImagesByPostId(id));
//    }
