package com.elearning.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

/**
 * DTO para Alternativa
 */
@Schema(description = "DTO para operações com alternativas")
public class AlternativaDTO {
    
    @Schema(description = "ID único da alternativa", example = "1")
    private Long id;
    
    @NotBlank(message = "Texto da alternativa é obrigatório")
    @Size(min = 1, max = 500, message = "Texto deve ter entre 1 e 500 caracteres")
    @Schema(description = "Texto da alternativa", example = "Orientação a objetos", required = true)
    private String texto;
    
    @NotNull(message = "Questão é obrigatória")
    @Schema(description = "ID da questão", example = "1", required = true)
    private Long questaoId;
    
    @Schema(description = "Indica se é a alternativa correta", example = "true")
    private Boolean correta;
    
    @Schema(description = "Ordem da alternativa", example = "1")
    private Integer ordem;
    
    @Schema(description = "Data de criação")
    private LocalDateTime dataCriacao;
    
    @Schema(description = "Data da última atualização")
    private LocalDateTime dataAtualizacao;
    
    // Construtores
    public AlternativaDTO() {}
    
    public AlternativaDTO(String texto, Long questaoId, Boolean correta) {
        this.texto = texto;
        this.questaoId = questaoId;
        this.correta = correta;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    
    public Long getQuestaoId() { return questaoId; }
    public void setQuestaoId(Long questaoId) { this.questaoId = questaoId; }
    
    public Boolean getCorreta() { return correta; }
    public void setCorreta(Boolean correta) { this.correta = correta; }
    
    public Integer getOrdem() { return ordem; }
    public void setOrdem(Integer ordem) { this.ordem = ordem; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
