package com.example.aistudentassistant.dto;
import java.util.List;
public record QuizQuestionResponse(Long id,String subject,String questionText,List<String> options){}