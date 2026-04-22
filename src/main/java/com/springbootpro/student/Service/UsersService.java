package com.springbootpro.student.Service;


import com.springbootpro.student.Config.PasswordEncode;
import com.springbootpro.student.Entity.Users;
import com.springbootpro.student.Repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsersService {

    @Autowired
    private UsersRepository repository;

    @Autowired
    private PasswordEncode passwordEncode;


    public Users addUser(Users users){
        users.setPassword(passwordEncode.passwordEncoder().encode(users.getPassword()));
        return repository.save(users);
    }
}
