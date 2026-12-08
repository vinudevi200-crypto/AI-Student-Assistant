package com.example.aistudentassistant.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name="quiz_attempts")
public class QuizAttempt {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private String subject;
    @Column(nullable=false) private int totalQuestions;
    @Column(nullable=false) private int correctAnswers;
    @Column(nullable=false) private double score;
    @Column(nullable=false)
    private Instant completedAt=Instant.now();

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getSubject(){return subject;} public void setSubject(String subject){this.subject=subject;}
    public int getTotalQuestions(){return totalQuestions;} public void setTotalQuestions(int totalQuestions){this.totalQuestions=totalQuestions;}
    public int getCorrectAnswers(){return correctAnswers;} public void setCorrectAnswers(int correctAnswers){this.correctAnswers=correctAnswers;}
    public double getScore(){return score;} public void setScore(double score){this.score=score;}
    public Instant getCompletedAt(){return completedAt;} public void setCompletedAt(Instant completedAt){this.completedAt=completedAt;}
}
