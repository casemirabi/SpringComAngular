# 📦 API - Sistema de Cadastro de Clientes

API REST desenvolvida com Spring Boot para gerenciamento de clientes, permitindo operações completas de CRUD (Create, Read, Update, Delete).

---

## 🚀 Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

---

## 🧱 Arquitetura da Aplicação

A aplicação segue uma arquitetura baseada no padrão **MVC com camada de Service**, promovendo separação de responsabilidades e escalabilidade:

Controller → Service → Repository → Entity

### 🔹 Camadas

- **Controller**
  - Responsável por expor os endpoints REST
  - Recebe e retorna dados via HTTP

- **Service**
  - Contém as regras de negócio
  - Realiza validações e orquestra o fluxo da aplicação

- **Repository**
  - Interface com o banco de dados
  - Utiliza Spring Data JPA

- **Entity**
  - Representa a tabela no banco de dados

---

## 📌 Endpoints da API

| Método | Endpoint        | Descrição                  |
|--------|----------------|--------------------------|
| GET    | `/`            | Lista todos os clientes   |
| POST   | `/`            | Cadastra um cliente      |
| PUT    | `/`            | Atualiza um cliente      |
| DELETE | `/{codigo}`    | Remove um cliente        |

---

## 🧪 Exemplos de Uso

### 🔸 Criar Cliente

POST /

```json
{
  "nome": "Maria",
  "idade": 25,
  "cidade": "São Paulo"
}
```

### 🔸 Resposta esperada

```json
{
  "codigo": 1,
  "nome": "Maria",
  "idade": 25,
  "cidade": "São Paulo"
}
```

---

## 🗄️ Modelo de Dados

Tabela: `clientes`

| Campo  | Tipo   | Descrição                  |
|--------|--------|---------------------------|
| codigo | Long   | ID (auto incremento)      |
| nome   | String | Nome do cliente           |
| idade  | int    | Idade do cliente          |
| cidade | String | Cidade do cliente         |

---

## ⚙️ Configuração do Banco de Dados

Arquivo: `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clientes_db
spring.datasource.username=root
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Como Executar

### Pré-requisitos

- Java 17+
- Maven
- MySQL

### Passos

```bash
# Clonar o projeto
git clone <url-do-repositorio>

# Acessar pasta
cd backend

# Executar aplicação
mvn spring-boot:run
```

A API estará disponível em:

http://localhost:8080

---

## 📌 Validações Implementadas

- Nome obrigatório
- Nome com tamanho mínimo
- Idade mínima (>= 18)
- Cidade obrigatória
- Não permite clientes duplicados (por nome)

---

## 🧠 Decisões de Projeto

- Uso de **Service Layer** para centralizar regras de negócio
- Injeção de dependência via construtor
- Uso de **Spring Data JPA** para reduzir boilerplate
- Estrutura simples e didática para fins educacionais

---

## 🔮 Melhorias Futuras

- Implementar validação com `@Valid`
- Criar DTOs para entrada/saída
- Tratamento global de exceções
- Documentação com Swagger
- Autenticação (Spring Security)

---

## 📄 Licença

Projeto desenvolvido para fins educacionais e prática de arquitetura backend.
