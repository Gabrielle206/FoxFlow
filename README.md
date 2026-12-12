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

1. Clone o repositório e entre na pasta do projeto.
2. Crie um banco chamado `foxflow` no PostgreSQL.
3. Configure a conexão no arquivo `src/main/resources/application.properties`.
4. Defina a senha do banco na variável de ambiente `DB_PASSWORD`.
5. Execute a aplicação e acesse `http://localhost:8080/adm`.

```bash
./mvnw spring-boot:run
```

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
