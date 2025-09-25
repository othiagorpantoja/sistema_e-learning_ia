package com.elearning.infrastructure.repository;

import com.elearning.domain.model.Notificacao;
import com.elearning.domain.model.StatusNotificacao;
import com.elearning.domain.model.TipoNotificacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository para Notificação
 */
@Repository
public interface NotificacaoRepository extends JpaRepository<Notificacao, Long> {
    
    /**
     * Busca notificações por estudante
     */
    List<Notificacao> findByEstudanteIdOrderByDataCriacaoDesc(Long estudanteId);
    
    /**
     * Busca notificações por estudante e status
     */
    List<Notificacao> findByEstudanteIdAndStatusOrderByDataCriacaoDesc(Long estudanteId, StatusNotificacao status);
    
    /**
     * Busca notificações não lidas
     */
    @Query("SELECT n FROM Notificacao n WHERE n.estudante.id = :estudanteId AND n.status = 'NAO_LIDA' ORDER BY n.dataCriacao DESC")
    List<Notificacao> findNotificacoesNaoLidas(@Param("estudanteId") Long estudanteId);
    
    /**
     * Conta notificações por estudante
     */
    long countByEstudanteId(Long estudanteId);
    
    /**
     * Conta notificações não lidas por estudante
     */
    long countByEstudanteIdAndStatus(Long estudanteId, StatusNotificacao status);
    
    /**
     * Busca notificações por tipo
     */
    List<Notificacao> findByTipo(TipoNotificacao tipo);
    
    /**
     * Busca notificações por tipo e estudante
     */
    List<Notificacao> findByEstudanteIdAndTipoOrderByDataCriacaoDesc(Long estudanteId, TipoNotificacao tipo);
    
    /**
     * Busca notificações criadas em um período
     */
    @Query("SELECT n FROM Notificacao n WHERE n.dataCriacao BETWEEN :dataInicio AND :dataFim")
    List<Notificacao> findNotificacoesCriadasEntre(
            @Param("dataInicio") LocalDateTime dataInicio,
            @Param("dataFim") LocalDateTime dataFim);
    
    /**
     * Busca notificações antigas (para limpeza)
     */
    @Query("SELECT n FROM Notificacao n WHERE n.dataCriacao < :dataLimite")
    List<Notificacao> findNotificacoesAntigas(@Param("dataLimite") LocalDateTime dataLimite);
    
    /**
     * Busca notificações lidas antigas
     */
    @Query("SELECT n FROM Notificacao n WHERE n.status = 'LIDA' AND n.dataLeitura < :dataLimite")
    List<Notificacao> findNotificacoesLidasAntigas(@Param("dataLimite") LocalDateTime dataLimite);
}
