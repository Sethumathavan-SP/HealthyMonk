package com.Sethu.CodeClash.Controller;

import com.Sethu.CodeClash.Services.AuthenticationService;
import com.Sethu.CodeClash.models.LoginResponse;
import com.Sethu.CodeClash.models.SignUpResponse;
import com.Sethu.CodeClash.models.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody UserDTO authentication) {
        return authenticationService.login(authentication);
    }

    @PostMapping("/signup")
    public SignUpResponse signup(@RequestBody UserDTO authentication) {
        return authenticationService.signUp(authentication);
    }
}
