<div align="center">

# 🦊 FoxFlow

**Um sistema web simples para cadastrar e organizar produtos.**

![Java](https://img.shields.io/badge/Java-1E3A8A?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-0D1117?style=for-the-badge&logo=springboot&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-2563EB?style=for-the-badge&logo=thymeleaf&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-3B82F6?style=for-the-badge&logo=bootstrap&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-1E3A8A?style=for-the-badge&logo=postgresql&logoColor=white)

<br/>

![Status](https://img.shields.io/badge/status-em_desenvolvimento-2563EB?style=flat-square&labelColor=0D1117)
<br/>
![Categoria](https://img.shields.io/badge/categoria-projeto_acad%C3%AAmico-1E3A8A?style=flat-square&labelColor=0D1117)

</div>

<br/>

## ✦ Sobre o projeto

O **FoxFlow** é um sistema web de **gerenciamento de produtos**. Ele reúne em um só lugar o cadastro, a consulta, a edição e a remoção de itens, com os dados salvos em um **banco de dados**.

A proposta pode servir de base para **pequenos negócios** que ainda controlam produtos no caderno ou em planilhas, e pode ser adaptada para bibliotecas, farmácias ou lojas de roupas.

<br/>

## ✦ Objetivo

Praticar, em um projeto simples, a integração entre **front-end**, **back-end** e **banco de dados**, consolidando conhecimentos de desenvolvimento web.

<br/>

## ✦ Tecnologias

| Tecnologia | Uso no projeto |
|---|---|
| **Java** | Linguagem principal da aplicação |
| **Spring Boot** | Rotas, regras da aplicação e acesso aos dados |
| **Thymeleaf** | Integração das páginas HTML com o back-end |
| **Bootstrap** | Layout e componentes visuais |
| **DataTables** | Busca e paginação na listagem |
| **PostgreSQL** | Armazenamento dos dados |

<br/>

## ✦ Funcionalidades

- Cadastro de produtos com nome, descrição, categoria, preço e estoque
- Listagem em tabela, com busca e paginação
- Edição das informações de um produto
- Remoção de produtos
- Mensagens de sucesso e erro nas operações

<br/>

## ✦ Contexto acadêmico

Projeto desenvolvido como parte da minha formação em **Ciência da Computação** na **UNIVASF**. Por ser um projeto de aprendizado, segue aberto a melhorias, como registro de vendas, alerta de estoque baixo e login de usuários.

<br/>

## ✦ Como executar

1. **Clone o repositório**

   ```bash
   git clone https://github.com/Gabrielle206/NOME-DO-REPOSITORIO.git
   ```

2. **Entre na pasta do projeto**

   ```bash
   cd NOME-DO-REPOSITORIO
   ```

3. **Crie o banco de dados** no pgAdmin ou no `psql`

   ```sql
   CREATE DATABASE foxflow;
   ```

4. **Configure a conexão** em `src/main/resources/application.properties`

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/foxflow
   spring.datasource.username=postgres
   spring.datasource.password=${DB_PASSWORD}
   spring.jpa.hibernate.ddl-auto=update
   ```

5. **Informe a senha do banco** pela variável de ambiente

   ```bash
   # Linux ou macOS
   export DB_PASSWORD="sua_senha"

   # Windows (PowerShell)
   $env:DB_PASSWORD="sua_senha"
   ```

6. **Execute a aplicação** no mesmo terminal

   ```bash
   # Linux ou macOS
   ./mvnw spring-boot:run

   # Windows (PowerShell)
   .\mvnw.cmd spring-boot:run
   ```

7. **Acesse no navegador**

   - Página principal: `http://localhost:8080/adm`
   - Cadastro de produtos: `http://localhost:8080/cadastroEstado`
   - Lista de produtos: `http://localhost:8080/listarEstado`

> **Observação:** é necessário ter JDK 17 ou superior, PostgreSQL e Git instalados. No código, os produtos ainda usam o nome `Estado`, herdado da primeira versão.

<br/>

## ✦ Status

Em desenvolvimento, com o cadastro e a listagem de produtos como foco atual.

<br/>

## ✦ Autoria

Desenvolvido por **Gabrielle Rocha**, estudante de Ciência da Computação na **UNIVASF**.

<br/>

<div align="center">

[![GitHub](https://img.shields.io/badge/GitHub-0D1117?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Gabrielle206)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-2563EB?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/gabrielle-rocha-44615538b)

</div>
