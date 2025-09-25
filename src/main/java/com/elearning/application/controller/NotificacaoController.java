package com.elearning.application.controller;

import com.elearning.application.service.NotificacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller para sistema de notificações
 * Demonstra integração com WebSocket para notificações em tempo real
 */
@RestController
@RequestMapping("/notificacoes")
@Tag(name = "Notificações", description = "API para sistema de notificações em tempo real")
@CrossOrigin(origins = "*")
public class NotificacaoController {
    
    private final NotificacaoService notificacaoService;
    
    public NotificacaoController(NotificacaoService notificacaoService) {
        this.notificacaoService = notificacaoService;
    }
    
    /**
     * Lista notificações de um estudante
     */
    @GetMapping("/estudante/{estudanteId}")
    @Operation(summary = "Listar notificações", description = "Lista todas as notificações de um estudante")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de notificações retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Estudante não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<List<com.elearning.application.dto.NotificacaoResponse>> listarNotificacoes(
            @Parameter(description = "ID do estudante") @PathVariable Long estudanteId) {
        
        List<com.elearning.application.dto.NotificacaoResponse> notificacoes = notificacaoService.listarNotificacoes(estudanteId);
        return ResponseEntity.ok(notificacoes);
    }
    
    /**
     * Marca notificação como lida
     */
    @PutMapping("/{notificacaoId}/marcar-lida")
    @Operation(summary = "Marcar como lida", description = "Marca uma notificação específica como lida")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Notificação marcada como lida"),
        @ApiResponse(responseCode = "404", description = "Notificação não encontrada"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> marcarComoLida(
            @Parameter(description = "ID da notificação") @PathVariable Long notificacaoId) {
        
        notificacaoService.marcarComoLida(notificacaoId);
        return ResponseEntity.ok().build();
    }
    
    /**
     * Marca todas as notificações como lidas
     */
    @PutMapping("/estudante/{estudanteId}/marcar-todas-lidas")
    @Operation(summary = "Marcar todas como lidas", description = "Marca todas as notificações de um estudante como lidas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Todas as notificações marcadas como lidas"),
        @ApiResponse(responseCode = "404", description = "Estudante não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Void> marcarTodasComoLidas(
            @Parameter(description = "ID do estudante") @PathVariable Long estudanteId) {
        
        notificacaoService.marcarTodasComoLidas(estudanteId);
        return ResponseEntity.ok().build();
    }
    
    /**
     * Conta notificações não lidas
     */
    @GetMapping("/estudante/{estudanteId}/nao-lidas")
    @Operation(summary = "Contar não lidas", description = "Conta o número de notificações não lidas de um estudante")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Contagem retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Estudante não encontrado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<Long> contarNotificacoesNaoLidas(
            @Parameter(description = "ID do estudante") @PathVariable Long estudanteId) {
        
        long count = notificacaoService.contarNotificacoesNaoLidas(estudanteId);
        return ResponseEntity.ok(count);
    }
}
