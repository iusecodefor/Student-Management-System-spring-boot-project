package com.springbootpro.student.Service;


import com.springbootpro.student.Entity.CustomUserDetails;
import com.springbootpro.student.Entity.Users;
import com.springbootpro.student.Repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImp implements UserDetailsService {

    @Autowired
    private UsersRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users oldUser = repository.findByUsername(username).orElseThrow(()->new RuntimeException("name not found"));
        return new CustomUserDetails(oldUser);
    }
}
