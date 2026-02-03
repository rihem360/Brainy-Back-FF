package com.Backend.Net4Molly.Services;
import com.Backend.Net4Molly.Repository.ClientRepository;
import com.Backend.Net4Molly.models.ImagePost;
import com.Backend.Net4Molly.models.ImageProfil;
import com.Backend.Net4Molly.models.Post;
import com.Backend.Net4Molly.models.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ClientService {
    private final ClientRepository clientRepository;
    @Autowired
    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    //get all clients
    public List<User> getAllClients() {
        return this.clientRepository.findAll();
    }
    public void addClient(User client) {
       User client1 = this.clientRepository.findClientByclientId(client.getClientId());
         if (client1 != null) {
              throw new IllegalStateException("User already exists");}
              else {
                  this.clientRepository.save(client);
              }
    }
    public  User getClientById(Long id) {
        return this.clientRepository.findClientByclientId(id);
    }
    public User getClientByEmail(String email) {
        return this.clientRepository.findByEmail(email);
    }
    @Transactional
    public void deleteClientById(Long id) {
        this.clientRepository.deleteClientByClientId(id);
    }
    private PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Transactional
    public void updatePassword(String password, Long id) {
        User client1 = this.clientRepository.findClientByclientId(id);
        if (client1 != null) {
            client1.setPassword(passwordEncoder().encode(password));
        }
        else
            throw new IllegalStateException("User does not exist");
    }
    @Transactional
    public void updateClient(
            long id ,
            String bio,
            String phoneNumber
    ) {
        User client1 = this.clientRepository.findClientByclientId(id);
        if (client1 != null) {
            if(bio != null && bio.length() > 0 && !bio.equals(client1.getBio())){
            client1.setBio(bio); }
        }
        if(phoneNumber != null && phoneNumber.length() > 0 && !phoneNumber.equals(client1.getPhoneNumber())){
            client1.setPhoneNumber(phoneNumber);
        }
        else
            throw new IllegalStateException("User does not exist");
    }
    @Transactional
    public void updateClientBioOnly(
            long id ,
            String bio
    ) {
        User client1 = this.clientRepository.findClientByclientId(id);
        if (client1 != null) {
            if(bio != null && bio.length() > 0 && !bio.equals(client1.getBio())){
                client1.setBio(bio); }
        }
        else
            throw new IllegalStateException("User does not exist");
    }
    @Transactional
    public void updateClientPhoneNumberOnly(
            long id ,
            String phoneNumber
    ) {
        User client1 = this.clientRepository.findClientByclientId(id);
        if (client1 != null) {
            if(phoneNumber != null && phoneNumber.length() > 0 && !phoneNumber.equals(client1.getPhoneNumber())){
                client1.setPhoneNumber(phoneNumber); }
        }
        else
            throw new IllegalStateException("User does not exist");

    }
    @Transactional
    public void updateClientImage(long id, MultipartFile imageProfil) throws IOException {
        User client1 = this.clientRepository.findClientByclientId(id);
        byte[] imageData = imageProfil.getBytes();
        ImageProfil image = new ImageProfil();
        image.setName(imageProfil.getOriginalFilename());
        image.setType(imageProfil.getContentType());
        image.setImageData(imageData);
        image.setUser(client1);

        if (client1 != null && client1.getImage()==null) {
            client1.setImage(image);
        }
        else
        {
            client1.setImage(null);
            client1.setImage(image);
        }
    }


    public int getNumberOfUsers() {
        return this.clientRepository.getNumberOfUsers();
    }

    public User getUserByFirstNameAndLastName(String firstName, String lastName) {
        return this.clientRepository.findUserByFirstNameAndLastName(firstName, lastName);
    }




}
