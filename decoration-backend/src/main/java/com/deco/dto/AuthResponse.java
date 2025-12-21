package com.deco.dto;

public class AuthResponse {

    public String accessToken;
    public String tokenType = "Bearer";
    public AuthResponse(String token){ this.accessToken = token; }
}
