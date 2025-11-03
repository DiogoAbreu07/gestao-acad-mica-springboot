#  Gestão Acadêmica 🎓

![Java](https://img.shields.io/badge/Java-17-blue?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.7-green?logo=spring)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-brightgreen?logo=thymeleaf)
![JPA](https://img.shields.io/badge/Spring_Data_JPA-blue)
![H2 Database](https://img.shields.io/badge/H2_Database-red)

Aplicação web desenvolvida em Spring Boot para o trabalho de Desenvolvimento de Aplicações. O projeto implementa um sistema CRUD (Cadastro, Leitura, Atualização, Deleção) modular para o gerenciamento de uma instituição de ensino simples.

---

## 📊 Status do Projeto

✅ **Projeto Concluído (Versão 1.0)**
* Todos os requisitos de cadastro e mapeamento foram implementados.

---

## 🚀 Funcionalidades (Features)

* ✅ **Gestão de Alunos:** Cadastro completo de alunos, incluindo dados de endereço incorporados (`@Embedded`).
* ✅ **Gestão de Professores:** Cadastro simples de professores com nome, email e titulação.
* ✅ **Gestão de Cursos:** Cadastro de cursos com nome e duração.
* ✅ **Gestão de Disciplinas:** Cadastro de disciplinas com nome e carga horária.
* ✅ **Relacionamento N:N:** Mapeamento `ManyToMany` funcional entre Cursos e Disciplinas, utilizando uma tabela de junção (`disciplina_curso`).

---

## 🛠️ Tecnologias e Arquitetura

O projeto foi construído utilizando tecnologias modernas do ecossistema Spring e segue uma arquitetura em camadas bem definida.

* **Java 17**
* **Spring Boot 3.5.7**
* **Spring Web**: Para criar os controllers MVC.
* **Spring Data JPA**: Para persistência de dados e abstração de queries.
* **Thymeleaf**: Motor de templates para renderizar as páginas HTML do lado do servidor.
* **H2 Database**: Banco de dados em memória para facilitar o desenvolvimento e os testes.
* **Lombok**: Para reduzir código boilerplate (getters, setters, construtores) nas classes de modelo e DTO.
* **MapStruct**: Para gerar automaticamente os *mappers* que convertem Entidades (Model) para DTOs e vice-versa.

### Arquitetura em Camadas

O código está organizado da seguinte forma:

* `model`: Entidades JPA que representam as tabelas do banco.
* `dto`: Objetos de Transferência de Dados para comunicação segura com o frontend.
* `repository`: Interfaces Spring Data JPA para acesso aos dados.
* `service`: Camada que contém a lógica de negócio (ex: `salvarAluno`).
* `mapper`: Interfaces MapStruct que definem as regras de conversão Model <-> DTO.
* `controller`: Controladores Spring MVC que recebem as requisições web.

---

## 🏁 Como Executar

1.  Clone este repositório.
2.  Importe o projeto como um projeto Maven na sua IDE (ex: IntelliJ IDEA).
3.  Execute a classe principal `ProjectprojApplication.java`.
4.  A aplicação estará disponível em `http://localhost:8080`.

---

## 🌐 Endpoints Principais

A aplicação fornece os seguintes formulários de cadastro:

* **Cadastro de Aluno**: [http://localhost:8080/alunos/novo](http://localhost:8080/alunos/novo)
* **Cadastro de Professor**: [http://localhost:8080/professores/novo](http://localhost:8080/professores/novo)
* **Cadastro de Curso**: [http://localhost:8080/cursos/novo](http://localhost:8080/cursos/novo)
* **Cadastro de Disciplina**: [http://localhost:8080/disciplinas/novo](http://localhost:8080/disciplinas/novo)

### Console do Banco de Dados H2

Para inspecionar o banco de dados em memória, acesse:

* **URL**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
* **JDBC URL**: `jdbc:h2:mem:faculdadeunidb`
* **Username**: `sa`
* **Password**: (deixe em branco)

---

## 👨‍💻 Autor

* **Diogo Abreu** - abreudiogo800@gmail.com