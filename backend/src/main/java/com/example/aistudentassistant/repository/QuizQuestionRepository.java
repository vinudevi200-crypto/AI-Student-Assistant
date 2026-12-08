package com.example.aistudentassistant.repository;
import com.example.aistudentassistant.entity.QuizQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface QuizQuestionRepository extends JpaRepository<QuizQuestion,Long>{ List<QuizQuestion> findBySubjectIgnoreCase(String subject); List<QuizQuestion> findDistinctBySubjectNotNull(); }