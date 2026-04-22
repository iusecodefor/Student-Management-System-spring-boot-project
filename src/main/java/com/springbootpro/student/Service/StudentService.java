package com.springbootpro.student.Service;



import com.springbootpro.student.Entity.Student;
import com.springbootpro.student.Repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    //Add Student
    public Student addStudent(Student student){
        return repository.save(student);
    }


    //update
    public Student updateStudent(Long id, Student student){
        Optional<Student> studentOptional = repository.findById(id);
        if(studentOptional.isPresent()){
            Student existStudent = studentOptional.get();
            existStudent.setName(student.getName());
            existStudent.setAge(student.getAge());
            existStudent.setTotalMarks(student.getTotalMarks());
            existStudent.setEmail(student.getEmail());
            existStudent.setPhoneNumber(student.getPhoneNumber());
            existStudent.setAddress(student.getAddress());
            existStudent.setCourse(student.getCourse());
            existStudent.setDepartment(student.getDepartment());
            existStudent.setYear(student.getYear());
            existStudent.setPercentage(student.getPercentage());
            existStudent.setGrade(student.getGrade());
            existStudent.setAdmissionDate(student.getAdmissionDate());
            existStudent.setActive(student.getActive());
            existStudent.setStatus(student.getStatus());
            return repository.save(existStudent);
        }
        throw new RuntimeException("Id Not Found");
    }

    public Page<Student> getAll(int page, int size){
        Pageable pages = PageRequest.of(page, size);
        return repository.findAll(pages);
    }

    public String deleteById(Long id){
        Optional<Student> optionalStudent = repository.findById(id);
        if(optionalStudent.isPresent()){
            repository.deleteById(id);
            return "Successfully Delete";
        }
        throw new RuntimeException("Id Not Found");
    }

    public String deleteAll(){
        repository.deleteAll();
        return "Delete Success";
    }

    public Student getById(Long id){
        return repository.findById(id).orElseThrow(()->
                new RuntimeException("Id Not Found"));
    }
}
