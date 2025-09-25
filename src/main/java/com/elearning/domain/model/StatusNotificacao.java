package com.elearning.domain.model;

/**
 * Enum para status das notificações
 */
public enum StatusNotificacao {
    NAO_LIDA("Não Lida"),
    LIDA("Lida");
    
    private final String descricao;
    
    StatusNotificacao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
