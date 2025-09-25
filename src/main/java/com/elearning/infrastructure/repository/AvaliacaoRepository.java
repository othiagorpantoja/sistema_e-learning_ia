package com.elearning.infrastructure.repository;

import com.elearning.domain.model.Avaliacao;
import com.elearning.domain.model.StatusAvaliacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository para Avaliação
 */
@Repository
public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {
    
    /**
     * Busca avaliações por curso
     */
    List<Avaliacao> findByCursoIdOrderByDataCriacaoDesc(Long cursoId);
    
    /**
     * Busca avaliações por curso e status
     */
    List<Avaliacao> findByCursoIdAndStatusOrderByDataCriacaoDesc(Long cursoId, StatusAvaliacao status);
    
    /**
     * Busca avaliações por estudante
     */
    List<Avaliacao> findByEstudanteIdOrderByDataCriacaoDesc(Long estudanteId);
    
    /**
     * Verifica se estudante já avaliou o curso
     */
    boolean existsByEstudanteIdAndCursoId(Long estudanteId, Long cursoId);
    
    /**
     * Conta avaliações por curso
     */
    long countByCursoId(Long cursoId);
    
    /**
     * Conta avaliações por nota
     */
    long countByNota(Integer nota);
    
    /**
     * Busca avaliações por nota
     */
    List<Avaliacao> findByNota(Integer nota);
    
    /**
     * Busca avaliações positivas (nota >= 4)
     */
    @Query("SELECT a FROM Avaliacao a WHERE a.nota >= 4")
    List<Avaliacao> findAvaliacoesPositivas();
    
    /**
     * Busca avaliações negativas (nota <= 2)
     */
    @Query("SELECT a FROM Avaliacao a WHERE a.nota <= 2")
    List<Avaliacao> findAvaliacoesNegativas();
    
    /**
     * Calcula média de avaliações de um curso
     */
    @Query("SELECT AVG(a.nota) FROM Avaliacao a WHERE a.curso.id = :cursoId AND a.status = 'ATIVA'")
    Double calcularMediaAvaliacoesCurso(@Param("cursoId") Long cursoId);
    
    /**
     * Busca avaliações com comentários
     */
    @Query("SELECT a FROM Avaliacao a WHERE a.comentario IS NOT NULL AND a.comentario != ''")
    List<Avaliacao> findAvaliacoesComComentarios();
    
    /**
     * Busca avaliações que recomendam o curso
     */
    @Query("SELECT a FROM Avaliacao a WHERE a.recomenda = true")
    List<Avaliacao> findAvaliacoesRecomendadas();
}
