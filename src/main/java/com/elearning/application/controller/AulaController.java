package com.elearning.application.controller;

import com.elearning.application.dto.*;
import com.elearning.application.service.AulaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller para operações com Aulas
 * Demonstra controllers REST com relacionamentos complexos
 */
@RestController
@RequestMapping("/aulas")
@Tag(name = "Aulas", description = "API para gerenciamento de aulas")
@CrossOrigin(origins = "*")
public class AulaController {
    
    private final AulaService aulaService;
    
    public AulaController(AulaService aulaService) {
        this.aulaService = aulaService;
    }
    
    /**
     * Cria uma nova aula
     */
    @PostMapping
    @Operation(summary = "Criar nova aula", description = "Cria uma nova aula em um curso")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Aula criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<AulaResponse> criarAula(@Valid @RequestBody AulaDTO aulaDTO) {
        AulaResponse response = aulaService.criarAula(aulaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Lista aulas de um curso
     */
    @GetMapping("/curso/{cursoId}")
    @Operation(summary = "Listar aulas do curso", description = "Lista todas as aulas de um curso específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de aulas retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<AulaResponse>> listarAulasDoCurso(
            @Parameter(description = "ID do curso") @PathVariable Long cursoId) {
        
        List<AulaResponse> aulas = aulaService.listarAulasDoCurso(cursoId);
        return ResponseEntity.ok(aulas);
    }
    
    /**
     * Busca aula por ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar aula por ID", description = "Retorna uma aula específica pelo ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Aula encontrada"),
        @ApiResponse(responseCode = "404", description = "Aula não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<AulaResponse> buscarAulaPorId(
            @Parameter(description = "ID da aula") @PathVariable Long id) {
        
        AulaResponse aula = aulaService.buscarAulaPorId(id);
        return ResponseEntity.ok(aula);
    }
    
    /**
     * Atualiza uma aula
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar aula", description = "Atualiza uma aula existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Aula atualizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Aula não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<AulaResponse> atualizarAula(
            @Parameter(description = "ID da aula") @PathVariable Long id,
            @Valid @RequestBody AulaDTO aulaDTO) {
        
        AulaResponse response = aulaService.atualizarAula(id, aulaDTO);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Remove uma aula
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Remover aula", description = "Remove uma aula do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Aula removida com sucesso"),
        @ApiResponse(responseCode = "404", description = "Aula não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> removerAula(
            @Parameter(description = "ID da aula") @PathVariable Long id) {
        
        aulaService.removerAula(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Lista aulas gratuitas
     */
    @GetMapping("/gratuitas")
    @Operation(summary = "Aulas gratuitas", description = "Lista todas as aulas gratuitas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de aulas gratuitas"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<AulaResponse>> listarAulasGratuitas() {
        List<AulaResponse> aulas = aulaService.listarAulasGratuitas();
        return ResponseEntity.ok(aulas);
    }
    
    /**
     * Reordena aulas de um curso
     */
    @PutMapping("/reordenar/{cursoId}")
    @Operation(summary = "Reordenar aulas", description = "Reordena as aulas de um curso")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Aulas reordenadas com sucesso"),
        @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> reordenarAulas(
            @Parameter(description = "ID do curso") @PathVariable Long cursoId,
            @RequestBody List<Long> idsAulas) {
        
        aulaService.reordenarAulas(cursoId, idsAulas);
        return ResponseEntity.ok().build();
    }
}
