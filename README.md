# API REST - Gerenciamento de Aeroportos

## Objetivo
API REST para gerenciar cadastro de aeroportos a partir do dataset OpenFlights (`airports.csv`). Permite criar, atualizar, buscar e excluir aeroportos via endpoints REST.

## Tecnologias Utilizadas
- **Java 17**
- **Spring Boot 4**
- **Spring Data JPA**
- **Banco de Dados H2** (em memória para testes)
- **Maven** (gerenciamento de dependências e build)
- **JUnit 5** e **Spring Boot Test** (testes de unidade e integração)
- **Lombok** (redução de boilerplate)

---

## Configuração do Ambiente e Instalação das Dependências
1. Clonar o repositório:
```bash
git clone <https://github.com/Manferrari/TP2-GerenciamentoDeAeroportos.git>
cd api-aeroportos
```
2. Instalar as dependências e compilar o projeto:
mvn clean install

3. Inicie a aplicação com:
mvn spring-boot:run

A API estará disponível em:
http://localhost:8080

## Excecutando os testes 
1. Testes de Unidade :
mvn test

2. Testes de Integração : 
mvn verify

 
