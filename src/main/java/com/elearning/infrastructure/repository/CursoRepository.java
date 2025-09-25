package com.elearning.infrastructure.repository;

import com.elearning.domain.model.Curso;
import com.elearning.domain.model.NivelDificuldade;
import com.elearning.domain.model.StatusCurso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository para Curso - Demonstra queries JPA complexas geradas automaticamente
 */
@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    
    /**
     * Busca cursos por nome (case insensitive)
     */
    List<Curso> findByNomeContainingIgnoreCase(String nome);
    
    /**
     * Busca cursos por nível de dificuldade
     */
    List<Curso> findByNivel(NivelDificuldade nivel);
    
    /**
     * Busca cursos por status
     */
    List<Curso> findByStatus(StatusCurso status);
    
    /**
     * Busca cursos ativos
     */
    List<Curso> findByStatusOrderByDataCriacaoDesc(StatusCurso status);
    
    /**
     * Busca cursos gratuitos
     */
    @Query("SELECT c FROM Curso c WHERE c.preco = 0 OR c.preco IS NULL")
    List<Curso> findCursosGratuitos();
    
    /**
     * Busca cursos por faixa de preço
     */
    List<Curso> findByPrecoBetween(BigDecimal precoMinimo, BigDecimal precoMaximo);
    
    /**
     * Busca cursos por tags
     */
    @Query("SELECT c FROM Curso c WHERE LOWER(c.tags) LIKE LOWER(CONCAT('%', :tag, '%'))")
    List<Curso> findByTag(@Param("tag") String tag);
    
    /**
     * Busca cursos com paginação e filtros
     */
    @Query("SELECT c FROM Curso c WHERE " +
           "(:nome IS NULL OR LOWER(c.nome) LIKE LOWER(CONCAT('%', :nome, '%'))) AND " +
           "(:nivel IS NULL OR c.nivel = :nivel) AND " +
           "(:status IS NULL OR c.status = :status)")
    Page<Curso> findCursosComFiltros(
            @Param("nome") String nome,
            @Param("nivel") NivelDificuldade nivel,
            @Param("status") StatusCurso status,
            Pageable pageable);
    
    /**
     * Busca cursos mais populares (por número de inscrições)
     */
    @Query("SELECT c FROM Curso c ORDER BY SIZE(c.inscricoes) DESC")
    List<Curso> findCursosPopulares(Pageable pageable);
    
    /**
     * Busca cursos com melhor avaliação
     */
    @Query("SELECT c FROM Curso c WHERE SIZE(c.avaliacoes) > 0 " +
           "ORDER BY (SELECT AVG(a.nota) FROM Avaliacao a WHERE a.curso = c) DESC")
    List<Curso> findCursosComMelhorAvaliacao(Pageable pageable);
    
    /**
     * Conta total de cursos por status
     */
    long countByStatus(StatusCurso status);
    
    /**
     * Conta total de cursos por nível
     */
    long countByNivel(NivelDificuldade nivel);
    
    /**
     * Busca curso por nome exato
     */
    Optional<Curso> findByNome(String nome);
    
    /**
     * Verifica se existe curso com nome (para validação de unicidade)
     */
    boolean existsByNome(String nome);
    
    /**
     * Busca cursos criados em um período
     */
    @Query("SELECT c FROM Curso c WHERE c.dataCriacao BETWEEN :dataInicio AND :dataFim")
    List<Curso> findCursosCriadosEntre(
            @Param("dataInicio") java.time.LocalDateTime dataInicio,
            @Param("dataFim") java.time.LocalDateTime dataFim);
    
    /**
     * Busca cursos com busca textual completa
     */
    @Query("SELECT c FROM Curso c WHERE " +
           "LOWER(c.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(c.descricao) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(c.tags) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Curso> buscarCursosPorTermo(@Param("termo") String termo);
}
