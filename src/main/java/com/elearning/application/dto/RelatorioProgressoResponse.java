package com.elearning.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Response para relatório de progresso do estudante
 */
@Schema(description = "Relatório de progresso do estudante em um curso")
public class RelatorioProgressoResponse {
    
    @Schema(description = "Nome do estudante", example = "João Silva")
    private String nomeEstudante;
    
    @Schema(description = "Nome do curso", example = "Java para Iniciantes")
    private String nomeCurso;
    
    @Schema(description = "Total de aulas no curso", example = "15")
    private Integer totalAulas;
    
    @Schema(description = "Aulas iniciadas", example = "12")
    private Integer aulasIniciadas;
    
    @Schema(description = "Aulas concluídas", example = "8")
    private Integer aulasConcluidas;
    
    @Schema(description = "Percentual de conclusão", example = "53.3")
    private BigDecimal percentualConclusao;
    
    @Schema(description = "Tempo total assistido em minutos", example = "450.5")
    private BigDecimal tempoTotalAssistido;
    
    @Schema(description = "Total de questões respondidas", example = "25")
    private Integer totalQuestoes;
    
    @Schema(description = "Questões respondidas corretamente", example = "20")
    private Integer questoesCorretas;
    
    @Schema(description = "Pontos obtidos", example = "85")
    private Integer pontosObtidos;
    
    // Construtores
    public RelatorioProgressoResponse() {}
    
    public RelatorioProgressoResponse(String nomeEstudante, String nomeCurso, Integer totalAulas,
                                    Integer aulasIniciadas, Integer aulasConcluidas, BigDecimal percentualConclusao,
                                    BigDecimal tempoTotalAssistido, Integer totalQuestoes, Integer questoesCorretas,
                                    Integer pontosObtidos) {
        this.nomeEstudante = nomeEstudante;
        this.nomeCurso = nomeCurso;
        this.totalAulas = totalAulas;
        this.aulasIniciadas = aulasIniciadas;
        this.aulasConcluidas = aulasConcluidas;
        this.percentualConclusao = percentualConclusao;
        this.tempoTotalAssistido = tempoTotalAssistido;
        this.totalQuestoes = totalQuestoes;
        this.questoesCorretas = questoesCorretas;
        this.pontosObtidos = pontosObtidos;
    }
    
    // Getters e Setters
    public String getNomeEstudante() { return nomeEstudante; }
    public void setNomeEstudante(String nomeEstudante) { this.nomeEstudante = nomeEstudante; }
    
    public String getNomeCurso() { return nomeCurso; }
    public void setNomeCurso(String nomeCurso) { this.nomeCurso = nomeCurso; }
    
    public Integer getTotalAulas() { return totalAulas; }
    public void setTotalAulas(Integer totalAulas) { this.totalAulas = totalAulas; }
    
    public Integer getAulasIniciadas() { return aulasIniciadas; }
    public void setAulasIniciadas(Integer aulasIniciadas) { this.aulasIniciadas = aulasIniciadas; }
    
    public Integer getAulasConcluidas() { return aulasConcluidas; }
    public void setAulasConcluidas(Integer aulasConcluidas) { this.aulasConcluidas = aulasConcluidas; }
    
    public BigDecimal getPercentualConclusao() { return percentualConclusao; }
    public void setPercentualConclusao(BigDecimal percentualConclusao) { this.percentualConclusao = percentualConclusao; }
    
    public BigDecimal getTempoTotalAssistido() { return tempoTotalAssistido; }
    public void setTempoTotalAssistido(BigDecimal tempoTotalAssistido) { this.tempoTotalAssistido = tempoTotalAssistido; }
    
    public Integer getTotalQuestoes() { return totalQuestoes; }
    public void setTotalQuestoes(Integer totalQuestoes) { this.totalQuestoes = totalQuestoes; }
    
    public Integer getQuestoesCorretas() { return questoesCorretas; }
    public void setQuestoesCorretas(Integer questoesCorretas) { this.questoesCorretas = questoesCorretas; }
    
    public Integer getPontosObtidos() { return pontosObtidos; }
    public void setPontosObtidos(Integer pontosObtidos) { this.pontosObtidos = pontosObtidos; }
}
