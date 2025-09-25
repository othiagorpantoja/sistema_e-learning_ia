package com.elearning.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Entidade RespostaQuestao - Respostas dos estudantes às questões
 */
@Entity
@Table(name = "respostas_questoes")
public class RespostaQuestao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Estudante é obrigatório")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudante_id", nullable = false)
    private Estudante estudante;
    
    @NotNull(message = "Questão é obrigatória")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "questao_id", nullable = false)
    private Questao questao;
    
    @Column(name = "resposta_texto", length = 1000)
    private String respostaTexto;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "alternativa_id")
    private Alternativa alternativaEscolhida;
    
    @Column(name = "correta")
    private Boolean correta;
    
    @Column(name = "pontos_obtidos")
    private Integer pontosObtidos = 0;
    
    @CreationTimestamp
    @Column(name = "data_resposta", nullable = false, updatable = false)
    private LocalDateTime dataResposta;
    
    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;
    
    // Construtores
    public RespostaQuestao() {}
    
    public RespostaQuestao(Estudante estudante, Questao questao) {
        this.estudante = estudante;
        this.questao = questao;
        this.pontosObtidos = 0;
    }
    
    // Métodos de negócio
    public void responderComAlternativa(Alternativa alternativa) {
        this.alternativaEscolhida = alternativa;
        this.respostaTexto = null;
        this.verificarResposta();
    }
    
    public void responderComTexto(String respostaTexto) {
        this.respostaTexto = respostaTexto;
        this.alternativaEscolhida = null;
        // Para questões dissertativas, a correção é manual
        this.correta = null;
        this.pontosObtidos = 0;
    }
    
    private void verificarResposta() {
        if (this.alternativaEscolhida != null) {
            this.correta = this.alternativaEscolhida.isCorreta();
            this.pontosObtidos = this.correta ? this.questao.getPontos() : 0;
        }
    }
    
    public void corrigirRespostaDissertativa(Boolean correta, Integer pontos) {
        if (this.questao.isDissertativa()) {
            this.correta = correta;
            this.pontosObtidos = pontos != null ? pontos : 0;
        }
    }
    
    public boolean isCorreta() {
        return Boolean.TRUE.equals(this.correta);
    }
    
    public boolean isIncorreta() {
        return Boolean.FALSE.equals(this.correta);
    }
    
    public boolean isPendenteCorrecao() {
        return this.correta == null;
    }
    
    public boolean isRespostaAlternativa() {
        return this.alternativaEscolhida != null;
    }
    
    public boolean isRespostaTexto() {
        return this.respostaTexto != null && !this.respostaTexto.trim().isEmpty();
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Estudante getEstudante() { return estudante; }
    public void setEstudante(Estudante estudante) { this.estudante = estudante; }
    
    public Questao getQuestao() { return questao; }
    public void setQuestao(Questao questao) { this.questao = questao; }
    
    public String getRespostaTexto() { return respostaTexto; }
    public void setRespostaTexto(String respostaTexto) { this.respostaTexto = respostaTexto; }
    
    public Alternativa getAlternativaEscolhida() { return alternativaEscolhida; }
    public void setAlternativaEscolhida(Alternativa alternativaEscolhida) { this.alternativaEscolhida = alternativaEscolhida; }
    
    public Boolean getCorreta() { return correta; }
    public void setCorreta(Boolean correta) { this.correta = correta; }
    
    public Integer getPontosObtidos() { return pontosObtidos; }
    public void setPontosObtidos(Integer pontosObtidos) { this.pontosObtidos = pontosObtidos; }
    
    public LocalDateTime getDataResposta() { return dataResposta; }
    public void setDataResposta(LocalDateTime dataResposta) { this.dataResposta = dataResposta; }
    
    public LocalDateTime getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDateTime dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
