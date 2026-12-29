package com.exerciciosmodulo6.exercicio2.repository;

import com.exerciciosmodulo6.exercicio2.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MyRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByDataCriacaoBetween(LocalDateTime de, LocalDateTime ate);
    List<Produto> findByDataCriacaoGreaterThanEqual(LocalDateTime de);
    List<Produto> findByDataCriacaoLessThanEqual(LocalDateTime ate);
}
