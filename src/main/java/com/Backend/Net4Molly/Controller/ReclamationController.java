package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Repository.ReclamationRepo;
import com.Backend.Net4Molly.Services.ReclamationService;
import com.Backend.Net4Molly.models.ReclamationDto;
import com.Backend.Net4Molly.models.Reclamation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/reclamation")
public class ReclamationController {

    private final ReclamationService reclamationService;
    private final ReclamationRepo reclamationRepository;
    @Autowired
    public ReclamationController(ReclamationService reclamationService, ReclamationRepo reclamationRepository) {
        this.reclamationService = reclamationService;
        this.reclamationRepository = reclamationRepository;
    }
@PostMapping("/add/{id_client}/{id_post}")
    public ResponseEntity<String> addReclamation(@PathVariable  long id_client ,@PathVariable long id_post ,@RequestBody String description){
        reclamationService.addReclamation(id_client,id_post,description);
        return ResponseEntity.ok("Reclamation added successfully");
    }
    @GetMapping("/all")
    public ResponseEntity<?> getAllReclamations(){
        return ResponseEntity.ok(reclamationService.getAllReclamations());
    }
    @GetMapping("/all/{id_client}")
    public ResponseEntity<?> getAllReclamationsByUserId(@PathVariable long id_client){
        return ResponseEntity.ok(reclamationService.getAllReclamationByUserId(id_client));
    }
    @GetMapping("/reclamations/{id}")
    public ResponseEntity<ReclamationDto> getReclamation(@PathVariable Long id) {
        Reclamation reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException ("Reclamation not found with id " + id));
        ReclamationDto reclamationDTO = new ReclamationDto();
        reclamationDTO.setDescription(reclamation.getDescription());
        reclamationDTO.setId_client(reclamation.getUser().getClientId());
        reclamationDTO.setId_post(reclamation.getPost().getId());
        reclamationDTO.setDate_reclamation(reclamation.getDate_reclamation());
        return ResponseEntity.ok().body(reclamationDTO);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateReclamation(@PathVariable long id ){
        reclamationService.UpdateReclamation(id);
        return ResponseEntity.ok("Reclamation updated successfully");
    }


}
