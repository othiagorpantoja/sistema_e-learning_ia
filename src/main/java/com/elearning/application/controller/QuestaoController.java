package com.elearning.application.controller;

import com.elearning.application.dto.*;
import com.elearning.application.service.QuestaoService;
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
 * Controller para operações com Questões
 * Demonstra controllers com validações complexas e relacionamentos
 */
@RestController
@RequestMapping("/questoes")
@Tag(name = "Questões", description = "API para gerenciamento de questões")
@CrossOrigin(origins = "*")
public class QuestaoController {
    
    private final QuestaoService questaoService;
    
    public QuestaoController(QuestaoService questaoService) {
        this.questaoService = questaoService;
    }
    
    /**
     * Cria uma nova questão
     */
    @PostMapping
    @Operation(summary = "Criar nova questão", description = "Cria uma nova questão para uma aula")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Questão criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Aula não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<QuestaoResponse> criarQuestao(@Valid @RequestBody QuestaoDTO questaoDTO) {
        QuestaoResponse response = questaoService.criarQuestao(questaoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Lista questões de uma aula
     */
    @GetMapping("/aula/{aulaId}")
    @Operation(summary = "Listar questões da aula", description = "Lista todas as questões de uma aula específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de questões retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Aula não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<QuestaoResponse>> listarQuestoesDaAula(
            @Parameter(description = "ID da aula") @PathVariable Long aulaId) {
        
        List<QuestaoResponse> questoes = questaoService.listarQuestoesDaAula(aulaId);
        return ResponseEntity.ok(questoes);
    }
    
    /**
     * Busca questão por ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Buscar questão por ID", description = "Retorna uma questão específica pelo ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Questão encontrada"),
        @ApiResponse(responseCode = "404", description = "Questão não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<QuestaoResponse> buscarQuestaoPorId(
            @Parameter(description = "ID da questão") @PathVariable Long id) {
        
        QuestaoResponse questao = questaoService.buscarQuestaoPorId(id);
        return ResponseEntity.ok(questao);
    }
    
    /**
     * Atualiza uma questão
     */
    @PutMapping("/{id}")
    @Operation(summary = "Atualizar questão", description = "Atualiza uma questão existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Questão atualizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Questão não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<QuestaoResponse> atualizarQuestao(
            @Parameter(description = "ID da questão") @PathVariable Long id,
            @Valid @RequestBody QuestaoDTO questaoDTO) {
        
        QuestaoResponse response = questaoService.atualizarQuestao(id, questaoDTO);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Remove uma questão
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Remover questão", description = "Remove uma questão do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Questão removida com sucesso"),
        @ApiResponse(responseCode = "404", description = "Questão não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> removerQuestao(
            @Parameter(description = "ID da questão") @PathVariable Long id) {
        
        questaoService.removerQuestao(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Cria uma nova alternativa para uma questão
     */
    @PostMapping("/{questaoId}/alternativas")
    @Operation(summary = "Criar alternativa", description = "Cria uma nova alternativa para uma questão")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Alternativa criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Questão não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<AlternativaResponse> criarAlternativa(
            @Parameter(description = "ID da questão") @PathVariable Long questaoId,
            @Valid @RequestBody AlternativaDTO alternativaDTO) {
        
        AlternativaResponse response = questaoService.criarAlternativa(questaoId, alternativaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Lista alternativas de uma questão
     */
    @GetMapping("/{questaoId}/alternativas")
    @Operation(summary = "Listar alternativas", description = "Lista todas as alternativas de uma questão")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de alternativas retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Questão não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<AlternativaResponse>> listarAlternativas(
            @Parameter(description = "ID da questão") @PathVariable Long questaoId) {
        
        List<AlternativaResponse> alternativas = questaoService.listarAlternativas(questaoId);
        return ResponseEntity.ok(alternativas);
    }
    
    /**
     * Atualiza uma alternativa
     */
    @PutMapping("/alternativas/{id}")
    @Operation(summary = "Atualizar alternativa", description = "Atualiza uma alternativa existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Alternativa atualizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Alternativa não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<AlternativaResponse> atualizarAlternativa(
            @Parameter(description = "ID da alternativa") @PathVariable Long id,
            @Valid @RequestBody AlternativaDTO alternativaDTO) {
        
        AlternativaResponse response = questaoService.atualizarAlternativa(id, alternativaDTO);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Remove uma alternativa
     */
    @DeleteMapping("/alternativas/{id}")
    @Operation(summary = "Remover alternativa", description = "Remove uma alternativa do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Alternativa removida com sucesso"),
        @ApiResponse(responseCode = "404", description = "Alternativa não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> removerAlternativa(
            @Parameter(description = "ID da alternativa") @PathVariable Long id) {
        
        questaoService.removerAlternativa(id);
        return ResponseEntity.noContent().build();
    }
}
