package com.elearning.infrastructure.repository;

import com.elearning.domain.model.Estudante;
import com.elearning.domain.model.StatusEstudante;
import com.elearning.domain.model.TipoEstudante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository para Estudante
 */
@Repository
public interface EstudanteRepository extends JpaRepository<Estudante, Long> {
    
    /**
     * Busca estudante por email
     */
    Optional<Estudante> findByEmail(String email);
    
    /**
     * Verifica se email já existe
     */
    boolean existsByEmail(String email);
    
    /**
     * Busca estudantes por status
     */
    List<Estudante> findByStatus(StatusEstudante status);
    
    /**
     * Busca estudantes por tipo
     */
    List<Estudante> findByTipo(TipoEstudante tipo);
    
    /**
     * Busca estudantes ativos
     */
    List<Estudante> findByStatusOrderByDataCriacaoDesc(StatusEstudante status);
    
    /**
     * Conta estudantes por status
     */
    long countByStatus(StatusEstudante status);
    
    /**
     * Conta estudantes por tipo
     */
    long countByTipo(TipoEstudante tipo);
    
    /**
     * Busca estudantes por nome
     */
    List<Estudante> findByNomeContainingIgnoreCase(String nome);
    
    /**
     * Busca estudantes premium
     */
    @Query("SELECT e FROM Estudante e WHERE e.tipo = 'PREMIUM'")
    List<Estudante> findEstudantesPremium();
    
    /**
     * Busca estudantes com mais pontos
     */
    @Query("SELECT e FROM Estudante e ORDER BY e.pontos DESC")
    List<Estudante> findEstudantesPorPontos();
    
    /**
     * Busca estudantes por nível
     */
    List<Estudante> findByNivel(Integer nivel);
    
    /**
     * Busca estudantes que acessaram recentemente
     */
    @Query("SELECT e FROM Estudante e WHERE e.ultimoAcesso >= :data")
    List<Estudante> findEstudantesAtivosRecentes(@Param("data") LocalDateTime data);
    
    /**
     * Busca estudantes criados em um período
     */
    @Query("SELECT e FROM Estudante e WHERE e.dataCriacao BETWEEN :dataInicio AND :dataFim")
    List<Estudante> findEstudantesCriadosEntre(
            @Param("dataInicio") LocalDateTime dataInicio,
            @Param("dataFim") LocalDateTime dataFim);
}
