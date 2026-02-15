package com.Sethu.CodeClash.Services;

import com.Sethu.CodeClash.db.UserDAO;
import com.Sethu.CodeClash.models.LoginResponse;
import com.Sethu.CodeClash.models.SignUpResponse;
import com.Sethu.CodeClash.models.User;
import com.Sethu.CodeClash.models.UserDTO;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthenticationService {

    @Autowired
    private UserDAO userDAO;

    @Autowired
    JwtService jwtService;
    @Autowired
    AuthenticationManager authenticationManager;

    public LoginResponse login (UserDTO user) {

        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));

        if(auth.isAuthenticated()) {
            return new LoginResponse(true,jwtService.generateToken(user.getUsername()),user);
        }
        return null;
    }

    public SignUpResponse signUp (UserDTO user) {

        if (userDAO.isUserPresent(user.getUsername())) {
            return new SignUpResponse(false, "Email already registered");
        }

        String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        String userName = user.getUsername();

        boolean created = userDAO.createUser(user.getEmail(), userName, hashedPassword);

        if (created) {
            return new SignUpResponse(true, jwtService.generateToken(user.getUsername()));
        } else {
            return new SignUpResponse(false, "Failed to create user");
        }
    }
}


