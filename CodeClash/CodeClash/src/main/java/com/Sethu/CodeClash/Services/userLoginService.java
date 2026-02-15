package com.Sethu.CodeClash.Services;

import com.Sethu.CodeClash.db.UserDAO;
import com.Sethu.CodeClash.models.User;
import com.Sethu.CodeClash.models.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class userLoginService implements UserDetailsService {

    @Autowired
    private UserDAO userDAO;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userDAO.getUser(username);
        System.out.println(user);
        if(user == null) {
            System.out.println("USER 404");
        }

        return new UserPrincipal(user);
    }
}
