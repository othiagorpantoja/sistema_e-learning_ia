package com.elearning.domain.model;

/**
 * Enum para tipos de questões
 */
public enum TipoQuestao {
    MULTIPLA_ESCOLHA("Múltipla Escolha"),
    VERDADEIRO_FALSO("Verdadeiro/Falso"),
    DISSERTATIVA("Dissertativa"),
    NUMERICA("Numérica");
    
    private final String descricao;
    
    TipoQuestao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
