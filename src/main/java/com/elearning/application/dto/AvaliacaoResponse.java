package com.elearning.application.dto;

import com.elearning.domain.model.Avaliacao;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Response para avaliações
 */
@Schema(description = "Response para operações com avaliações")
public class AvaliacaoResponse {
    
    @Schema(description = "ID da avaliação", example = "1")
    private Long id;
    
    @Schema(description = "Nome do estudante", example = "João Silva")
    private String nomeEstudante;
    
    @Schema(description = "Nota da avaliação", example = "5")
    private Integer nota;
    
    @Schema(description = "Comentário da avaliação", example = "Excelente curso!")
    private String comentario;
    
    @Schema(description = "Se recomenda o curso", example = "true")
    private Boolean recomenda;
    
    @Schema(description = "Data da avaliação")
    private LocalDateTime dataCriacao;
    
    @Schema(description = "Classificação da nota", example = "Excelente")
    private String classificacaoNota;
    
    // Construtores
    public AvaliacaoResponse() {}
    
    public AvaliacaoResponse(Avaliacao avaliacao) {
        this.id = avaliacao.getId();
        this.nomeEstudante = avaliacao.getEstudante().getNome();
        this.nota = avaliacao.getNota();
        this.comentario = avaliacao.getComentario();
        this.recomenda = avaliacao.getRecomenda();
        this.dataCriacao = avaliacao.getDataCriacao();
        this.classificacaoNota = avaliacao.getClassificacaoNota();
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNomeEstudante() { return nomeEstudante; }
    public void setNomeEstudante(String nomeEstudante) { this.nomeEstudante = nomeEstudante; }
    
    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }
    
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    
    public Boolean getRecomenda() { return recomenda; }
    public void setRecomenda(Boolean recomenda) { this.recomenda = recomenda; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
    
    public String getClassificacaoNota() { return classificacaoNota; }
    public void setClassificacaoNota(String classificacaoNota) { this.classificacaoNota = classificacaoNota; }
}
