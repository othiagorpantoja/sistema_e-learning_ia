# 🚀 Como Executar o Sistema de E-learning

## 📋 Pré-requisitos

- **Java 17+** (recomendado: OpenJDK 17)
- **Maven 3.6+**
- **IDE** (IntelliJ IDEA, VS Code, Eclipse)
- **Git** (para clonar o repositório)

## 🔧 Configuração do Ambiente

### 1. Verificar Java
```bash
java -version
# Deve mostrar Java 17 ou superior
```

### 2. Verificar Maven
```bash
mvn -version
# Deve mostrar Maven 3.6 ou superior
```

## 🏃‍♂️ Executando o Projeto

### Opção 1: Via Maven (Recomendado)
```bash
# Navegar para o diretório do projeto
cd sistema_e-learning_ia

# Executar a aplicação
mvn spring-boot:run
```

### Opção 2: Via IDE
1. Abra o projeto na sua IDE
2. Localize a classe `SistemaElearningIaApplication.java`
3. Execute como aplicação Java

### Opção 3: Compilar e Executar
```bash
# Compilar o projeto
mvn clean compile

# Executar o JAR
mvn spring-boot:run
```

## 🌐 Acessando a Aplicação

Após a execução, a aplicação estará disponível em:

- **API Base**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **H2 Console**: http://localhost:8080/api/h2-console
- **Actuator Health**: http://localhost:8080/api/actuator/health

## 🗄️ Banco de Dados H2

### Acessar o Console H2
1. Acesse: http://localhost:8080/api/h2-console
2. **JDBC URL**: `jdbc:h2:mem:elearning`
3. **Username**: `sa`
4. **Password**: (deixe vazio)
5. Clique em "Connect"

### Tabelas Disponíveis
- `CURSOS` - Cursos do sistema
- `AULAS` - Aulas dos cursos
- `ESTUDANTES` - Estudantes cadastrados
- `AVALIACOES` - Avaliações dos cursos
- `NOTIFICACOES` - Notificações do sistema
- `QUESTOES` - Questões das aulas
- `ALTERNATIVAS` - Alternativas das questões

## 📖 Testando a API

### 1. Via Swagger UI (Recomendado)
1. Acesse: http://localhost:8080/api/swagger-ui.html
2. Explore os endpoints disponíveis
3. Teste diretamente na interface

### 2. Via cURL
```bash
# Criar um curso
curl -X POST "http://localhost:8080/api/cursos" \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Java para Iniciantes",
    "descricao": "Aprenda Java do zero",
    "preco": 99.90,
    "nivel": "INICIANTE"
  }'

# Listar cursos
curl -X GET "http://localhost:8080/api/cursos"
```

### 3. Via Postman
Importe a collection disponível em `postman/Sistema_E-learning_API.json`

## 🧪 Executando Testes

### Todos os Testes
```bash
mvn test
```

### Testes Específicos
```bash
# Testes de serviço
mvn test -Dtest=CursoServiceTest

# Testes de controller
mvn test -Dtest=CursoControllerTest

# Testes de integração
mvn test -Dtest=*IntegrationTest
```

### Cobertura de Testes
```bash
mvn test jacoco:report
# Relatório disponível em: target/site/jacoco/index.html
```

## 🔍 Verificando a Aplicação

### Health Check
```bash
curl http://localhost:8080/api/actuator/health
```

### Métricas
```bash
curl http://localhost:8080/api/actuator/metrics
```

### Info da Aplicação
```bash
curl http://localhost:8080/api/actuator/info
```

## 🐛 Solução de Problemas

### Erro: Porta 8080 em uso
```bash
# Verificar processos na porta 8080
netstat -ano | findstr :8080

# Matar processo (Windows)
taskkill /PID <PID> /F

# Ou alterar a porta no application.yml
server:
  port: 8081
```

### Erro: Java não encontrado
```bash
# Verificar JAVA_HOME
echo $JAVA_HOME

# Definir JAVA_HOME (Windows)
set JAVA_HOME=C:\Program Files\Java\jdk-17

# Definir JAVA_HOME (Linux/Mac)
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
```

### Erro: Maven não encontrado
```bash
# Verificar PATH
echo $PATH

# Adicionar Maven ao PATH
export PATH=$PATH:/opt/maven/bin
```

## 📊 Logs da Aplicação

### Visualizar Logs
```bash
# Logs em tempo real
tail -f logs/application.log

# Ou via Maven
mvn spring-boot:run | tee application.log
```

### Níveis de Log
Configure no `application.yml`:
```yaml
logging:
  level:
    com.elearning: DEBUG
    org.springframework.security: DEBUG
    org.hibernate.SQL: DEBUG
```

## 🚀 Deploy em Produção

### 1. Compilar para Produção
```bash
mvn clean package -Pprod
```

### 2. Executar JAR
```bash
java -jar target/sistema-elearning-ia-0.0.1-SNAPSHOT.jar
```

### 3. Configurar Banco PostgreSQL
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/elearning
    username: elearning_user
    password: elearning_pass
  jpa:
    hibernate:
      ddl-auto: validate
```

## 🔧 Configurações Avançadas

### Variáveis de Ambiente
```bash
export SPRING_PROFILES_ACTIVE=prod
export SERVER_PORT=8080
export DATABASE_URL=jdbc:postgresql://localhost:5432/elearning
```

### JVM Options
```bash
java -Xms512m -Xmx1024m -jar target/sistema-elearning-ia-0.0.1-SNAPSHOT.jar
```

## 📱 Testando WebSocket

### JavaScript (Browser)
```javascript
// Conectar ao WebSocket
const socket = new SockJS('/api/ws');
const stompClient = Stomp.over(socket);

stompClient.connect({}, function(frame) {
    console.log('Conectado: ' + frame);
    
    // Subscrever às notificações
    stompClient.subscribe('/topic/notifications/1', function(message) {
        console.log('Notificação:', JSON.parse(message.body));
    });
});
```

## 🎯 Próximos Passos

1. **Teste a API** usando Swagger UI
2. **Explore os endpoints** disponíveis
3. **Crie dados de exemplo** via API
4. **Teste as notificações** WebSocket
5. **Execute os testes** unitários
6. **Explore o código** gerado pelo Cursor AI

## 📞 Suporte

Se encontrar problemas:

1. Verifique os logs da aplicação
2. Confirme que todas as dependências estão instaladas
3. Verifique se a porta 8080 está livre
4. Consulte a documentação da API no Swagger UI

---

**🎉 Parabéns! Seu sistema de E-learning está rodando!**

*Este projeto demonstra as incríveis capacidades do Cursor AI para desenvolvimento Java/Spring Boot.*
