package com.springbootpro.student.Controller;



import com.springbootpro.student.Entity.Users;
import com.springbootpro.student.Service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
public class UsersController {

    @Autowired
    private UsersService service;

    @PostMapping
    public Users users(@RequestBody Users user){
        return service.addUser(user);
    }
}
