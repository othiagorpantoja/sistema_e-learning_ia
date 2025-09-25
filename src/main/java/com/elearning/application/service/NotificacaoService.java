package com.elearning.application.service;

import com.elearning.domain.model.Estudante;
import com.elearning.domain.model.Notificacao;
import com.elearning.domain.model.TipoNotificacao;
import com.elearning.infrastructure.repository.EstudanteRepository;
import com.elearning.infrastructure.repository.NotificacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço para sistema de notificações em tempo real
 * Demonstra integração com WebSocket para notificações automáticas
 */
@Service
@Transactional
public class NotificacaoService {
    
    private final NotificacaoRepository notificacaoRepository;
    private final EstudanteRepository estudanteRepository;
    private final SimpMessagingTemplate messagingTemplate;
    
    @Autowired
    public NotificacaoService(NotificacaoRepository notificacaoRepository,
                             EstudanteRepository estudanteRepository,
                             SimpMessagingTemplate messagingTemplate) {
        this.notificacaoRepository = notificacaoRepository;
        this.estudanteRepository = estudanteRepository;
        this.messagingTemplate = messagingTemplate;
    }
    
    /**
     * Cria e envia notificação para um estudante específico
     */
    public void enviarNotificacao(Long estudanteId, String titulo, String mensagem, TipoNotificacao tipo) {
        Estudante estudante = estudanteRepository.findById(estudanteId)
                .orElseThrow(() -> new IllegalArgumentException("Estudante não encontrado"));
        
        Notificacao notificacao = new Notificacao(estudante, titulo, mensagem, tipo);
        notificacao = notificacaoRepository.save(notificacao);
        
        // Enviar via WebSocket
        enviarNotificacaoWebSocket(estudanteId, notificacao);
    }
    
    /**
     * Cria e envia notificação para todos os estudantes
     */
    public void enviarNotificacaoGlobal(String titulo, String mensagem, TipoNotificacao tipo) {
        List<Estudante> estudantes = estudanteRepository.findByStatus(com.elearning.domain.model.StatusEstudante.ATIVO);
        
        for (Estudante estudante : estudantes) {
            Notificacao notificacao = new Notificacao(estudante, titulo, mensagem, tipo);
            notificacao = notificacaoRepository.save(notificacao);
            
            // Enviar via WebSocket
            enviarNotificacaoWebSocket(estudante.getId(), notificacao);
        }
    }
    
    /**
     * Notifica sobre novo curso disponível
     */
    public void notificarNovoCurso(String nomeCurso, String descricao) {
        String titulo = "Novo Curso Disponível!";
        String mensagem = String.format("O curso '%s' está agora disponível: %s", nomeCurso, descricao);
        
        enviarNotificacaoGlobal(titulo, mensagem, TipoNotificacao.INFO);
    }
    
    /**
     * Notifica sobre progresso em curso
     */
    public void notificarProgressoCurso(Long estudanteId, String nomeCurso, int percentual) {
        String titulo = "Progresso no Curso";
        String mensagem = String.format("Você completou %d%% do curso '%s'! Continue assim!", percentual, nomeCurso);
        
        enviarNotificacao(estudanteId, titulo, mensagem, TipoNotificacao.SUCESSO);
    }
    
    /**
     * Notifica sobre conclusão de curso
     */
    public void notificarConclusaoCurso(Long estudanteId, String nomeCurso) {
        String titulo = "Parabéns! Curso Concluído!";
        String mensagem = String.format("Você concluiu o curso '%s'! Parabéns pela dedicação!", nomeCurso);
        
        enviarNotificacao(estudanteId, titulo, mensagem, TipoNotificacao.SUCESSO);
        
        // Adicionar pontos por conclusão
        Estudante estudante = estudanteRepository.findById(estudanteId).orElse(null);
        if (estudante != null) {
            estudante.adicionarPontos(50); // 50 pontos por concluir curso
            estudanteRepository.save(estudante);
        }
    }
    
    /**
     * Notifica sobre nova aula disponível
     */
    public void notificarNovaAula(Long estudanteId, String nomeAula, String nomeCurso) {
        String titulo = "Nova Aula Disponível";
        String mensagem = String.format("A aula '%s' do curso '%s' está disponível!", nomeAula, nomeCurso);
        
        enviarNotificacao(estudanteId, titulo, mensagem, TipoNotificacao.INFO);
    }
    
    /**
     * Notifica sobre avaliação de curso
     */
    public void notificarAvaliacaoCurso(Long estudanteId, String nomeCurso) {
        String titulo = "Avalie o Curso";
        String mensagem = String.format("Que tal avaliar o curso '%s'? Sua opinião é muito importante!", nomeCurso);
        
        enviarNotificacao(estudanteId, titulo, mensagem, TipoNotificacao.INFO);
    }
    
    /**
     * Notifica sobre conquista de nível
     */
    public void notificarNovoNivel(Long estudanteId, int novoNivel) {
        String titulo = "Novo Nível Alcançado!";
        String mensagem = String.format("Parabéns! Você alcançou o nível %d! Continue evoluindo!", novoNivel);
        
        enviarNotificacao(estudanteId, titulo, mensagem, TipoNotificacao.SUCESSO);
    }
    
    /**
     * Lista notificações de um estudante
     */
    @Transactional(readOnly = true)
    public List<com.elearning.application.dto.NotificacaoResponse> listarNotificacoes(Long estudanteId) {
        List<Notificacao> notificacoes = notificacaoRepository.findByEstudanteIdOrderByDataCriacaoDesc(estudanteId);
        
        return notificacoes.stream()
                .map(com.elearning.application.dto.NotificacaoResponse::new)
                .collect(Collectors.toList());
    }
    
    /**
     * Marca notificação como lida
     */
    public void marcarComoLida(Long notificacaoId) {
        Notificacao notificacao = notificacaoRepository.findById(notificacaoId)
                .orElseThrow(() -> new IllegalArgumentException("Notificação não encontrada"));
        
        notificacao.marcarComoLida();
        notificacaoRepository.save(notificacao);
    }
    
    /**
     * Marca todas as notificações como lidas
     */
    public void marcarTodasComoLidas(Long estudanteId) {
        List<Notificacao> notificacoes = notificacaoRepository.findByEstudanteIdAndStatusOrderByDataCriacaoDesc(estudanteId, com.elearning.domain.model.StatusNotificacao.NAO_LIDA);
        
        for (Notificacao notificacao : notificacoes) {
            notificacao.marcarComoLida();
        }
        
        notificacaoRepository.saveAll(notificacoes);
    }
    
    /**
     * Conta notificações não lidas
     */
    @Transactional(readOnly = true)
    public long contarNotificacoesNaoLidas(Long estudanteId) {
        return notificacaoRepository.countByEstudanteIdAndStatus(estudanteId, com.elearning.domain.model.StatusNotificacao.NAO_LIDA);
    }
    
    /**
     * Envia notificação via WebSocket
     */
    private void enviarNotificacaoWebSocket(Long estudanteId, Notificacao notificacao) {
        com.elearning.application.dto.NotificacaoResponse response = new com.elearning.application.dto.NotificacaoResponse(notificacao);
        String destino = "/topic/notifications/" + estudanteId;
        messagingTemplate.convertAndSend(destino, response);
    }
}
