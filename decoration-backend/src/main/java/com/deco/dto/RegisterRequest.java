package com.deco.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank
    @Size(max=100) public String name;
    @NotBlank @Email
    public String email;
    @NotBlank @Size(min=8, max=100)
    public String password;
//    @Pattern public String phone; // optional
    public String role; // CUSTOMER or DECORATOR (optional)
}
