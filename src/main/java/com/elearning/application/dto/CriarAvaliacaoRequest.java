package com.elearning.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Request para criação de avaliação
 */
@Schema(description = "Request para criar uma nova avaliação de curso")
public class CriarAvaliacaoRequest {
    
    @NotNull(message = "ID do estudante é obrigatório")
    @Schema(description = "ID do estudante", example = "1", required = true)
    private Long estudanteId;
    
    @NotNull(message = "ID do curso é obrigatório")
    @Schema(description = "ID do curso", example = "1", required = true)
    private Long cursoId;
    
    @NotNull(message = "Nota é obrigatória")
    @Min(value = 1, message = "Nota deve ser pelo menos 1")
    @Max(value = 5, message = "Nota deve ser no máximo 5")
    @Schema(description = "Nota da avaliação (1 a 5)", example = "5", required = true)
    private Integer nota;
    
    @Size(max = 1000, message = "Comentário deve ter no máximo 1000 caracteres")
    @Schema(description = "Comentário sobre o curso", example = "Excelente curso, muito didático!")
    private String comentario;
    
    @Schema(description = "Se recomenda o curso", example = "true")
    private Boolean recomenda;
    
    // Construtores
    public CriarAvaliacaoRequest() {}
    
    public CriarAvaliacaoRequest(Long estudanteId, Long cursoId, Integer nota) {
        this.estudanteId = estudanteId;
        this.cursoId = cursoId;
        this.nota = nota;
    }
    
    // Getters e Setters
    public Long getEstudanteId() { return estudanteId; }
    public void setEstudanteId(Long estudanteId) { this.estudanteId = estudanteId; }
    
    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }
    
    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }
    
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    
    public Boolean getRecomenda() { return recomenda; }
    public void setRecomenda(Boolean recomenda) { this.recomenda = recomenda; }
}
