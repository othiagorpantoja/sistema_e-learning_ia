package com.elearning.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuração do OpenAPI/Swagger
 * Demonstra documentação automática gerada pelo Cursor AI
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de E-learning com IA")
                        .description("""
                                Sistema completo de E-learning desenvolvido com Spring Boot e demonstração das capacidades do Cursor AI.
                                
                                ## Funcionalidades Principais:
                                - ✅ CRUD completo de cursos, aulas e estudantes
                                - ✅ Sistema de avaliações com regras complexas
                                - ✅ Relatórios de progresso automáticos
                                - ✅ Notificações em tempo real via WebSocket
                                - ✅ Geração automática de DTOs e mappers
                                - ✅ Validações automáticas e tratamento de erros
                                - ✅ Documentação automática com Swagger
                                
                                ## Tecnologias Utilizadas:
                                - Spring Boot 3.2.0
                                - Spring Data JPA
                                - MapStruct para mappers automáticos
                                - WebSocket para notificações em tempo real
                                - OpenAPI/Swagger para documentação
                                - H2 Database (desenvolvimento)
                                - PostgreSQL (produção)
                                
                                ## Demonstração das Capacidades do Cursor AI:
                                - Geração automática de entidades JPA complexas
                                - Criação de DTOs e mappers com MapStruct
                                - Implementação de controllers REST com validações
                                - Desenvolvimento de serviços com regras de negócio complexas
                                - Configuração automática de WebSocket e documentação
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Cursor AI Demo")
                                .email("demo@cursor.ai")
                                .url("https://cursor.ai"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080/api")
                                .description("Servidor de Desenvolvimento"),
                        new Server()
                                .url("https://api.elearning-demo.com")
                                .description("Servidor de Produção")
                ));
    }
}
