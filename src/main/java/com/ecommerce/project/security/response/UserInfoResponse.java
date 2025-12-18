package com.ecommerce.project.security.response;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.ResponseCookie;

import java.util.List;

@Setter
@Getter
public class UserInfoResponse {

    private Long id;
    private String token;
    private String username;
    private List<String> roles;

    public UserInfoResponse(Long id, String username, String token, List<String> roles) {
        this.id = id;
        this.username = username;
        this.token = token;
        this.roles = roles;
    }

    public UserInfoResponse(Long id, String username, List<String> roles) {
        this.id = id;
        this.username = username;
        this.roles = roles;
    }
}
