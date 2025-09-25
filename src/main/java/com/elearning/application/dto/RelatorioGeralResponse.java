package com.elearning.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

/**
 * Response para relatório geral do sistema
 */
@Schema(description = "Relatório geral do sistema de e-learning")
public class RelatorioGeralResponse {
    
    @Schema(description = "Total de cursos", example = "150")
    private Long totalCursos;
    
    @Schema(description = "Cursos ativos", example = "145")
    private Long cursosAtivos;
    
    @Schema(description = "Cursos gratuitos", example = "50")
    private Long cursosGratuitos;
    
    @Schema(description = "Total de estudantes", example = "2500")
    private Long totalEstudantes;
    
    @Schema(description = "Estudantes ativos", example = "2200")
    private Long estudantesAtivos;
    
    @Schema(description = "Total de avaliações", example = "1250")
    private Long totalAvaliacoes;
    
    @Schema(description = "Média geral de avaliações", example = "4.3")
    private BigDecimal mediaGeralAvaliacoes;
    
    @Schema(description = "Lista dos cursos mais populares")
    private List<String> cursosPopulares;
    
    // Construtores
    public RelatorioGeralResponse() {}
    
    public RelatorioGeralResponse(Long totalCursos, Long cursosAtivos, Long cursosGratuitos,
                                Long totalEstudantes, Long estudantesAtivos,
                                Long totalAvaliacoes, BigDecimal mediaGeralAvaliacoes,
                                List<String> cursosPopulares) {
        this.totalCursos = totalCursos;
        this.cursosAtivos = cursosAtivos;
        this.cursosGratuitos = cursosGratuitos;
        this.totalEstudantes = totalEstudantes;
        this.estudantesAtivos = estudantesAtivos;
        this.totalAvaliacoes = totalAvaliacoes;
        this.mediaGeralAvaliacoes = mediaGeralAvaliacoes;
        this.cursosPopulares = cursosPopulares;
    }
    
    // Getters e Setters
    public Long getTotalCursos() { return totalCursos; }
    public void setTotalCursos(Long totalCursos) { this.totalCursos = totalCursos; }
    
    public Long getCursosAtivos() { return cursosAtivos; }
    public void setCursosAtivos(Long cursosAtivos) { this.cursosAtivos = cursosAtivos; }
    
    public Long getCursosGratuitos() { return cursosGratuitos; }
    public void setCursosGratuitos(Long cursosGratuitos) { this.cursosGratuitos = cursosGratuitos; }
    
    public Long getTotalEstudantes() { return totalEstudantes; }
    public void setTotalEstudantes(Long totalEstudantes) { this.totalEstudantes = totalEstudantes; }
    
    public Long getEstudantesAtivos() { return estudantesAtivos; }
    public void setEstudantesAtivos(Long estudantesAtivos) { this.estudantesAtivos = estudantesAtivos; }
    
    public Long getTotalAvaliacoes() { return totalAvaliacoes; }
    public void setTotalAvaliacoes(Long totalAvaliacoes) { this.totalAvaliacoes = totalAvaliacoes; }
    
    public BigDecimal getMediaGeralAvaliacoes() { return mediaGeralAvaliacoes; }
    public void setMediaGeralAvaliacoes(BigDecimal mediaGeralAvaliacoes) { this.mediaGeralAvaliacoes = mediaGeralAvaliacoes; }
    
    public List<String> getCursosPopulares() { return cursosPopulares; }
    public void setCursosPopulares(List<String> cursosPopulares) { this.cursosPopulares = cursosPopulares; }
}
