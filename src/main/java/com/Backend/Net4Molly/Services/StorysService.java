package com.Backend.Net4Molly.Services;

import com.Backend.Net4Molly.Repository.StorysRepo;
import com.Backend.Net4Molly.models.Storys;
import com.Backend.Net4Molly.models.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.swing.text.html.Option;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Component
public class StorysService {

    private final StorysRepo storysRepo ;
    private final  ClientService userService;

    @Autowired
    public StorysService(StorysRepo storysRepo, ClientService userService) {
        this.storysRepo = storysRepo;
        this.userService = userService;
    }
    @Transactional
    public Storys getStoryByIdClient(Long idclient) {
        return storysRepo.findByUserId(idclient) ;
    }

    public long addStory(MultipartFile file , String description , long id ) throws IOException {
        Optional<Storys> story = this.storysRepo.getStorysByIdClient(id);
        if (!story.isPresent()) {
            Storys storys = new Storys();
            storys.setFile(file.getBytes());
            storys.setDescription(description);
            storys.setUser(this.userService.getClientById(id));
            storys.setDateTime(LocalDateTime.now());
            this.storysRepo.save(storys);
            return storys.getId();
        } else {
            return 0;
        }
    }

    @Transactional
    public void deleteStory(long idStory)
    {
        this.storysRepo.delete(this.storysRepo.findById(idStory).get());
    }

    public List<Storys> getAll()
    {
        return this.storysRepo.findAll();
    }



@Transactional
@Modifying
@Scheduled(fixedDelay = 5000)
    public void deleteStory(){
    this.storysRepo.deleteAllByDateTimeBefore(LocalDateTime.now());
    }


}

