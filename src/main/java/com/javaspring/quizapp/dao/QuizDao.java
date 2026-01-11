package com.javaspring.quizapp.dao;

import com.javaspring.quizapp.entity.Question;
import com.javaspring.quizapp.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao extends JpaRepository<Quiz, Integer> {
}
