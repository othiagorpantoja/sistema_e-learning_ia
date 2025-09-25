package com.elearning.domain.model;

/**
 * Enum para status das inscrições
 */
public enum StatusInscricao {
    ATIVA("Ativa"),
    CONCLUIDA("Concluída"),
    CANCELADA("Cancelada"),
    SUSPENSA("Suspensa");
    
    private final String descricao;
    
    StatusInscricao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
