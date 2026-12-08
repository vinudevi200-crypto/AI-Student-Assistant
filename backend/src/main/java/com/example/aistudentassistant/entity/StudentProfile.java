package com.example.aistudentassistant.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="student_profile")
public class StudentProfile {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=120)
    private String name="Student";
    @Column(length=180)
    private String email;
    @Column(length=160)
    private String course;
    @Column(length=40)
    private String yearOfStudy;
    @Column(nullable=false)
    private Instant createdAt=Instant.now();
    @Column(nullable=false)
    private Instant updatedAt=Instant.now();

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getCourse(){return course;} public void setCourse(String course){this.course=course;}
    public String getYearOfStudy(){return yearOfStudy;} public void setYearOfStudy(String yearOfStudy){this.yearOfStudy=yearOfStudy;}
    public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
    public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant updatedAt){this.updatedAt=updatedAt;}
}
