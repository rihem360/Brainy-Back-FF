package com.Backend.Net4Molly.auth;
import com.Backend.Net4Molly.Repository.ClientRepository;
import com.Backend.Net4Molly.config.JwtService;
import com.Backend.Net4Molly.models.Role;
import com.Backend.Net4Molly.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final PasswordEncoder passwordEncoder;
private final ClientRepository userRepository;
private final JwtService jwtService;
private  final  ClientRepository clientRepository;
private final AuthenticationManager authenticationManager;

   public String register(RegisterRequest request) {
       var user = User.builder()
               .firstName(request.getFirstName())
               .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
               .dateOfBirth(request.getDateOfBirth())
               .bio(request.getBio())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();
       User userVerif = this.userRepository.findByEmail(request.getEmail());
       if(userVerif != null)
     {throw new IllegalStateException("Email already taken");
       }
       else {
           this.userRepository.save(user);
           return "User registered successfully";
       }
   }
    public AuthenticationResponse authenticate(AuthenticationRequest request , boolean admin) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        var user = userRepository.findByEmail(request.getEmail());
        if (admin && user.getRole() != Role.ADMIN) {
            return null;
        }

        var jwtToken = this.jwtService.generateToken(user);
        return  AuthenticationResponse.builder()
                .token(jwtToken).build();
    }


    public long getIdClient(String email ){
        User client = this.clientRepository.findByEmail(email);
        return client.getClientId();
    }
}
