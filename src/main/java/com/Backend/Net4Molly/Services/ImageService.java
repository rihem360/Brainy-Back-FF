package com.Backend.Net4Molly.Services;
import com.Backend.Net4Molly.Repository.ImageRepository;
import com.Backend.Net4Molly.Repository.PostRepository;
import com.Backend.Net4Molly.models.ImageProfil;
import com.Backend.Net4Molly.models.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ImageService {
    private final ImageRepository imageRepository;
    private  final ClientService clientService;
    private final PostRepository postRepository;
    @Autowired
    ImageService(ImageRepository imageRepository, ClientService clientService, PostRepository postRepository){
        this.imageRepository = imageRepository;
        this.clientService = clientService;
        this.postRepository = postRepository;
    }
    public void saveImage(MultipartFile file , long id ) throws IOException { //photo de profil
        Optional<ImageProfil> img = imageRepository.findByclientid(id);
        if (img.isPresent()) {
            throw new IllegalStateException("Image already exists");
        } else {
            String name = file.getOriginalFilename();
            String type = file.getContentType();
            byte[] imageData = file.getBytes();
            User user = clientService.getClientById(id);
            ImageProfil imageProfil = new ImageProfil(name, type, imageData, user);
            System.out.println(imageProfil);
             imageRepository.save(imageProfil);
        }
    }

    public ImageProfil getImageByClientId(Long id) {
        ImageProfil profil = imageRepository.findImageProfileclientId(id) ;
        return  profil;
    }

    @Transactional
    @Modifying
    public void deleteImage(Long id) {
        imageRepository.deleteById(id);
    }
    @Transactional
    @Modifying
    public void updateImage(Long id, MultipartFile file) throws IOException {
        ImageProfil imageProfil = imageRepository.findById(id).get();
        imageProfil.setName(file.getOriginalFilename());
        imageProfil.setType(file.getContentType());
        imageProfil.setImageData(file.getBytes());
    }

    public void saveFirstImage(MultipartFile file, String
            username) {
       User user = clientService.getClientByEmail(username) ;
        String name = file.getOriginalFilename();
        String type = file.getContentType();
        byte[] imageData = new byte[0];
        try {
            imageData = file.getBytes();
        } catch (IOException e) {
            e.printStackTrace();
        }
        ImageProfil imageProfil = new ImageProfil(name, type, imageData, user);
        imageRepository.save(imageProfil);
    }
}
