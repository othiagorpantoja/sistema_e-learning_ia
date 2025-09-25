package com.elearning.application.service;

import com.elearning.application.dto.*;
import com.elearning.domain.model.*;
import com.elearning.infrastructure.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para AvaliacaoService
 * Demonstra testes complexos com regras de negócio gerados automaticamente
 */
@ExtendWith(MockitoExtension.class)
class AvaliacaoServiceTest {

    @Mock
    private AvaliacaoRepository avaliacaoRepository;

    @Mock
    private CursoRepository cursoRepository;

    @Mock
    private EstudanteRepository estudanteRepository;

    @Mock
    private RespostaQuestaoRepository respostaQuestaoRepository;

    @Mock
    private ProgressoAulaRepository progressoAulaRepository;

    @InjectMocks
    private AvaliacaoService avaliacaoService;

    private CriarAvaliacaoRequest criarAvaliacaoRequest;
    private Curso curso;
    private Estudante estudante;
    private Avaliacao avaliacao;

    @BeforeEach
    void setUp() {
        // Setup de dados de teste
        criarAvaliacaoRequest = new CriarAvaliacaoRequest();
        criarAvaliacaoRequest.setEstudanteId(1L);
        criarAvaliacaoRequest.setCursoId(1L);
        criarAvaliacaoRequest.setNota(5);
        criarAvaliacaoRequest.setComentario("Excelente curso!");
        criarAvaliacaoRequest.setRecomenda(true);

        curso = new Curso();
        curso.setId(1L);
        curso.setNome("Java para Iniciantes");

        estudante = new Estudante();
        estudante.setId(1L);
        estudante.setNome("João Silva");
        estudante.setEmail("joao@email.com");

        avaliacao = new Avaliacao();
        avaliacao.setId(1L);
        avaliacao.setEstudante(estudante);
        avaliacao.setCurso(curso);
        avaliacao.setNota(5);
        avaliacao.setComentario("Excelente curso!");
        avaliacao.setRecomenda(true);
    }

    @Test
    void criarAvaliacao_ComDadosValidos_DeveRetornarAvaliacaoCriada() {
        // Arrange
        Inscricao inscricao = new Inscricao();
        inscricao.setEstudante(estudante);
        inscricao.setCurso(curso);
        curso.getInscricoes().add(inscricao);

        when(cursoRepository.findById(1L)).thenReturn(Optional.of(curso));
        when(estudanteRepository.findById(1L)).thenReturn(Optional.of(estudante));
        when(avaliacaoRepository.existsByEstudanteIdAndCursoId(1L, 1L)).thenReturn(false);
        when(avaliacaoRepository.save(any(Avaliacao.class))).thenReturn(avaliacao);

        // Act
        AvaliacaoResponse resultado = avaliacaoService.criarAvaliacao(criarAvaliacaoRequest);

        // Assert
        assertNotNull(resultado);
        assertEquals(5, resultado.getNota());
        assertEquals("Excelente curso!", resultado.getComentario());
        assertTrue(resultado.getRecomenda());

        verify(cursoRepository).findById(1L);
        verify(estudanteRepository).findById(1L);
        verify(avaliacaoRepository).existsByEstudanteIdAndCursoId(1L, 1L);
        verify(avaliacaoRepository).save(any(Avaliacao.class));
        verify(estudanteRepository).save(estudante); // Para adicionar pontos
    }

    @Test
    void criarAvaliacao_ComEstudanteNaoInscrito_DeveLancarExcecao() {
        // Arrange
        when(cursoRepository.findById(1L)).thenReturn(Optional.of(curso));
        when(estudanteRepository.findById(1L)).thenReturn(Optional.of(estudante));
        when(avaliacaoRepository.existsByEstudanteIdAndCursoId(1L, 1L)).thenReturn(false);

        // Act & Assert
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> avaliacaoService.criarAvaliacao(criarAvaliacaoRequest)
        );

        assertEquals("Estudante não está inscrito no curso", exception.getMessage());
        verify(cursoRepository).findById(1L);
        verify(estudanteRepository).findById(1L);
        verify(avaliacaoRepository, never()).save(any());
    }

    @Test
    void criarAvaliacao_ComEstudanteJaAvaliou_DeveLancarExcecao() {
        // Arrange
        when(cursoRepository.findById(1L)).thenReturn(Optional.of(curso));
        when(estudanteRepository.findById(1L)).thenReturn(Optional.of(estudante));
        when(avaliacaoRepository.existsByEstudanteIdAndCursoId(1L, 1L)).thenReturn(true);

        // Act & Assert
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> avaliacaoService.criarAvaliacao(criarAvaliacaoRequest)
        );

        assertEquals("Estudante já avaliou este curso", exception.getMessage());
        verify(avaliacaoRepository, never()).save(any());
    }

    @Test
    void calcularEstatisticasCurso_ComAvaliacoes_DeveRetornarEstatisticas() {
        // Arrange
        List<Avaliacao> avaliacoes = List.of(
                createAvaliacao(5, true),
                createAvaliacao(4, true),
                createAvaliacao(3, false),
                createAvaliacao(5, true),
                createAvaliacao(2, false)
        );

        when(avaliacaoRepository.findByCursoIdAndStatus(1L, StatusAvaliacao.ATIVA))
                .thenReturn(avaliacoes);

        // Act
        EstatisticasAvaliacaoResponse resultado = avaliacaoService.calcularEstatisticasCurso(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(5, resultado.getTotalAvaliacoes());
        assertEquals(new BigDecimal("3.8"), resultado.getMediaAvaliacoes());
        assertEquals(2L, resultado.getNota5());
        assertEquals(1L, resultado.getNota4());
        assertEquals(1L, resultado.getNota3());
        assertEquals(1L, resultado.getNota2());
        assertEquals(0L, resultado.getNota1());
        assertEquals(3L, resultado.getTotalRecomendacoes());
    }

    @Test
    void calcularEstatisticasCurso_SemAvaliacoes_DeveRetornarEstatisticasZeradas() {
        // Arrange
        when(avaliacaoRepository.findByCursoIdAndStatus(1L, StatusAvaliacao.ATIVA))
                .thenReturn(List.of());

        // Act
        EstatisticasAvaliacaoResponse resultado = avaliacaoService.calcularEstatisticasCurso(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(0, resultado.getTotalAvaliacoes());
        assertEquals(BigDecimal.ZERO, resultado.getMediaAvaliacoes());
        assertEquals(0L, resultado.getNota5());
        assertEquals(0L, resultado.getNota4());
        assertEquals(0L, resultado.getNota3());
        assertEquals(0L, resultado.getNota2());
        assertEquals(0L, resultado.getNota1());
    }

    @Test
    void gerarRelatorioProgresso_ComDadosValidos_DeveRetornarRelatorio() {
        // Arrange
        Aula aula1 = new Aula();
        aula1.setId(1L);
        aula1.setTitulo("Aula 1");
        aula1.setDuracao(new BigDecimal("30"));

        Aula aula2 = new Aula();
        aula2.setId(2L);
        aula2.setTitulo("Aula 2");
        aula2.setDuracao(new BigDecimal("45"));

        curso.getAulas().add(aula1);
        curso.getAulas().add(aula2);

        ProgressoAula progresso1 = new ProgressoAula();
        progresso1.setEstudante(estudante);
        progresso1.setAula(aula1);
        progresso1.setTempoAssistido(new BigDecimal("30"));
        progresso1.setConcluida(true);

        ProgressoAula progresso2 = new ProgressoAula();
        progresso2.setEstudante(estudante);
        progresso2.setAula(aula2);
        progresso2.setTempoAssistido(new BigDecimal("20"));
        progresso2.setConcluida(false);

        RespostaQuestao resposta1 = new RespostaQuestao();
        resposta1.setEstudante(estudante);
        resposta1.setCorreta(true);
        resposta1.setPontosObtidos(10);

        when(estudanteRepository.findById(1L)).thenReturn(Optional.of(estudante));
        when(cursoRepository.findById(1L)).thenReturn(Optional.of(curso));
        when(progressoAulaRepository.findByEstudanteIdAndAulaCursoId(1L, 1L))
                .thenReturn(List.of(progresso1, progresso2));
        when(respostaQuestaoRepository.findByEstudanteIdAndQuestaoAulaCursoId(1L, 1L))
                .thenReturn(List.of(resposta1));

        // Act
        RelatorioProgressoResponse resultado = avaliacaoService.gerarRelatorioProgresso(1L, 1L);

        // Assert
        assertNotNull(resultado);
        assertEquals("João Silva", resultado.getNomeEstudante());
        assertEquals("Java para Iniciantes", resultado.getNomeCurso());
        assertEquals(2, resultado.getTotalAulas());
        assertEquals(2, resultado.getAulasIniciadas());
        assertEquals(1, resultado.getAulasConcluidas());
        assertEquals(new BigDecimal("50.0"), resultado.getPercentualConclusao());
        assertEquals(new BigDecimal("50"), resultado.getTempoTotalAssistido());
        assertEquals(1, resultado.getTotalQuestoes());
        assertEquals(1, resultado.getQuestoesCorretas());
        assertEquals(10, resultado.getPontosObtidos());
    }

    private Avaliacao createAvaliacao(int nota, boolean recomenda) {
        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setNota(nota);
        avaliacao.setRecomenda(recomenda);
        return avaliacao;
    }
}
