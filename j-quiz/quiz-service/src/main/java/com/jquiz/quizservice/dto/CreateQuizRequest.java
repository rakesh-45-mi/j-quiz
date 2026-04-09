package com.jquiz.quizservice.dto;
import lombok.Data;
@Data public class CreateQuizRequest { private String title; private String category; private int numQuestions; }