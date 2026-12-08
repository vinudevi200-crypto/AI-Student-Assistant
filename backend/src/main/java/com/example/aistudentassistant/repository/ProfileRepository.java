package com.example.aistudentassistant.repository;
import com.example.aistudentassistant.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProfileRepository extends JpaRepository<StudentProfile,Long>{ }