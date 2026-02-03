package com.Backend.Net4Molly.Controller;
import com.Backend.Net4Molly.Services.StorysService;
import com.Backend.Net4Molly.models.Storys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/storys")
@CrossOrigin
public class StorysController {
    private final StorysService storysService ;
    @Autowired
    public StorysController(StorysService storysService) {
        this.storysService = storysService;
    }

    @GetMapping( "/getStorys")
    public ResponseEntity<List<Storys>> getStorys()
    {
        return ResponseEntity.ok(this.storysService.getAll());
    }
    @PostMapping("addStory")
    public ResponseEntity<Long> addStory(@RequestParam MultipartFile file , @RequestParam String description , @RequestParam long id) throws IOException {

        var v = storysService.addStory(file,description,id) ;
        if(
                v == 0
        )
        {
            return ResponseEntity.badRequest().body(0L);
        }
        return ResponseEntity.ok().body(v);
    }

    @GetMapping("getStory/{id}")
    public ResponseEntity<Storys> getStory(@PathVariable long id )
    {
        return ResponseEntity.ok(this.storysService.getStoryByIdClient(id));
    }

    @DeleteMapping("deleteStory/{id}")
    public ResponseEntity<String> deleteStory(@PathVariable Long idStory )
    {
        this.storysService.deleteStory(idStory);
        return  ResponseEntity.ok("Story deleted successfully");
    }

}
