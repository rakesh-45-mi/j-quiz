package com.jquiz.quizservice.service;
import com.jquiz.quizservice.dto.*;
import com.jquiz.quizservice.feign.QuestionClient;
import com.jquiz.quizservice.model.Quiz;
import com.jquiz.quizservice.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class QuizService {
    private final QuizRepository repo;
    private final QuestionClient questionClient;

    public ResponseEntity<String> createQuiz(CreateQuizRequest req) {
        List<Integer> ids = questionClient.getQuestionsForQuiz(req.getCategory(), req.getNumQuestions()).getBody();
        Quiz quiz = Quiz.builder().title(req.getTitle()).category(req.getCategory()).questionIds(ids).build();
        repo.save(quiz);
        return ResponseEntity.ok("Quiz created: " + quiz.getTitle());
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Quiz quiz = repo.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
        return questionClient.getQuestionsById(quiz.getQuestionIds());
    }

    public ResponseEntity<Integer> submitQuiz(Integer id, List<Response> responses) {
        return questionClient.getScore(responses);
    }

    public ResponseEntity<List<Quiz>> getAllQuizzes() { return ResponseEntity.ok(repo.findAll()); }
}