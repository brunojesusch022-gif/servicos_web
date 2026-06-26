# 📚 API de Alunos e Turmas - Spring Boot

API REST para gerenciamento de alunos e turmas em um sistema escolar, desenvolvida com Spring Boot.

---

## 🚀 Tecnologias

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Maven
- Banco de dados (H2 / MySQL)
- Insomnia / Postman

---

## 🏗️ Arquitetura

O projeto segue arquitetura em camadas (MVC):
src/main/java/api_alunos
│
├── controller → Endpoints REST
├── service → Regras de negócio
├── repository → Acesso ao banco (JPA)
├── model → Entidades
├── dto → Transferência de dados
└── exception → Tratamento de erros


---

## 🔗 Endpoints

### 📘 Alunos

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | /api/alunos | Lista alunos |
| GET | /api/alunos/{id} | Busca aluno |
| POST | /api/alunos | Cria aluno |
| PUT | /api/alunos/{id} | Atualiza aluno |
| DELETE | /api/alunos/{id} | Remove aluno |

---

### 🏫 Turmas

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | /api/turmas | Lista turmas |
| POST | /api/turmas | Cria turma |

---

## 📥 Exemplo de uso

### ➕ Criar turma

```http
POST /api/turmas

{
  "nome": "3A",
  "periodo": "Manhã"
}

➕ Criar aluno
POST /api/alunos

{
  "nome": "João",
  "email": "joao@email.com",
  "matricula": "2026001",
  "idade": 20,
  "ativo": true,
  "turmaId": 1
}

📄 Resposta
{
  "id": 1,
  "nome": "João",
  "email": "joao@email.com",
  "matricula": "2026001",
  "idade": 20,
  "ativo": true,
  "turma": {
    "id": 1,
    "nome": "3A",
    "periodo": "Manhã"
  }
}

⚠️ Erros

{
  "status": 404,
  "erro": "Turma não encontrada: 99"
}

▶️ Como executar
✔ Pré-requisitos
Java 17+
Maven (ou Maven Wrapper)
▶️ Rodando o projeto
# Windows
mvnw.cmd spring-boot:run

http://localhost:8080


📌 Observações
API segue padrão REST
Arquitetura em camadas (Controller / Service / Repository)
Relacionamento: Aluno → Turma (ManyToOne)
DTO para criação de alunos
Tratamento de erros com JSON estruturado
