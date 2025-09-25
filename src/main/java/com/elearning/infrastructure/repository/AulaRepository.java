package com.elearning.infrastructure.repository;

import com.elearning.domain.model.Aula;
import com.elearning.domain.model.StatusAula;
import com.elearning.domain.model.TipoAula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository para Aula - Demonstra queries JPA com relacionamentos
 */
@Repository
public interface AulaRepository extends JpaRepository<Aula, Long> {
    
    /**
     * Busca aulas por curso
     */
    List<Aula> findByCursoIdOrderByOrdemAsc(Long cursoId);
    
    /**
     * Busca aulas por tipo
     */
    List<Aula> findByTipo(TipoAula tipo);
    
    /**
     * Busca aulas por status
     */
    List<Aula> findByStatus(StatusAula status);
    
    /**
     * Busca aulas gratuitas
     */
    List<Aula> findByGratuitaTrue();
    
    /**
     * Busca aulas ativas de um curso
     */
    @Query("SELECT a FROM Aula a WHERE a.curso.id = :cursoId AND a.status = 'ATIVA' ORDER BY a.ordem ASC")
    List<Aula> findAulasAtivasDoCurso(@Param("cursoId") Long cursoId);
    
    /**
     * Busca próxima aula de um curso
     */
    @Query("SELECT a FROM Aula a WHERE a.curso.id = :cursoId AND a.ordem > :ordemAtual ORDER BY a.ordem ASC")
    Optional<Aula> findProximaAula(@Param("cursoId") Long cursoId, @Param("ordemAtual") Integer ordemAtual);
    
    /**
     * Busca aula anterior de um curso
     */
    @Query("SELECT a FROM Aula a WHERE a.curso.id = :cursoId AND a.ordem < :ordemAtual ORDER BY a.ordem DESC")
    Optional<Aula> findAulaAnterior(@Param("cursoId") Long cursoId, @Param("ordemAtual") Integer ordemAtual);
    
    /**
     * Conta total de aulas de um curso
     */
    long countByCursoId(Long cursoId);
    
    /**
     * Conta aulas ativas de um curso
     */
    @Query("SELECT COUNT(a) FROM Aula a WHERE a.curso.id = :cursoId AND a.status = 'ATIVA'")
    long countAulasAtivasDoCurso(@Param("cursoId") Long cursoId);
    
    /**
     * Busca aulas com vídeo
     */
    @Query("SELECT a FROM Aula a WHERE a.urlVideo IS NOT NULL AND a.urlVideo != ''")
    List<Aula> findAulasComVideo();
    
    /**
     * Busca aulas com material
     */
    @Query("SELECT a FROM Aula a WHERE a.urlMaterial IS NOT NULL AND a.urlMaterial != ''")
    List<Aula> findAulasComMaterial();
    
    /**
     * Busca aulas por título
     */
    List<Aula> findByTituloContainingIgnoreCase(String titulo);
    
    /**
     * Verifica se existe aula com título em um curso
     */
    boolean existsByTituloAndCursoId(String titulo, Long cursoId);
    
    /**
     * Busca aula por ordem em um curso
     */
    Optional<Aula> findByCursoIdAndOrdem(Long cursoId, Integer ordem);
    
    /**
     * Busca maior ordem de aula em um curso
     */
    @Query("SELECT MAX(a.ordem) FROM Aula a WHERE a.curso.id = :cursoId")
    Optional<Integer> findMaxOrdemByCursoId(@Param("cursoId") Long cursoId);
}
