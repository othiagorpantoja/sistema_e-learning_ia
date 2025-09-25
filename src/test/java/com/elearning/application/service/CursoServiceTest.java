package com.elearning.application.service;

import com.elearning.application.dto.CriarCursoRequest;
import com.elearning.application.dto.CursoResponse;
import com.elearning.application.mapper.CursoMapper;
import com.elearning.domain.model.Curso;
import com.elearning.domain.model.NivelDificuldade;
import com.elearning.infrastructure.repository.CursoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para CursoService
 * Demonstra como o Cursor AI pode gerar testes completos automaticamente
 */
@ExtendWith(MockitoExtension.class)
class CursoServiceTest {

    @Mock
    private CursoRepository cursoRepository;

    @Mock
    private CursoMapper cursoMapper;

    @InjectMocks
    private CursoService cursoService;

    private CriarCursoRequest criarCursoRequest;
    private Curso curso;
    private CursoResponse cursoResponse;

    @BeforeEach
    void setUp() {
        // Setup de dados de teste - gerado automaticamente pelo Cursor AI
        criarCursoRequest = new CriarCursoRequest();
        criarCursoRequest.setNome("Java para Iniciantes");
        criarCursoRequest.setDescricao("Aprenda Java do zero ao avançado");
        criarCursoRequest.setPreco(new BigDecimal("99.90"));
        criarCursoRequest.setNivel(NivelDificuldade.INICIANTE);

        curso = new Curso();
        curso.setId(1L);
        curso.setNome("Java para Iniciantes");
        curso.setDescricao("Aprenda Java do zero ao avançado");
        curso.setPreco(new BigDecimal("99.90"));
        curso.setNivel(NivelDificuldade.INICIANTE);

        cursoResponse = new CursoResponse();
        cursoResponse.setId(1L);
        cursoResponse.setNome("Java para Iniciantes");
        cursoResponse.setDescricao("Aprenda Java do zero ao avançado");
        cursoResponse.setPreco(new BigDecimal("99.90"));
        cursoResponse.setNivel(NivelDificuldade.INICIANTE);
    }

    @Test
    void criarCurso_ComDadosValidos_DeveRetornarCursoCriado() {
        // Arrange - configuração dos mocks
        when(cursoRepository.existsByNome(anyString())).thenReturn(false);
        when(cursoMapper.toEntity(any(CriarCursoRequest.class))).thenReturn(curso);
        when(cursoRepository.save(any(Curso.class))).thenReturn(curso);
        when(cursoMapper.toResponse(any(Curso.class))).thenReturn(cursoResponse);

        // Act - execução do método
        CursoResponse resultado = cursoService.criarCurso(criarCursoRequest);

        // Assert - verificação dos resultados
        assertNotNull(resultado);
        assertEquals("Java para Iniciantes", resultado.getNome());
        assertEquals("Aprenda Java do zero ao avançado", resultado.getDescricao());
        assertEquals(new BigDecimal("99.90"), resultado.getPreco());
        assertEquals(NivelDificuldade.INICIANTE, resultado.getNivel());

        // Verificação das interações com os mocks
        verify(cursoRepository).existsByNome("Java para Iniciantes");
        verify(cursoMapper).toEntity(criarCursoRequest);
        verify(cursoRepository).save(curso);
        verify(cursoMapper).toResponse(curso);
    }

    @Test
    void criarCurso_ComNomeDuplicado_DeveLancarExcecao() {
        // Arrange
        when(cursoRepository.existsByNome(anyString())).thenReturn(true);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> cursoService.criarCurso(criarCursoRequest)
        );

        assertEquals("Já existe um curso com este nome", exception.getMessage());
        verify(cursoRepository).existsByNome("Java para Iniciantes");
        verify(cursoMapper, never()).toEntity(any());
        verify(cursoRepository, never()).save(any());
    }

    @Test
    void criarCurso_ComPrecoZero_DeveDefinirPrecoZero() {
        // Arrange
        criarCursoRequest.setPreco(BigDecimal.ZERO);
        curso.setPreco(BigDecimal.ZERO);
        cursoResponse.setPreco(BigDecimal.ZERO);

        when(cursoRepository.existsByNome(anyString())).thenReturn(false);
        when(cursoMapper.toEntity(any(CriarCursoRequest.class))).thenReturn(curso);
        when(cursoRepository.save(any(Curso.class))).thenReturn(curso);
        when(cursoMapper.toResponse(any(Curso.class))).thenReturn(cursoResponse);

        // Act
        CursoResponse resultado = cursoService.criarCurso(criarCursoRequest);

        // Assert
        assertNotNull(resultado);
        assertEquals(BigDecimal.ZERO, resultado.getPreco());
        verify(cursoRepository).save(curso);
    }

    @Test
    void buscarCursoPorId_ComIdExistente_DeveRetornarCurso() {
        // Arrange
        Long cursoId = 1L;
        when(cursoRepository.findById(cursoId)).thenReturn(Optional.of(curso));
        when(cursoMapper.toResponse(any(Curso.class))).thenReturn(cursoResponse);

        // Act
        CursoResponse resultado = cursoService.buscarCursoPorId(cursoId);

        // Assert
        assertNotNull(resultado);
        assertEquals(cursoId, resultado.getId());
        verify(cursoRepository).findById(cursoId);
        verify(cursoMapper).toResponse(curso);
    }

    @Test
    void buscarCursoPorId_ComIdInexistente_DeveLancarExcecao() {
        // Arrange
        Long cursoId = 999L;
        when(cursoRepository.findById(cursoId)).thenReturn(Optional.empty());

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> cursoService.buscarCursoPorId(cursoId)
        );

        assertEquals("Curso não encontrado com ID: 999", exception.getMessage());
        verify(cursoRepository).findById(cursoId);
        verify(cursoMapper, never()).toResponse(any());
    }

    @Test
    void atualizarCurso_ComDadosValidos_DeveRetornarCursoAtualizado() {
        // Arrange
        Long cursoId = 1L;
        when(cursoRepository.findById(cursoId)).thenReturn(Optional.of(curso));
        when(cursoRepository.existsByNome(anyString())).thenReturn(false);
        when(cursoRepository.save(any(Curso.class))).thenReturn(curso);
        when(cursoMapper.toResponse(any(Curso.class))).thenReturn(cursoResponse);

        // Act
        CursoResponse resultado = cursoService.atualizarCurso(cursoId, new com.elearning.application.dto.CursoDTO());

        // Assert
        assertNotNull(resultado);
        verify(cursoRepository).findById(cursoId);
        verify(cursoRepository).save(curso);
        verify(cursoMapper).toResponse(curso);
    }

    @Test
    void removerCurso_ComCursoSemInscricoes_DeveRemoverCurso() {
        // Arrange
        Long cursoId = 1L;
        when(cursoRepository.findById(cursoId)).thenReturn(Optional.of(curso));

        // Act
        cursoService.removerCurso(cursoId);

        // Assert
        verify(cursoRepository).findById(cursoId);
        verify(cursoRepository).delete(curso);
    }

    @Test
    void removerCurso_ComCursoComInscricoes_DeveLancarExcecao() {
        // Arrange
        Long cursoId = 1L;
        curso.getInscricoes().add(new com.elearning.domain.model.Inscricao());
        when(cursoRepository.findById(cursoId)).thenReturn(Optional.of(curso));

        // Act & Assert
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> cursoService.removerCurso(cursoId)
        );

        assertEquals("Não é possível remover curso com inscrições ativas", exception.getMessage());
        verify(cursoRepository).findById(cursoId);
        verify(cursoRepository, never()).delete(any());
    }
}
