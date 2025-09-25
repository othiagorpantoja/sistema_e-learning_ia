package com.elearning.application.service;

import com.elearning.application.dto.NotificacaoResponse;
import com.elearning.domain.model.*;
import com.elearning.infrastructure.repository.EstudanteRepository;
import com.elearning.infrastructure.repository.NotificacaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para NotificacaoService
 * Demonstra testes com WebSocket e notificações em tempo real
 */
@ExtendWith(MockitoExtension.class)
class NotificacaoServiceTest {

    @Mock
    private NotificacaoRepository notificacaoRepository;

    @Mock
    private EstudanteRepository estudanteRepository;

    @Mock
    private SimpMessagingTemplate messagingTemplate;

    @InjectMocks
    private NotificacaoService notificacaoService;

    private Estudante estudante;
    private Notificacao notificacao;

    @BeforeEach
    void setUp() {
        estudante = new Estudante();
        estudante.setId(1L);
        estudante.setNome("João Silva");
        estudante.setEmail("joao@email.com");

        notificacao = new Notificacao();
        notificacao.setId(1L);
        notificacao.setEstudante(estudante);
        notificacao.setTitulo("Nova Notificação");
        notificacao.setMensagem("Você tem uma nova notificação");
        notificacao.setTipo(TipoNotificacao.INFO);
        notificacao.setStatus(StatusNotificacao.NAO_LIDA);
    }

    @Test
    void enviarNotificacao_ComDadosValidos_DeveCriarEEnviarNotificacao() {
        // Arrange
        when(estudanteRepository.findById(1L)).thenReturn(Optional.of(estudante));
        when(notificacaoRepository.save(any(Notificacao.class))).thenReturn(notificacao);

        // Act
        notificacaoService.enviarNotificacao(1L, "Título", "Mensagem", TipoNotificacao.INFO);

        // Assert
        verify(estudanteRepository).findById(1L);
        verify(notificacaoRepository).save(any(Notificacao.class));
        verify(messagingTemplate).convertAndSend(anyString(), any(NotificacaoResponse.class));
    }

    @Test
    void enviarNotificacao_ComEstudanteInexistente_DeveLancarExcecao() {
        // Arrange
        when(estudanteRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> notificacaoService.enviarNotificacao(1L, "Título", "Mensagem", TipoNotificacao.INFO)
        );

        assertEquals("Estudante não encontrado", exception.getMessage());
        verify(estudanteRepository).findById(1L);
        verify(notificacaoRepository, never()).save(any());
        verify(messagingTemplate, never()).convertAndSend(anyString(), any());
    }

    @Test
    void enviarNotificacaoGlobal_DeveEnviarParaTodosEstudantesAtivos() {
        // Arrange
        Estudante estudante2 = new Estudante();
        estudante2.setId(2L);
        estudante2.setNome("Maria Santos");
        estudante2.setEmail("maria@email.com");

        List<Estudante> estudantes = List.of(estudante, estudante2);
        when(estudanteRepository.findByStatus(StatusEstudante.ATIVO)).thenReturn(estudantes);
        when(notificacaoRepository.save(any(Notificacao.class))).thenReturn(notificacao);

        // Act
        notificacaoService.enviarNotificacaoGlobal("Título Global", "Mensagem Global", TipoNotificacao.INFO);

        // Assert
        verify(estudanteRepository).findByStatus(StatusEstudante.ATIVO);
        verify(notificacaoRepository, times(2)).save(any(Notificacao.class));
        verify(messagingTemplate, times(2)).convertAndSend(anyString(), any(NotificacaoResponse.class));
    }

    @Test
    void notificarNovoCurso_DeveEnviarNotificacaoGlobal() {
        // Arrange
        List<Estudante> estudantes = List.of(estudante);
        when(estudanteRepository.findByStatus(StatusEstudante.ATIVO)).thenReturn(estudantes);
        when(notificacaoRepository.save(any(Notificacao.class))).thenReturn(notificacao);

        // Act
        notificacaoService.notificarNovoCurso("Java Avançado", "Curso completo de Java");

        // Assert
        verify(estudanteRepository).findByStatus(StatusEstudante.ATIVO);
        verify(notificacaoRepository).save(any(Notificacao.class));
        verify(messagingTemplate).convertAndSend(anyString(), any(NotificacaoResponse.class));
    }

    @Test
    void notificarProgressoCurso_DeveEnviarNotificacaoEspecifica() {
        // Arrange
        when(estudanteRepository.findById(1L)).thenReturn(Optional.of(estudante));
        when(notificacaoRepository.save(any(Notificacao.class))).thenReturn(notificacao);

        // Act
        notificacaoService.notificarProgressoCurso(1L, "Java para Iniciantes", 75);

        // Assert
        verify(estudanteRepository).findById(1L);
        verify(notificacaoRepository).save(any(Notificacao.class));
        verify(messagingTemplate).convertAndSend(anyString(), any(NotificacaoResponse.class));
    }

    @Test
    void notificarConclusaoCurso_DeveEnviarNotificacaoEAdicionarPontos() {
        // Arrange
        when(estudanteRepository.findById(1L)).thenReturn(Optional.of(estudante));
        when(notificacaoRepository.save(any(Notificacao.class))).thenReturn(notificacao);
        when(estudanteRepository.save(any(Estudante.class))).thenReturn(estudante);

        // Act
        notificacaoService.notificarConclusaoCurso(1L, "Java para Iniciantes");

        // Assert
        verify(estudanteRepository).findById(1L);
        verify(notificacaoRepository).save(any(Notificacao.class));
        verify(estudanteRepository).save(estudante); // Para adicionar pontos
        verify(messagingTemplate).convertAndSend(anyString(), any(NotificacaoResponse.class));
    }

    @Test
    void listarNotificacoes_DeveRetornarListaDeNotificacoes() {
        // Arrange
        List<Notificacao> notificacoes = List.of(notificacao);
        when(notificacaoRepository.findByEstudanteIdOrderByDataCriacaoDesc(1L)).thenReturn(notificacoes);

        // Act
        List<NotificacaoResponse> resultado = notificacaoService.listarNotificacoes(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Nova Notificação", resultado.get(0).getTitulo());
        assertEquals("Você tem uma nova notificação", resultado.get(0).getMensagem());
        verify(notificacaoRepository).findByEstudanteIdOrderByDataCriacaoDesc(1L);
    }

    @Test
    void marcarComoLida_DeveAtualizarStatus() {
        // Arrange
        when(notificacaoRepository.findById(1L)).thenReturn(Optional.of(notificacao));
        when(notificacaoRepository.save(any(Notificacao.class))).thenReturn(notificacao);

        // Act
        notificacaoService.marcarComoLida(1L);

        // Assert
        verify(notificacaoRepository).findById(1L);
        verify(notificacaoRepository).save(notificacao);
        assertTrue(notificacao.isLida());
    }

    @Test
    void marcarTodasComoLidas_DeveAtualizarTodasNotificacoes() {
        // Arrange
        List<Notificacao> notificacoes = List.of(notificacao);
        when(notificacaoRepository.findByEstudanteIdAndStatus(1L, StatusNotificacao.NAO_LIDA))
                .thenReturn(notificacoes);
        when(notificacaoRepository.saveAll(anyList())).thenReturn(notificacoes);

        // Act
        notificacaoService.marcarTodasComoLidas(1L);

        // Assert
        verify(notificacaoRepository).findByEstudanteIdAndStatus(1L, StatusNotificacao.NAO_LIDA);
        verify(notificacaoRepository).saveAll(notificacoes);
        assertTrue(notificacao.isLida());
    }

    @Test
    void contarNotificacoesNaoLidas_DeveRetornarContagem() {
        // Arrange
        when(notificacaoRepository.countByEstudanteIdAndStatus(1L, StatusNotificacao.NAO_LIDA))
                .thenReturn(5L);

        // Act
        long resultado = notificacaoService.contarNotificacoesNaoLidas(1L);

        // Assert
        assertEquals(5L, resultado);
        verify(notificacaoRepository).countByEstudanteIdAndStatus(1L, StatusNotificacao.NAO_LIDA);
    }
}
