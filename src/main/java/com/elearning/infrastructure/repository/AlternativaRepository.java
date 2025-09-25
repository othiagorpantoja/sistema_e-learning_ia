package com.elearning.infrastructure.repository;

import com.elearning.domain.model.Alternativa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository para Alternativa - Demonstra queries JPA simples
 */
@Repository
public interface AlternativaRepository extends JpaRepository<Alternativa, Long> {
    
    /**
     * Busca alternativas por questão
     */
    List<Alternativa> findByQuestaoIdOrderByOrdemAsc(Long questaoId);
    
    /**
     * Busca alternativas corretas de uma questão
     */
    @Query("SELECT a FROM Alternativa a WHERE a.questao.id = :questaoId AND a.correta = true")
    List<Alternativa> findAlternativasCorretas(@Param("questaoId") Long questaoId);
    
    /**
     * Busca alternativa correta de uma questão
     */
    @Query("SELECT a FROM Alternativa a WHERE a.questao.id = :questaoId AND a.correta = true")
    Optional<Alternativa> findAlternativaCorreta(@Param("questaoId") Long questaoId);
    
    /**
     * Conta total de alternativas de uma questão
     */
    long countByQuestaoId(Long questaoId);
    
    /**
     * Conta alternativas corretas de uma questão
     */
    @Query("SELECT COUNT(a) FROM Alternativa a WHERE a.questao.id = :questaoId AND a.correta = true")
    long countAlternativasCorretas(@Param("questaoId") Long questaoId);
    
    /**
     * Verifica se existe alternativa correta para uma questão
     */
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Alternativa a WHERE a.questao.id = :questaoId AND a.correta = true")
    boolean existsAlternativaCorreta(@Param("questaoId") Long questaoId);
    
    /**
     * Busca alternativa por ordem em uma questão
     */
    Optional<Alternativa> findByQuestaoIdAndOrdem(Long questaoId, Integer ordem);
    
    /**
     * Busca maior ordem de alternativa em uma questão
     */
    @Query("SELECT MAX(a.ordem) FROM Alternativa a WHERE a.questao.id = :questaoId")
    Optional<Integer> findMaxOrdemByQuestaoId(@Param("questaoId") Long questaoId);
    
    /**
     * Busca alternativas por texto
     */
    List<Alternativa> findByTextoContainingIgnoreCase(String texto);
}
