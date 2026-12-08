package com.example.aistudentassistant.repository;
import com.example.aistudentassistant.entity.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt,Long>{ }