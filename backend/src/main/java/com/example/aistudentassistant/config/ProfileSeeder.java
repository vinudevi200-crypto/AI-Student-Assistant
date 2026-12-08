package com.example.aistudentassistant.config;
import com.example.aistudentassistant.entity.StudentProfile;
import com.example.aistudentassistant.repository.ProfileRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
@Configuration
public class ProfileSeeder { @Bean CommandLineRunner seedProfile(ProfileRepository repo){return args->{if(repo.count()==0){StudentProfile p=new StudentProfile();p.setName("Student");repo.save(p);}};} }