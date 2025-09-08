# Tarefas API (Spring Boot + MySQL)

API RESTful para gerenciamento de tarefas, desenvolvida em **Java (Spring Boot)** com **Spring Data JPA** e **MySQL**. 
Projeto preparado para avaliação da disciplina de Desenvolvimento Web Back-end (Profa. Luciane Kanashiro, Me).

spring.jackson.date-format=yyyy-MM-dd
spring.datasource.username=tarefas
spring.jpa.show-sql=true

# Tarefas API

API RESTful para gerenciamento de tarefas.

## Tecnologias Utilizadas
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

### Criar tarefa
`POST /api/tarefas`
Body JSON:
```
{
  "nome": "Nome da tarefa",
  "dataEntrega": "2025-09-20",
  "responsavel": "Nome do responsável"
}
```

### Listar tarefas
`GET /api/tarefas`

### Obter tarefa por ID
`GET /api/tarefas/{id}`

### Atualizar tarefa
`PUT /api/tarefas/{id}`
Body JSON:
```
{
  "nome": "Novo nome",
  "dataEntrega": "2025-09-25",
  "responsavel": "Novo responsável"
}
```

### Remover tarefa
`DELETE /api/tarefas/{id}`


## Como executar no VS Code
1. Instale o MySQL e crie o banco `tarefasdb`.
2. Crie o usuário `root` sem senha e dê permissão total no banco.
3. Configure o arquivo `src/main/resources/application.properties` conforme exemplo abaixo:
  ```properties
  spring.datasource.url=jdbc:mysql://localhost:3306/tarefasdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo
  spring.datasource.username=root
  spring.datasource.password=
  spring.jpa.hibernate.ddl-auto=update
  spring.jpa.show-sql=true
  spring.jpa.properties.hibernate.format_sql=true
  server.port=8080
  ```
4. No VS Code, abra o terminal integrado (Ctrl+` ou Menu Terminal > Novo Terminal).
5. Execute o projeto com:
  ```powershell
  mvn spring-boot:run
  ```
6. Teste os endpoints usando o Postman ou outro cliente HTTP.

---
- `controller/TarefaController.java` (CRUD REST)
