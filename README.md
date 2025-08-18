# 🍃 Projeto-Spring
![DIO](https://img.shields.io/badge/DIO-blue?style=for-the-badge&logo=java) ![Santander](https://img.shields.io/badge/SANTANDER-red?style=for-the-badge) ![Java](https://img.shields.io/badge/Java-yellow?style=for-the-badge&logo=coffeescript)

## 📌  Sobre o projeto

Este projeto, foi desenvolvido como parte de um desafio técnico para praticar os conceitos de **Spring Boot** e aplicar padrões de projeto como **Singleton, Facade e Strategy** em um sistema realista. O objetivo é criar uma **API REST completa para gerenciamento de clientes**, com integração a um serviço externo de consulta de CEP (viaCEP) e uso de princípios de arquitetura limpa.

O sistema implementa um CRUD completo de clientes, incluindo operações de criação, leitura, atualização e exclusão, com uma camada de serviço que abstrai a lógica de negócio e um controller que expõe as rotas REST. Além disso, o projeto demonstra o uso de **interfaces, implementações, repositorios, Feign Client e injeção de dependências**.

---

## 📂 Estrutura de pastas
``` bash
📂 Projeto-Spring/
│
├── main/
│   └── java/
│       └── dio/santander/lab_padroes_projeto_spring/
│           ├── controller/
│           │   └── ClienteRestController.java
│           ├── model/
│           │   ├── Cliente.java
│           │   ├── ClienteRepository.java
│           │   ├── Endereco.java
│           │   └── EnderecoRepository.java
│           ├── service/
│           │   ├── impl/
│           │   │   ├── ClienteService.java
│           │   │   └── ViaCepService.java
│           │   └── ViaCepService.java
│           └── LabPadroesProjetoSpringApplication.java
└── README.md
```
---

## 🛠️ Tecnologias utilizadas
- **Java** – Linguagem de programação principal.
- **Scanner** – Para entrada de dados fornecidos pelo usuário.
- **Estruturas condicionais** (`if`) – Para validação de parâmetros.
- **Laço de repetição** (`for`) – Para exibir a contagem sequencial.
- **Tratamento de exceções** (`try, catch, finally`) –
Para lidar com erros de forma elegante.
- **Exceção personalizada** – Criação da classe `ParametrosInvalidosException` que herda de `Exception`.
- **Extends** – Uso do mecanismo de herança para estender a classe `Exception`.

---

## 🎯 Funcionalidades
✅ **API REST completa** com endpoints para `GET`, `POST`, `PUT` e `DELETE` de clientes.

✅ **Integração com serviço externo** via **FeignClient** para consultar dados de endereço pelo CEP.

✅ **Camada de serviço (Service)** que encapsula a lógica de negócio e interage com o repositório.

✅ **Repositórios com Spring Data JPA** para persistência de dados (`ClienteRepository`, `EnderecoRepository`).

✅ **Uso de interfaces e implementações** para separação de responsabilidades.

✅ **Injeção de dependências** com `@Autowired`.

✅ **Métodos getters** e setters para acesso seguro aos atributos das classes.

✅ **Padrão Singleton** implícito através do Spring (gerenciamento de instâncias por default).

✅ **Padrão Facade** sugerido pela arquitetura modular e centralizada em `ClienteService`.

✅ **Padrão Strategy** potencialmente aplicável em estratégias de validação ou integração.

---

## 🧠 Aprendizados 
Durante o desenvolvimento deste projeto, aprimorei:
- **Java** – Linguagem de programação principal.
- **POO (Programação Orientada a Objetos)** – Aplicação de classes, métodos, atributos e encapsulamento.
- **Padrões de Projeto GoF:**
   - **Facade** – Abstração de complexidade.
  - **Singleton** – Garantia de única instância.
  - **Strategy** – Troca de algoritmos em tempo de execução.
- **Interface e herança** – Uso de interface `EstrategiaFrete` e implementações concretas (`FreteExpresso`, `FreteNormal`).
- **Modularização** – Separação lógica de funcionalidades em pacotes distintos.

Esse projeto foi um marco importante na minha trajetória: passar de conceitos teóricos para aplicações práticas com estrutura sólida e pensamento de arquitetura.

---
## 📜 Autor  

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/devdebh) [![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/deborahdsnascimento/)

💜 Criado com prática, dedicação e código por Déborah Nascimento
