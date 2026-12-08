package com.example.aistudentassistant.entity;

import jakarta.persistence.*;

@Entity
@Table(name="quiz_questions", indexes=@Index(name="idx_quiz_subject", columnList="subject"))
public class QuizQuestion {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=100)
    private String subject;
    @Column(nullable=false, columnDefinition="TEXT")
    private String questionText;
    @Column(nullable=false) private String optionA;
    @Column(nullable=false) private String optionB;
    @Column(nullable=false) private String optionC;
    @Column(nullable=false) private String optionD;
    @Column(nullable=false, length=1)
    private String correctOption;
    @Column(columnDefinition="TEXT")
    private String explanation;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getSubject(){return subject;} public void setSubject(String subject){this.subject=subject;}
    public String getQuestionText(){return questionText;} public void setQuestionText(String questionText){this.questionText=questionText;}
    public String getOptionA(){return optionA;} public void setOptionA(String optionA){this.optionA=optionA;}
    public String getOptionB(){return optionB;} public void setOptionB(String optionB){this.optionB=optionB;}
    public String getOptionC(){return optionC;} public void setOptionC(String optionC){this.optionC=optionC;}
    public String getOptionD(){return optionD;} public void setOptionD(String optionD){this.optionD=optionD;}
    public String getCorrectOption(){return correctOption;} public void setCorrectOption(String correctOption){this.correctOption=correctOption;}
    public String getExplanation(){return explanation;} public void setExplanation(String explanation){this.explanation=explanation;}
}
