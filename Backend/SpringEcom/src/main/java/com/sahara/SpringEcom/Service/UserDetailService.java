package com.sahara.SpringEcom.Service;

import com.sahara.SpringEcom.Entity.User;
import com.sahara.SpringEcom.Entity.UserPrincipal;
import com.sahara.SpringEcom.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepo.findByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException("Username not found");
        }

        return new UserPrincipal(user);
    }
}
