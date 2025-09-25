package com.elearning.domain.model;

/**
 * Enum para tipos de notificações
 */
public enum TipoNotificacao {
    INFO("Informação"),
    SUCESSO("Sucesso"),
    AVISO("Aviso"),
    ERRO("Erro");
    
    private final String descricao;
    
    TipoNotificacao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
