# 🧩 Task Board - Gerenciador de Boards e Cards

Este projeto foi desenvolvido com base nas aulas do módulo de banco de dados da Digital Innovation One (DIO). O foco é colocar em prática conceitos importantes utilizando o banco MySQL, como interação direta com o banco de dados via JDBC, automação da criação da estrutura do banco com Liquibase, manipulação de dados com SQL, e boas práticas de organização em camadas.

## 📚 Tecnologias utilizadas

- Java 17
- MySQL
- Liquibase
- Maven
- Lombok
- JUnit 5
> ⚠️ **Atenção:** Esta versão **não utiliza Docker** para automatizar a criação do banco de dados. Portanto, você deve criar o banco de dados manualmente no seu MySQL antes de rodar a aplicação (veja instruções abaixo).

---

## ⚙️ Funcionalidades

- Criar boards com colunas personalizadas
- Criar cards associados a colunas
- Mover cards entre colunas
- Bloquear e desbloquear cards com justificativas
- Cancelar cards
- Visualizar boards, colunas e detalhes dos cards
- Persistência em banco de dados usando **MySQL**
- Versionamento de schema com **Liquibase**

---

## 🛠️ Pré-requisitos e como rodar o projeto:

Antes de rodar a aplicação, você precisa:

- Java 17 instalado
- Maven instalado
- MySQL instalado e rodando

Realize a criação do banco, com os seguintes comandos:

```
CREATE DATABASE board;
```
---

## Banco de Dados

A criação das tabelas e da estrutura é feita automaticamente pelo Liquibase na primeira execução da aplicação, desde que o banco `board` exista e as credenciais estejam configuradas corretamente.

O arquivo `liquibase.properties` deve conter algo como:

```properties
driver: com.mysql.cj.jdbc.Driver
url: jdbc:mysql://localhost:3306/board
username: root
password: sua_senha
```

---

Clone o repositório:

git clone https://github.com/viniciusvieira12/task-board.git
