package com.elearning.infrastructure.repository;

import com.elearning.domain.model.ProgressoAula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository para ProgressoAula
 */
@Repository
public interface ProgressoAulaRepository extends JpaRepository<ProgressoAula, Long> {
    
    /**
     * Busca progressos por estudante
     */
    List<ProgressoAula> findByEstudanteId(Long estudanteId);
    
    /**
     * Busca progressos por aula
     */
    List<ProgressoAula> findByAulaId(Long aulaId);
    
    /**
     * Busca progresso específico de um estudante em uma aula
     */
    @Query("SELECT p FROM ProgressoAula p WHERE p.estudante.id = :estudanteId AND p.aula.id = :aulaId")
    Optional<ProgressoAula> findByEstudanteIdAndAulaId(@Param("estudanteId") Long estudanteId, @Param("aulaId") Long aulaId);
    
    /**
     * Busca progressos concluídos
     */
    @Query("SELECT p FROM ProgressoAula p WHERE p.concluida = true")
    List<ProgressoAula> findProgressosConcluidos();
    
    /**
     * Busca progressos não concluídos
     */
    @Query("SELECT p FROM ProgressoAula p WHERE p.concluida = false")
    List<ProgressoAula> findProgressosNaoConcluidos();
    
    /**
     * Conta progressos por estudante
     */
    long countByEstudanteId(Long estudanteId);
    
    /**
     * Conta progressos concluídos por estudante
     */
    @Query("SELECT COUNT(p) FROM ProgressoAula p WHERE p.estudante.id = :estudanteId AND p.concluida = true")
    long countProgressosConcluidosPorEstudante(@Param("estudanteId") Long estudanteId);
    
    /**
     * Busca progressos de um estudante em um curso
     */
    @Query("SELECT p FROM ProgressoAula p WHERE p.estudante.id = :estudanteId AND p.aula.curso.id = :cursoId")
    List<ProgressoAula> findByEstudanteIdAndAulaCursoId(@Param("estudanteId") Long estudanteId, @Param("cursoId") Long cursoId);
    
    /**
     * Calcula tempo total assistido por estudante
     */
    @Query("SELECT COALESCE(SUM(p.tempoAssistido), 0) FROM ProgressoAula p WHERE p.estudante.id = :estudanteId")
    Double calcularTempoTotalAssistido(@Param("estudanteId") Long estudanteId);
    
    /**
     * Calcula tempo total assistido por estudante em um curso
     */
    @Query("SELECT COALESCE(SUM(p.tempoAssistido), 0) FROM ProgressoAula p WHERE p.estudante.id = :estudanteId AND p.aula.curso.id = :cursoId")
    Double calcularTempoTotalAssistidoCurso(@Param("estudanteId") Long estudanteId, @Param("cursoId") Long cursoId);
}
