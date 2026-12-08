package com.example.aistudentassistant.config;
import com.example.aistudentassistant.entity.*;
import com.example.aistudentassistant.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
@Configuration
public class QuizDataSeeder {
 @Bean CommandLineRunner seedQuiz(QuizQuestionRepository repo){return args->{if(repo.count()>0)return;add(repo,"Java","Which keyword is used for class inheritance?","implements","extends","inherits","instanceof","B","extends enables inheritance in Java.");add(repo,"Java","Which collection does not allow duplicate elements?","List","Map","Set","Queue","C","Set represents a collection of unique elements.");add(repo,"Python","Which keyword defines a function in Python?","func","function","def","define","C","The def keyword declares a Python function.");add(repo,"Python","What is the output type of len([1,2,3])?","String","Float","Boolean","Integer","D","len() returns an integer count.");};}
 private void add(QuizQuestionRepository repo,String subject,String question,String a,String b,String c,String d,String correct,String explanation){QuizQuestion q=new QuizQuestion();q.setSubject(subject);q.setQuestionText(question);q.setOptionA(a);q.setOptionB(b);q.setOptionC(c);q.setOptionD(d);q.setCorrectOption(correct);q.setExplanation(explanation);repo.save(q);}
}