package com.elearning.infrastructure.repository;

import com.elearning.domain.model.RespostaQuestao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository para RespostaQuestao
 */
@Repository
public interface RespostaQuestaoRepository extends JpaRepository<RespostaQuestao, Long> {
    
    /**
     * Busca respostas por estudante
     */
    List<RespostaQuestao> findByEstudanteId(Long estudanteId);
    
    /**
     * Busca respostas por questão
     */
    List<RespostaQuestao> findByQuestaoId(Long questaoId);
    
    /**
     * Busca resposta específica de um estudante para uma questão
     */
    @Query("SELECT r FROM RespostaQuestao r WHERE r.estudante.id = :estudanteId AND r.questao.id = :questaoId")
    List<RespostaQuestao> findByEstudanteIdAndQuestaoId(@Param("estudanteId") Long estudanteId, @Param("questaoId") Long questaoId);
    
    /**
     * Busca respostas corretas
     */
    @Query("SELECT r FROM RespostaQuestao r WHERE r.correta = true")
    List<RespostaQuestao> findRespostasCorretas();
    
    /**
     * Busca respostas incorretas
     */
    @Query("SELECT r FROM RespostaQuestao r WHERE r.correta = false")
    List<RespostaQuestao> findRespostasIncorretas();
    
    /**
     * Busca respostas pendentes de correção
     */
    @Query("SELECT r FROM RespostaQuestao r WHERE r.correta IS NULL")
    List<RespostaQuestao> findRespostasPendentesCorrecao();
    
    /**
     * Conta respostas por estudante
     */
    long countByEstudanteId(Long estudanteId);
    
    /**
     * Conta respostas corretas por estudante
     */
    @Query("SELECT COUNT(r) FROM RespostaQuestao r WHERE r.estudante.id = :estudanteId AND r.correta = true")
    long countRespostasCorretasPorEstudante(@Param("estudanteId") Long estudanteId);
    
    /**
     * Calcula pontos totais de um estudante
     */
    @Query("SELECT COALESCE(SUM(r.pontosObtidos), 0) FROM RespostaQuestao r WHERE r.estudante.id = :estudanteId")
    Integer calcularPontosTotaisEstudante(@Param("estudanteId") Long estudanteId);
    
    /**
     * Busca respostas de um estudante em um curso
     */
    @Query("SELECT r FROM RespostaQuestao r WHERE r.estudante.id = :estudanteId AND r.questao.aula.curso.id = :cursoId")
    List<RespostaQuestao> findByEstudanteIdAndQuestaoAulaCursoId(@Param("estudanteId") Long estudanteId, @Param("cursoId") Long cursoId);
}
