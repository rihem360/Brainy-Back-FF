package com.Backend.Net4Molly.Services;


import com.Backend.Net4Molly.Repository.ReclamationRepo;
import com.Backend.Net4Molly.models.Post;
import com.Backend.Net4Molly.models.Reclamation;
import com.Backend.Net4Molly.models.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Service
public class ReclamationService {
    private final ReclamationRepo reclatiomRepo;
    private final  PostService postService;
    private final ClientService clientService;
    @Autowired
    public ReclamationService(ReclamationRepo reclatiomRepo, PostService postService, ClientService clientService) {
        this.reclatiomRepo = reclatiomRepo;
        this.postService = postService;
        this.clientService = clientService;
    }


    public void addReclamation(long id_client , long id_post , String description){
        Post post = postService.getPostById(id_post);
        User user = clientService.getClientById(id_client);
        reclatiomRepo.save(Reclamation.builder()
                .description(description)
                .date_reclamation(LocalDateTime.now())
                .status(false)
                .user(user)
                .post(post)
                .build());
    }

    public List<Reclamation> getAllReclamations(){
        return reclatiomRepo.findAll();
    }
    public List<Reclamation> getAllReclamationsByStatus(){
        return reclatiomRepo.findAllByStatus();
    }
    public Collection<Reclamation> getAllReclamationByUserId(long id){
        return reclatiomRepo.findByUserId(id);
    }
@Transactional
    public void UpdateReclamation(long id ){
        Reclamation reclamation = reclatiomRepo.findById(id)
                .orElseThrow(() -> new RuntimeException ("Reclamation not found with id " + id));
        var booleanStatus = reclamation.isStatus();
        reclamation.setStatus(!booleanStatus);
        reclatiomRepo.save(reclamation);
    }

    public int getNumberOfReclamations()
    {
        return reclatiomRepo.findAll().size();
    }


    public void deleteReclamationById(Long id) {
        reclatiomRepo.deleteById(id);
    }
}
