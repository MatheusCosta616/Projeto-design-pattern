# Projeto DIO Pattern - Gerenciador de Tarefas

Este projeto é uma API REST para gerenciamento de tarefas, desenvolvida como parte do bootcamp DIO utilizando Java, Spring Boot e MySQL.

## Estrutura do Projeto

- **Java 17+**
- **Spring Boot**
- **Maven**
- **MySQL (via Docker)**
- **Validação com Jakarta Validation**
- **Testes unitários**

## Como rodar o projeto

### 1. Subir o banco de dados MySQL com Docker

Execute o comando abaixo para criar e iniciar um container MySQL local:

```bash
docker run --name dio-pattern-projeto -e MYSQL_ROOT_PASSWORD=123 -e MYSQL_DATABASE=dio -p 3306:3306 -d mysql:8.0
```

- Usuário: `root`
- Senha: `123`
- Banco: `dio`
- Porta: `3306`

### 2. Configurar o projeto

No arquivo `src/main/resources/application.properties`, certifique-se de que as configurações de conexão estão corretas:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/dio
spring.datasource.username=root
spring.datasource.password=123
spring.jpa.hibernate.ddl-auto=update
```

### 3. Rodar a aplicação

No terminal, execute:

```bash
mvn spring-boot:run
```

Ou rode diretamente pela sua IDE (IntelliJ IDEA).

### 4. Testar a API

A API estará disponível em:  
`http://localhost:8080/task-manager/v1/tasks`

#### Exemplos de endpoints

- `POST /task-manager/v1/tasks` - Criar tarefa
- `GET /task-manager/v1/tasks` - Listar todas as tarefas
- `GET /task-manager/v1/tasks/{id}` - Buscar tarefa por ID
- `PUT /task-manager/v1/tasks/{id}` - Atualizar tarefa
- `DELETE /task-manager/v1/tasks/{id}` - Remover tarefa

## Testes

Para rodar os testes:

```bash
mvn test
```

## Autor

Projeto desenvolvido por **Matheus José de Lima Costa** para o bootcamp DIO.

- [GitHub](https://github.com/MatheusCosta616)
- [LinkedIn](https://www.linkedin.com/in/matheus-costa-b7a46425b)
- [Perfil DIO](https://web.dio.me/users/matheus_costa40023?tab=achievements)

---

Se precisar de mais detalhes ou exemplos de requisições, consulte os arquivos do projeto.