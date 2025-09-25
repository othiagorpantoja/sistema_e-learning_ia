package com.elearning.application.controller;

import com.elearning.application.dto.*;
import com.elearning.application.service.AvaliacaoService;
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
 * Controller para sistema de avaliações e relatórios
 * Demonstra controllers com funcionalidades complexas de relatórios
 */
@RestController
@RequestMapping("/avaliacoes")
@Tag(name = "Avaliações", description = "API para sistema de avaliações e relatórios")
@CrossOrigin(origins = "*")
public class AvaliacaoController {
    
    private final AvaliacaoService avaliacaoService;
    
    public AvaliacaoController(AvaliacaoService avaliacaoService) {
        this.avaliacaoService = avaliacaoService;
    }
    
    /**
     * Cria uma nova avaliação
     */
    @PostMapping
    @Operation(summary = "Criar avaliação", description = "Cria uma nova avaliação de curso")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Avaliação criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Curso ou estudante não encontrado"),
        @ApiResponse(responseCode = "409", description = "Estudante já avaliou este curso"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<AvaliacaoResponse> criarAvaliacao(@Valid @RequestBody CriarAvaliacaoRequest request) {
        AvaliacaoResponse response = avaliacaoService.criarAvaliacao(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Lista avaliações de um curso
     */
    @GetMapping("/curso/{cursoId}")
    @Operation(summary = "Listar avaliações do curso", description = "Lista todas as avaliações de um curso específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de avaliações retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<AvaliacaoResponse>> listarAvaliacoesDoCurso(
            @Parameter(description = "ID do curso") @PathVariable Long cursoId) {
        
        List<AvaliacaoResponse> avaliacoes = avaliacaoService.listarAvaliacoesDoCurso(cursoId);
        return ResponseEntity.ok(avaliacoes);
    }
    
    /**
     * Calcula estatísticas de avaliações de um curso
     */
    @GetMapping("/curso/{cursoId}/estatisticas")
    @Operation(summary = "Estatísticas do curso", description = "Calcula estatísticas de avaliações de um curso")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estatísticas calculadas com sucesso"),
        @ApiResponse(responseCode = "404", description = "Curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<EstatisticasAvaliacaoResponse> calcularEstatisticasCurso(
            @Parameter(description = "ID do curso") @PathVariable Long cursoId) {
        
        EstatisticasAvaliacaoResponse estatisticas = avaliacaoService.calcularEstatisticasCurso(cursoId);
        return ResponseEntity.ok(estatisticas);
    }
    
    /**
     * Gera relatório de progresso do estudante
     */
    @GetMapping("/relatorios/progresso")
    @Operation(summary = "Relatório de progresso", description = "Gera relatório de progresso de um estudante em um curso")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Relatório gerado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Estudante ou curso não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<RelatorioProgressoResponse> gerarRelatorioProgresso(
            @Parameter(description = "ID do estudante") @RequestParam Long estudanteId,
            @Parameter(description = "ID do curso") @RequestParam Long cursoId) {
        
        RelatorioProgressoResponse relatorio = avaliacaoService.gerarRelatorioProgresso(estudanteId, cursoId);
        return ResponseEntity.ok(relatorio);
    }
    
    /**
     * Gera relatório geral do sistema
     */
    @GetMapping("/relatorios/geral")
    @Operation(summary = "Relatório geral", description = "Gera relatório geral com estatísticas do sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Relatório gerado com sucesso"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<RelatorioGeralResponse> gerarRelatorioGeral() {
        RelatorioGeralResponse relatorio = avaliacaoService.gerarRelatorioGeral();
        return ResponseEntity.ok(relatorio);
    }
}
