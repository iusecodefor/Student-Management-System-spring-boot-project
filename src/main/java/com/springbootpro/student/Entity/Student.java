package com.springbootpro.student.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer age;
    private Integer totalMarks;
    private String email;
    private String phoneNumber;
    private String address;

    private String course;
    private String department;
    private Integer year;
    private Double percentage;
    private String grade;

    private LocalDate admissionDate;
    private Boolean active;
    @Enumerated(EnumType.STRING)
    private Status status;    // ENROLLED, COMPLETED

    private LocalDate createdAt;
    private LocalDate updatedAt;

    @PrePersist
    public void prePersist(){
        this.createdAt = LocalDate.now();
        this.updatedAt = LocalDate.now();
    }

    @PreUpdate
    public void preUpdate(){
        this.updatedAt = LocalDate.now();
    }
}