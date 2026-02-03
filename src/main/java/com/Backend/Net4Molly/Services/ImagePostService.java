package com.Backend.Net4Molly.Services;
import com.Backend.Net4Molly.Repository.ImagePostRepo;
import com.Backend.Net4Molly.models.ImagePost;
import com.Backend.Net4Molly.models.ImageUtil;
import com.Backend.Net4Molly.models.Post;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
@Service
public class ImagePostService{
private final ImagePostRepo imagePostRepo;
private final PostService postService;
@Autowired
public ImagePostService(ImagePostRepo imagePostRepo, ImageService imageService, PostService postService) {
    this.imagePostRepo = imagePostRepo;
    this.postService = postService;

}
    public List<ImagePost> getAllImagePost() {
        return this.imagePostRepo.findAll();
    }
@Transactional
    public void saveImagepost(MultipartFile file , long id) throws IOException {
    byte[] imageData = file.getBytes();
    Post post = this.postService.getPostById(id);
    ImagePost imagePost = new ImagePost(imageData,post);
    this.imagePostRepo.save(imagePost);
    }






}
