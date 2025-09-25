package com.elearning.domain.model;

/**
 * Enum para status das questões
 */
public enum StatusQuestao {
    ATIVA("Ativa"),
    INATIVA("Inativa"),
    EM_REVISAO("Em Revisão");
    
    private final String descricao;
    
    StatusQuestao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
