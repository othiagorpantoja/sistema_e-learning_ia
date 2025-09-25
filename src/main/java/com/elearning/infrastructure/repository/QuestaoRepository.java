package com.elearning.infrastructure.repository;

import com.elearning.domain.model.Questao;
import com.elearning.domain.model.StatusQuestao;
import com.elearning.domain.model.TipoQuestao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository para Questão - Demonstra queries JPA complexas
 */
@Repository
public interface QuestaoRepository extends JpaRepository<Questao, Long> {
    
    /**
     * Busca questões por aula
     */
    List<Questao> findByAulaIdOrderByOrdemAsc(Long aulaId);
    
    /**
     * Busca questões por tipo
     */
    List<Questao> findByTipo(TipoQuestao tipo);
    
    /**
     * Busca questões por status
     */
    List<Questao> findByStatus(StatusQuestao status);
    
    /**
     * Busca questões ativas de uma aula
     */
    @Query("SELECT q FROM Questao q WHERE q.aula.id = :aulaId AND q.status = 'ATIVA' ORDER BY q.ordem ASC")
    List<Questao> findQuestoesAtivasDaAula(@Param("aulaId") Long aulaId);
    
    /**
     * Conta total de questões de uma aula
     */
    long countByAulaId(Long aulaId);
    
    /**
     * Conta questões ativas de uma aula
     */
    @Query("SELECT COUNT(q) FROM Questao q WHERE q.aula.id = :aulaId AND q.status = 'ATIVA'")
    long countQuestoesAtivasDaAula(@Param("aulaId") Long aulaId);
    
    /**
     * Busca questões de múltipla escolha
     */
    List<Questao> findByTipoAndStatus(TipoQuestao tipo, StatusQuestao status);
    
    /**
     * Busca questões dissertativas
     */
    @Query("SELECT q FROM Questao q WHERE q.tipo = 'DISSERTATIVA' AND q.status = 'ATIVA'")
    List<Questao> findQuestoesDissertativas();
    
    /**
     * Busca questões por enunciado
     */
    List<Questao> findByEnunciadoContainingIgnoreCase(String enunciado);
    
    /**
     * Verifica se existe questão com enunciado em uma aula
     */
    boolean existsByEnunciadoAndAulaId(String enunciado, Long aulaId);
    
    /**
     * Busca questão por ordem em uma aula
     */
    Optional<Questao> findByAulaIdAndOrdem(Long aulaId, Integer ordem);
    
    /**
     * Busca maior ordem de questão em uma aula
     */
    @Query("SELECT MAX(q.ordem) FROM Questao q WHERE q.aula.id = :aulaId")
    Optional<Integer> findMaxOrdemByAulaId(@Param("aulaId") Long aulaId);
    
    /**
     * Busca questões com alternativas
     */
    @Query("SELECT q FROM Questao q WHERE SIZE(q.alternativas) > 0")
    List<Questao> findQuestoesComAlternativas();
    
    /**
     * Busca questões sem alternativas
     */
    @Query("SELECT q FROM Questao q WHERE SIZE(q.alternativas) = 0")
    List<Questao> findQuestoesSemAlternativas();
    
    /**
     * Busca questões por pontos
     */
    List<Questao> findByPontos(Integer pontos);
    
    /**
     * Busca questões com mais pontos
     */
    @Query("SELECT q FROM Questao q ORDER BY q.pontos DESC")
    List<Questao> findQuestoesPorPontosDesc();
}
