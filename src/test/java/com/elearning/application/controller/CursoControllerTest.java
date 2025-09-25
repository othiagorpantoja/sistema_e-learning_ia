package com.elearning.application.controller;

import com.elearning.application.dto.CriarCursoRequest;
import com.elearning.application.dto.CursoResponse;
import com.elearning.application.service.CursoService;
import com.elearning.domain.model.NivelDificuldade;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes de integração para CursoController
 * Demonstra testes de controllers REST gerados automaticamente pelo Cursor AI
 */
@WebMvcTest(CursoController.class)
class CursoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CursoService cursoService;

    @Autowired
    private ObjectMapper objectMapper;

    private CriarCursoRequest criarCursoRequest;
    private CursoResponse cursoResponse;

    @BeforeEach
    void setUp() {
        // Setup de dados de teste
        criarCursoRequest = new CriarCursoRequest();
        criarCursoRequest.setNome("Java para Iniciantes");
        criarCursoRequest.setDescricao("Aprenda Java do zero ao avançado");
        criarCursoRequest.setPreco(new BigDecimal("99.90"));
        criarCursoRequest.setNivel(NivelDificuldade.INICIANTE);

        cursoResponse = new CursoResponse();
        cursoResponse.setId(1L);
        cursoResponse.setNome("Java para Iniciantes");
        cursoResponse.setDescricao("Aprenda Java do zero ao avançado");
        cursoResponse.setPreco(new BigDecimal("99.90"));
        cursoResponse.setNivel(NivelDificuldade.INICIANTE);
    }

    @Test
    void criarCurso_ComDadosValidos_DeveRetornar201() throws Exception {
        // Arrange
        when(cursoService.criarCurso(any(CriarCursoRequest.class))).thenReturn(cursoResponse);

        // Act & Assert
        mockMvc.perform(post("/cursos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(criarCursoRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Java para Iniciantes"))
                .andExpect(jsonPath("$.descricao").value("Aprenda Java do zero ao avançado"))
                .andExpect(jsonPath("$.preco").value(99.90))
                .andExpect(jsonPath("$.nivel").value("INICIANTE"));
    }

    @Test
    void criarCurso_ComDadosInvalidos_DeveRetornar400() throws Exception {
        // Arrange - dados inválidos
        criarCursoRequest.setNome(""); // Nome vazio
        criarCursoRequest.setPreco(null); // Preço nulo

        // Act & Assert
        mockMvc.perform(post("/cursos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(criarCursoRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void buscarCursoPorId_ComIdExistente_DeveRetornar200() throws Exception {
        // Arrange
        Long cursoId = 1L;
        when(cursoService.buscarCursoPorId(cursoId)).thenReturn(cursoResponse);

        // Act & Assert
        mockMvc.perform(get("/cursos/{id}", cursoId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Java para Iniciantes"));
    }

    @Test
    void listarCursos_DeveRetornar200() throws Exception {
        // Arrange
        when(cursoService.listarCursos(any(), any(), any(), any()))
                .thenReturn(org.springframework.data.domain.PageImpl.of(List.of(cursoResponse)));

        // Act & Assert
        mockMvc.perform(get("/cursos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].nome").value("Java para Iniciantes"));
    }

    @Test
    void listarCursosComFiltros_DeveRetornar200() throws Exception {
        // Arrange
        when(cursoService.listarCursos(any(), any(), any(), any()))
                .thenReturn(org.springframework.data.domain.PageImpl.of(List.of(cursoResponse)));

        // Act & Assert
        mockMvc.perform(get("/cursos")
                        .param("nome", "Java")
                        .param("nivel", "INICIANTE")
                        .param("status", "ATIVO"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    void listarCursosPopulares_DeveRetornar200() throws Exception {
        // Arrange
        when(cursoService.listarCursosPopulares(anyInt())).thenReturn(List.of(cursoResponse));

        // Act & Assert
        mockMvc.perform(get("/cursos/populares")
                        .param("limite", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].nome").value("Java para Iniciantes"));
    }

    @Test
    void listarCursosGratuitos_DeveRetornar200() throws Exception {
        // Arrange
        when(cursoService.listarCursosGratuitos()).thenReturn(List.of(cursoResponse));

        // Act & Assert
        mockMvc.perform(get("/cursos/gratuitos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].nome").value("Java para Iniciantes"));
    }

    @Test
    void buscarCursos_DeveRetornar200() throws Exception {
        // Arrange
        when(cursoService.buscarCursos(anyString())).thenReturn(List.of(cursoResponse));

        // Act & Assert
        mockMvc.perform(get("/cursos/buscar")
                        .param("termo", "Java"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].nome").value("Java para Iniciantes"));
    }

    @Test
    void atualizarCurso_ComDadosValidos_DeveRetornar200() throws Exception {
        // Arrange
        Long cursoId = 1L;
        when(cursoService.atualizarCurso(anyLong(), any())).thenReturn(cursoResponse);

        // Act & Assert
        mockMvc.perform(put("/cursos/{id}", cursoId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(criarCursoRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Java para Iniciantes"));
    }

    @Test
    void removerCurso_DeveRetornar204() throws Exception {
        // Arrange
        Long cursoId = 1L;
        // Mock do método void
        org.mockito.Mockito.doNothing().when(cursoService).removerCurso(cursoId);

        // Act & Assert
        mockMvc.perform(delete("/cursos/{id}", cursoId))
                .andExpect(status().isNoContent());
    }
}
