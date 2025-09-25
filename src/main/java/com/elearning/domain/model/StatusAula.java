package com.elearning.domain.model;

/**
 * Enum para status das aulas
 */
public enum StatusAula {
    ATIVA("Ativa"),
    INATIVA("Inativa"),
    EM_REVISAO("Em Revisão"),
    CONCLUIDA("Concluída");
    
    private final String descricao;
    
    StatusAula(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
