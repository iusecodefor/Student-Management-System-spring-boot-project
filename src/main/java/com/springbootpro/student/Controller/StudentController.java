package com.springbootpro.student.Controller;


import com.springbootpro.student.Entity.Student;
import com.springbootpro.student.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Student addStudent(@RequestBody Student student){
        return service.addStudent(student);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
        return service.updateStudent(id, student);
    }

    @GetMapping("/{page}/{size}")
    @PreAuthorize("hasRole('ADMIN')")
    public Page<Student> getAll(@PathVariable int page, @PathVariable int size){
        return service.getAll(page, size);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteById(@PathVariable Long id){
        return service.deleteById(id);
    }

    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteAll(){
        return service.deleteAll();
    }

    @GetMapping("/user/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public Student getById(@PathVariable Long id){
        return service.getById(id);
    }
}

