package com.Backend.Net4Molly.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterRequest {
    private String password;
    private String email;
    public String firstName;
    private String lastName;
    private Date dateOfBirth;
    private String bio ;
    private String phoneNumber;




}
