# Explorando Padrões de Projeto na Prática com Java e Spring Boot

Projeto desenvolvido para o desafio de padrões de projeto com Java.  
A aplicação é uma API REST simples para cadastro de clientes com endereço por CEP.

## Objetivo

Consolidar os conhecimentos sobre Design Patterns aplicando os padrões:

- Singleton
- Strategy/Repository
- Facade

## Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Banco de dados H2
- Maven

## Padrões de Projeto Aplicados

### Singleton

No Spring, os beans gerenciados pelo container são Singleton por padrão.

Exemplos no projeto:

```java
@Service
public class ClienteServiceImpl implements ClienteService {
}
```

```java
@RestController
public class ClienteController {
}
```

O Spring cria uma única instância desses componentes e reutiliza durante a aplicação.

---

### Strategy/Repository

O padrão Strategy aparece através da utilização de interfaces para definir comportamentos.

No projeto, a interface `ClienteService` define as operações disponíveis:

```java
public interface ClienteService {
    List<Cliente> listarTodos();
    Cliente buscarPorId(Long id);
    Cliente salvar(ClienteRequest request);
    Cliente atualizar(Long id, ClienteRequest request);
    void deletar(Long id);
}
```

Além disso, o Spring Data JPA usa o padrão Repository para abstrair o acesso ao banco de dados:

```java
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
```

---

### Facade

O padrão Facade é aplicado na classe `ClienteServiceImpl`.

Ela simplifica o acesso às operações da aplicação, escondendo a complexidade de:

- buscar endereço pelo CEP;
- verificar se o endereço já existe;
- salvar cliente;
- atualizar cliente;
- deletar cliente.

O controller chama apenas o service, sem precisar conhecer todos os detalhes internos.

## Endpoints da API

### Listar clientes

```http
GET /clientes
```

### Buscar cliente por ID

```http
GET /clientes/{id}
```

### Cadastrar cliente

```http
POST /clientes
```

Exemplo de JSON:

```json
{
  "nome": "Andrews Gabriel",
  "email": "andrews@email.com",
  "cep": "17000000"
}
```

### Atualizar cliente

```http
PUT /clientes/{id}
```

### Deletar cliente

```http
DELETE /clientes/{id}
```

## Como executar o projeto

1. Clone o repositório:

```bash
git clone <url-do-repositorio>
```

2. Acesse a pasta do projeto:

```bash
cd design-patterns-spring-clientes
```

3. Execute o projeto:

```bash
mvn spring-boot:run
```

4. Acesse a API em:

```text
http://localhost:8080/clientes
```

## Banco H2

O console do banco H2 pode ser acessado em:

```text
http://localhost:8080/h2-console
```

Dados de conexão:

```text
JDBC URL: jdbc:h2:mem:clientesdb
User: sa
Password: deixe em branco
```

## Conclusão

Este projeto demonstra de forma simples e prática como aplicar padrões de projeto usando Java e Spring Boot.  
Foram utilizados os padrões Singleton, Strategy/Repository e Facade, seguindo a proposta do desafio.
