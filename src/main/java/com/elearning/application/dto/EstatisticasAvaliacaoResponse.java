package com.elearning.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Response para estatísticas de avaliações
 */
@Schema(description = "Estatísticas de avaliações de um curso")
public class EstatisticasAvaliacaoResponse {
    
    @Schema(description = "Total de avaliações", example = "150")
    private Integer totalAvaliacoes;
    
    @Schema(description = "Média das avaliações", example = "4.5")
    private BigDecimal mediaAvaliacoes;
    
    @Schema(description = "Avaliações com nota 5", example = "80")
    private Long nota5;
    
    @Schema(description = "Avaliações com nota 4", example = "45")
    private Long nota4;
    
    @Schema(description = "Avaliações com nota 3", example = "15")
    private Long nota3;
    
    @Schema(description = "Avaliações com nota 2", example = "7")
    private Long nota2;
    
    @Schema(description = "Avaliações com nota 1", example = "3")
    private Long nota1;
    
    @Schema(description = "Total de recomendações", example = "125")
    private Long totalRecomendacoes;
    
    // Construtores
    public EstatisticasAvaliacaoResponse() {}
    
    public EstatisticasAvaliacaoResponse(Integer totalAvaliacoes, BigDecimal mediaAvaliacoes, 
                                       Long nota5, Long nota4, Long nota3, Long nota2, Long nota1) {
        this.totalAvaliacoes = totalAvaliacoes;
        this.mediaAvaliacoes = mediaAvaliacoes;
        this.nota5 = nota5;
        this.nota4 = nota4;
        this.nota3 = nota3;
        this.nota2 = nota2;
        this.nota1 = nota1;
        this.totalRecomendacoes = nota5 + nota4; // Assumindo que notas 4 e 5 são recomendações
    }
    
    public EstatisticasAvaliacaoResponse(Integer totalAvaliacoes, BigDecimal mediaAvaliacoes, 
                                       Long nota5, Long nota4, Long nota3, Long nota2, Long nota1, Long totalRecomendacoes) {
        this.totalAvaliacoes = totalAvaliacoes;
        this.mediaAvaliacoes = mediaAvaliacoes;
        this.nota5 = nota5;
        this.nota4 = nota4;
        this.nota3 = nota3;
        this.nota2 = nota2;
        this.nota1 = nota1;
        this.totalRecomendacoes = totalRecomendacoes;
    }
    
    // Getters e Setters
    public Integer getTotalAvaliacoes() { return totalAvaliacoes; }
    public void setTotalAvaliacoes(Integer totalAvaliacoes) { this.totalAvaliacoes = totalAvaliacoes; }
    
    public BigDecimal getMediaAvaliacoes() { return mediaAvaliacoes; }
    public void setMediaAvaliacoes(BigDecimal mediaAvaliacoes) { this.mediaAvaliacoes = mediaAvaliacoes; }
    
    public Long getNota5() { return nota5; }
    public void setNota5(Long nota5) { this.nota5 = nota5; }
    
    public Long getNota4() { return nota4; }
    public void setNota4(Long nota4) { this.nota4 = nota4; }
    
    public Long getNota3() { return nota3; }
    public void setNota3(Long nota3) { this.nota3 = nota3; }
    
    public Long getNota2() { return nota2; }
    public void setNota2(Long nota2) { this.nota2 = nota2; }
    
    public Long getNota1() { return nota1; }
    public void setNota1(Long nota1) { this.nota1 = nota1; }
    
    public Long getTotalRecomendacoes() { return totalRecomendacoes; }
    public void setTotalRecomendacoes(Long totalRecomendacoes) { this.totalRecomendacoes = totalRecomendacoes; }
}
