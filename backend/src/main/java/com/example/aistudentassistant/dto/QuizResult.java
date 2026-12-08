package com.example.aistudentassistant.dto;
import java.util.List;
public record QuizResult(String subject,int totalQuestions,int correctAnswers,int incorrectAnswers,double percentage,List<AnswerReview> review){ public record AnswerReview(Long questionId,String selectedOption,String correctOption,String explanation,boolean correct){} }