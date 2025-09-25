# Exemplos de Uso da API

## 🚀 Como testar a API

### 1. Criar um Curso

```bash
curl -X POST "http://localhost:8080/api/cursos" \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Java para Iniciantes",
    "descricao": "Aprenda Java do zero ao avançado com exemplos práticos",
    "preco": 99.90,
    "nivel": "INICIANTE",
    "cargaHoraria": 40,
    "tags": "java,programação,iniciante"
  }'
```

**Resposta:**
```json
{
  "id": 1,
  "nome": "Java para Iniciantes",
  "descricao": "Aprenda Java do zero ao avançado com exemplos práticos",
  "preco": 99.90,
  "status": "ATIVO",
  "nivel": "INICIANTE",
  "cargaHoraria": 40,
  "tags": "java,programação,iniciante",
  "dataCriacao": "2024-01-15T10:30:00",
  "totalAulas": 0,
  "duracaoTotal": 0,
  "mediaAvaliacoes": 0,
  "totalAvaliacoes": 0,
  "totalInscritos": 0,
  "gratuito": false
}
```

### 2. Listar Cursos

```bash
curl -X GET "http://localhost:8080/api/cursos"
```

### 3. Buscar Curso por ID

```bash
curl -X GET "http://localhost:8080/api/cursos/1"
```

### 4. Criar uma Aula

```bash
curl -X POST "http://localhost:8080/api/aulas" \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Introdução ao Java",
    "descricao": "Conceitos básicos de Java e configuração do ambiente",
    "duracao": 45.5,
    "urlVideo": "https://example.com/video1.mp4",
    "urlMaterial": "https://example.com/material1.pdf",
    "tipo": "VIDEO",
    "cursoId": 1,
    "gratuita": true
  }'
```

### 5. Criar uma Questão

```bash
curl -X POST "http://localhost:8080/api/questoes" \
  -H "Content-Type: application/json" \
  -d '{
    "enunciado": "Qual é a principal característica do Java?",
    "aulaId": 1,
    "tipo": "MULTIPLA_ESCOLHA",
    "pontos": 2
  }'
```

### 6. Criar Alternativas para a Questão

```bash
# Alternativa 1 (Correta)
curl -X POST "http://localhost:8080/api/questoes/1/alternativas" \
  -H "Content-Type: application/json" \
  -d '{
    "texto": "Orientação a objetos",
    "correta": true,
    "ordem": 1
  }'

# Alternativa 2
curl -X POST "http://localhost:8080/api/questoes/1/alternativas" \
  -H "Content-Type: application/json" \
  -d '{
    "texto": "Compilação interpretada",
    "correta": false,
    "ordem": 2
  }'

# Alternativa 3
curl -X POST "http://localhost:8080/api/questoes/1/alternativas" \
  -H "Content-Type: application/json" \
  -d '{
    "texto": "Tipagem dinâmica",
    "correta": false,
    "ordem": 3
  }'
```

### 7. Criar uma Avaliação

```bash
curl -X POST "http://localhost:8080/api/avaliacoes" \
  -H "Content-Type: application/json" \
  -d '{
    "estudanteId": 1,
    "cursoId": 1,
    "nota": 5,
    "comentario": "Excelente curso! Muito didático e bem estruturado.",
    "recomenda": true
  }'
```

### 8. Obter Estatísticas de um Curso

```bash
curl -X GET "http://localhost:8080/api/avaliacoes/curso/1/estatisticas"
```

**Resposta:**
```json
{
  "totalAvaliacoes": 25,
  "mediaAvaliacoes": 4.6,
  "nota5": 15,
  "nota4": 8,
  "nota3": 2,
  "nota2": 0,
  "nota1": 0,
  "totalRecomendacoes": 23
}
```

### 9. Gerar Relatório de Progresso

```bash
curl -X GET "http://localhost:8080/api/avaliacoes/relatorios/progresso?estudanteId=1&cursoId=1"
```

**Resposta:**
```json
{
  "nomeEstudante": "João Silva",
  "nomeCurso": "Java para Iniciantes",
  "totalAulas": 15,
  "aulasIniciadas": 12,
  "aulasConcluidas": 8,
  "percentualConclusao": 53.3,
  "tempoTotalAssistido": 450.5,
  "totalQuestoes": 25,
  "questoesCorretas": 20,
  "pontosObtidos": 85
}
```

### 10. Gerar Relatório Geral

```bash
curl -X GET "http://localhost:8080/api/avaliacoes/relatorios/geral"
```

**Resposta:**
```json
{
  "totalCursos": 150,
  "cursosAtivos": 145,
  "cursosGratuitos": 50,
  "totalEstudantes": 2500,
  "estudantesAtivos": 2200,
  "totalAvaliacoes": 1250,
  "mediaGeralAvaliacoes": 4.3,
  "cursosPopulares": [
    "Java para Iniciantes",
    "Python Avançado",
    "React Completo",
    "Node.js do Zero",
    "Spring Boot Master"
  ]
}
```

## 🔍 Filtros e Buscas

### Buscar Cursos por Nome
```bash
curl -X GET "http://localhost:8080/api/cursos?nome=Java"
```

### Buscar Cursos por Nível
```bash
curl -X GET "http://localhost:8080/api/cursos?nivel=INICIANTE"
```

### Buscar Cursos por Status
```bash
curl -X GET "http://localhost:8080/api/cursos?status=ATIVO"
```

### Buscar Cursos por Termo
```bash
curl -X GET "http://localhost:8080/api/cursos/buscar?termo=programação"
```

### Listar Cursos Populares
```bash
curl -X GET "http://localhost:8080/api/cursos/populares?limite=10"
```

### Listar Cursos Gratuitos
```bash
curl -X GET "http://localhost:8080/api/cursos/gratuitos"
```

## 📱 Notificações WebSocket

### Conectar ao WebSocket
```javascript
// JavaScript - Conectar ao WebSocket
const socket = new SockJS('/api/ws');
const stompClient = Stomp.over(socket);

stompClient.connect({}, function(frame) {
    console.log('Conectado: ' + frame);
    
    // Subscrever às notificações de um estudante específico
    stompClient.subscribe('/topic/notifications/1', function(message) {
        const notificacao = JSON.parse(message.body);
        console.log('Nova notificação:', notificacao);
        
        // Exibir notificação na interface
        showNotification(notificacao);
    });
});
```

### Listar Notificações
```bash
curl -X GET "http://localhost:8080/api/notificacoes/estudante/1"
```

### Marcar Notificação como Lida
```bash
curl -X PUT "http://localhost:8080/api/notificacoes/1/marcar-lida"
```

### Contar Notificações Não Lidas
```bash
curl -X GET "http://localhost:8080/api/notificacoes/estudante/1/nao-lidas"
```

## 🧪 Testando com Postman

### Collection do Postman
Importe a collection do Postman disponível em `postman/Sistema_E-learning_API.json`

### Variáveis de Ambiente
Configure as seguintes variáveis no Postman:
- `base_url`: `http://localhost:8080/api`
- `curso_id`: `1`
- `aula_id`: `1`
- `estudante_id`: `1`

## 📊 Swagger UI

Acesse a documentação interativa em:
**http://localhost:8080/api/swagger-ui.html**

### Funcionalidades do Swagger:
- ✅ Teste direto dos endpoints
- ✅ Documentação automática
- ✅ Esquemas de request/response
- ✅ Validações em tempo real
- ✅ Autenticação (quando implementada)

## 🐛 Tratamento de Erros

### Erro de Validação (400)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Dados inválidos",
  "path": "/api/cursos",
  "details": [
    {
      "field": "nome",
      "message": "Nome do curso é obrigatório"
    }
  ]
}
```

### Recurso Não Encontrado (404)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Curso não encontrado com ID: 999",
  "path": "/api/cursos/999"
}
```

### Erro de Negócio (409)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 409,
  "error": "Conflict",
  "message": "Já existe um curso com este nome",
  "path": "/api/cursos"
}
```

## 🚀 Scripts de Teste

### Script Bash para Teste Completo
```bash
#!/bin/bash

BASE_URL="http://localhost:8080/api"

echo "🚀 Testando Sistema de E-learning API..."

# 1. Criar curso
echo "📚 Criando curso..."
CURSO_RESPONSE=$(curl -s -X POST "$BASE_URL/cursos" \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Teste Curso",
    "descricao": "Curso de teste",
    "preco": 50.00,
    "nivel": "INICIANTE"
  }')

CURSO_ID=$(echo $CURSO_RESPONSE | jq -r '.id')
echo "✅ Curso criado com ID: $CURSO_ID"

# 2. Listar cursos
echo "📋 Listando cursos..."
curl -s -X GET "$BASE_URL/cursos" | jq '.content[0].nome'

# 3. Criar aula
echo "🎓 Criando aula..."
AULA_RESPONSE=$(curl -s -X POST "$BASE_URL/aulas" \
  -H "Content-Type: application/json" \
  -d "{
    \"titulo\": \"Aula de Teste\",
    \"descricao\": \"Primeira aula do curso\",
    \"duracao\": 30.0,
    \"cursoId\": $CURSO_ID
  }")

AULA_ID=$(echo $AULA_RESPONSE | jq -r '.id')
echo "✅ Aula criada com ID: $AULA_ID"

# 4. Obter estatísticas
echo "📊 Obtendo estatísticas..."
curl -s -X GET "$BASE_URL/avaliacoes/curso/$CURSO_ID/estatisticas" | jq

echo "🎉 Teste concluído com sucesso!"
```

Execute o script:
```bash
chmod +x test_api.sh
./test_api.sh
```

## 📈 Monitoramento

### Health Check
```bash
curl -X GET "http://localhost:8080/api/actuator/health"
```

### Métricas
```bash
curl -X GET "http://localhost:8080/api/actuator/metrics"
```

### Info da Aplicação
```bash
curl -X GET "http://localhost:8080/api/actuator/info"
```

---

**💡 Dica**: Use o Swagger UI para explorar todos os endpoints disponíveis e testar a API de forma interativa!
