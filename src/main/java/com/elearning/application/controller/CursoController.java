package com.elearning.application.controller;

import com.elearning.application.dto.*;
import com.elearning.application.service.CursoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller para operações com Cursos
 * Demonstra como o Cursor AI pode gerar controllers REST completos com validações automáticas
 */
@RestController
@RequestMapping("/cursos")
@Tag(name = "Cursos", description = "API para gerenciamento de cursos")
@CrossOrigin(origins = "*")
public class CursoController {
    
    private final CursoService cursoService;
    
    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }
    
    /**
     * Cria um novo curso
     * O Cursor AI sugere automaticamente validações e tratamentos de erro
     */
    @PostMapping
    @Operation(summary = "Criar novo curso", description = "Cria um novo curso no sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Curso criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<CursoResponse> criarCurso(
            @Valid @RequestBody CriarCursoRequest request) {
        
        CursoResponse response = cursoService.criarCurso(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Lista todos os cursos com paginação
     */
    @GetMapping
    @Operation(summary = "Listar cursos", description = "Lista todos os cursos com paginação e filtros")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de cursos retornada com sucesso"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Page<CursoResponse>> listarCursos(
            @Parameter(description = "Parâmetros de paginação") Pageable pageable,
            @Parameter(description = "Filtrar por nome") @RequestParam(required = false) String nome,
            @Parameter(description = "Filtrar por nível") @RequestParam(required = false) String nivel,
            @Parameter(description = "Filtrar por status") @RequestParam(required = false) String status) {
        
        Page<CursoResponse> cursos = cursoService.listarCursos(pageable, nome, nivel, status);
        return ResponseEntity.ok(cursos);
    }
    
    /**
     * Busca curso por ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar curso por ID", description = "Retorna um curso específico pelo ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Curso encontrado"),
        @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<CursoResponse> buscarCursoPorId(
            @Parameter(description = "ID do curso") @PathVariable Long id) {
        
        CursoResponse curso = cursoService.buscarCursoPorId(id);
        return ResponseEntity.ok(curso);
    }
    
    /**
     * Atualiza um curso existente
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar curso", description = "Atualiza um curso existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Curso atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<CursoResponse> atualizarCurso(
            @Parameter(description = "ID do curso") @PathVariable Long id,
            @Valid @RequestBody CursoDTO cursoDTO) {
        
        CursoResponse response = cursoService.atualizarCurso(id, cursoDTO);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Remove um curso
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Remover curso", description = "Remove um curso do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Curso removido com sucesso"),
        @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> removerCurso(
            @Parameter(description = "ID do curso") @PathVariable Long id) {
        
        cursoService.removerCurso(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Lista cursos mais populares
     */
    @GetMapping("/populares")
    @Operation(summary = "Cursos populares", description = "Lista os cursos mais populares")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de cursos populares"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<CursoResponse>> listarCursosPopulares(
            @Parameter(description = "Número de cursos a retornar") @RequestParam(defaultValue = "10") int limite) {
        
        List<CursoResponse> cursos = cursoService.listarCursosPopulares(limite);
        return ResponseEntity.ok(cursos);
    }
    
    /**
     * Lista cursos gratuitos
     */
    @GetMapping("/gratuitos")
    @Operation(summary = "Cursos gratuitos", description = "Lista todos os cursos gratuitos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de cursos gratuitos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<CursoResponse>> listarCursosGratuitos() {
        
        List<CursoResponse> cursos = cursoService.listarCursosGratuitos();
        return ResponseEntity.ok(cursos);
    }
    
    /**
     * Busca cursos por tags
     */
    @GetMapping("/buscar")
    @Operation(summary = "Buscar cursos", description = "Busca cursos por tags ou palavras-chave")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Resultados da busca"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<CursoResponse>> buscarCursos(
            @Parameter(description = "Termo de busca") @RequestParam String termo) {
        
        List<CursoResponse> cursos = cursoService.buscarCursos(termo);
        return ResponseEntity.ok(cursos);
    }
}
