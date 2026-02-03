package com.Backend.Net4Molly.Controller;

import com.Backend.Net4Molly.Services.ClientService;
import com.Backend.Net4Molly.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/client")
public class ClientController {

    private final ClientService clientService;
    @Autowired
    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    //add new client
    @RequestMapping("/addClient")
    public ResponseEntity<String> addClient(@RequestBody User client) {
        clientService.addClient(client);
        return ResponseEntity.ok().body("User added successfully");
    }
    //get all clients
    @RequestMapping("/getAllClients")
    public ResponseEntity<List<User>> getAllClients() {
        return ResponseEntity.ok().body(clientService.getAllClients());
    }

    @GetMapping("{firstName}/{lastName}")
    public ResponseEntity<User> findUserByFirstNameAndLastName(@PathVariable String firstName, @PathVariable String lastName) {
        return ResponseEntity.ok().body(clientService.getUserByFirstNameAndLastName(firstName, lastName));
    }

    //get client by id
    @RequestMapping("/getClientById/{id}")
    public ResponseEntity<User> getClientById(@PathVariable Long id) {
        return ResponseEntity.ok().body(clientService.getClientById(id));
    }

    //get client by email
    @RequestMapping("/getClientByEmail/{email}")
    public ResponseEntity<User> getClientByEmail(@RequestParam String email) {
        return ResponseEntity.ok().body(clientService.getClientByEmail(email));
    }
    //delete client by id
    @DeleteMapping("/deleteClientById/{id}")
    public ResponseEntity<String> deleteClientById(@PathVariable Long id) {
        clientService.deleteClientById(id);
        return ResponseEntity.ok().body("User deleted successfully");
    }
    //update password
    @PutMapping ("/updatePassword/{password}/{id}")
    public ResponseEntity<String> updatePassword(@PathVariable String password, @PathVariable Long id) {
        clientService.updatePassword(password, id);
        return ResponseEntity.ok().body("User updated successfully");
    }
    @PutMapping("/updateClient/{id}/{bio}/{phoneNumber}")
    public ResponseEntity<String> updateClient(@PathVariable(required = false) long id ,
                                               @PathVariable(required = false) String bio ,
                                               @PathVariable(required = false) String phoneNumber ) {
        clientService.updateClient(id , bio  , phoneNumber);
        return ResponseEntity.ok().body("User updated successfully");
    }

    @PutMapping("/updateClientBioOnly/{id}/{bio}")
    public ResponseEntity<String> updateClientBioOnly(@PathVariable long id ,
                                               @PathVariable String bio ) {
        clientService.updateClientBioOnly(id , bio );
        return ResponseEntity.ok().body("User updated successfully");
    }
    @PutMapping("/updateClientPhoneNumberOnly/{id}/{phoneNumber}")
    public ResponseEntity<String> updateClientPhoneNumebrOnly(@PathVariable(required = false) long id ,
                                               @PathVariable(required = false) String phoneNumber ) {
        clientService.updateClientPhoneNumberOnly(id , phoneNumber);
        return ResponseEntity.ok().body("User updated successfully");
    }

    @PutMapping("/updateClientImage")
    public ResponseEntity<String> updateClientImage(
            @RequestParam MultipartFile file ,
            @RequestParam long id
            ) throws IOException {
        clientService.updateClientImage(id , file );
        return ResponseEntity.ok().body("User updated successfully");
    }


}
