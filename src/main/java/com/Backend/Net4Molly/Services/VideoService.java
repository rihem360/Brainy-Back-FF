package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.PostRepository;
import com.Backend.Net4Molly.Repository.VideoRepo;
import com.Backend.Net4Molly.models.Video;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;

@Service
public class VideoService {
    private final VideoRepo videoRepository;
    private final PostService postService;
    @Autowired
    public VideoService(VideoRepo videoRepository, PostService postRepository) {
        this.videoRepository = videoRepository;
        this.postService = postRepository;
    }

    public void storeVideo(MultipartFile file) throws IOException {
        Video video = new Video();
        video.setName(file.getOriginalFilename());
        video.setData(file.getBytes());
        videoRepository.save(video);
    }
    public void storeVideoPost(MultipartFile file,long idpost) throws IOException {
        Video video = new Video();
        video.setName(file.getOriginalFilename());
        video.setData(file.getBytes());
        video.setPost(this.postService.getPostById(idpost));
        videoRepository.save(video);
    }


    public Video getVideo(Long id) {
        return videoRepository.findById(id).orElse(null);
    }

    public Collection<Video> getAll()
    {
        return videoRepository.findAll();
    }


}
