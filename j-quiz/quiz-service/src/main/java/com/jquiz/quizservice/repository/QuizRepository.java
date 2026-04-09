package com.jquiz.quizservice.repository;
import com.jquiz.quizservice.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
public interface QuizRepository extends JpaRepository<Quiz,Integer> {}