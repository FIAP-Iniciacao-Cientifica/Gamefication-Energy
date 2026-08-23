package com.fiap.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.fiap.demo.model.Questoes;

public interface QuestoesRepository extends JpaRepository<Questoes, Long> {
    @Query(value = "SELECT * FROM question ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Questoes findRandomQuestion();
}