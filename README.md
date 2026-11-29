# GeoPoint API

## Sobre o projeto

O GeoPoint é um projeto desenvolvido para a atividade final da disciplina de Desenvolvimento Back-End do curso de Ciência da Computação da Universidade Atitus.

O objetivo do projeto é desenvolver uma API REST para cadastrar, consultar, alterar e excluir pontos geográficos, contendo informações como nome, descrição, latitude e longitude.

Os dados são armazenados em um banco PostgreSQL, e a API está publicada na Render, permitindo o acesso pela internet.

## Integrantes

- Guilherme Luiz Pavan Vial — RA: 1139397
- Otavio Biazus De Mello — RA: 1139244

## Informações acadêmicas

- Instituição: Universidade Atitus
- Curso: Ciência da Computação
- Disciplina: Desenvolvimento Back-End
- Professor: Luciano Rodrigo Ferretto
- Ano: 2026

## Tecnologias utilizadas

- Java
- Spring Boot
- Maven
- PostgreSQL
- JdbcTemplate
- SQL
- Docker
- IntelliJ IDEA
- Postman
- Git e GitHub
- Render

## Funcionalidades

- Cadastro de pontos geográficos.
- Listagem de todos os pontos cadastrados.
- Consulta de pontos pelo ID.
- Alteração de pontos existentes.
- Exclusão de pontos.
- Validação dos campos obrigatórios.
- Validação de latitude e longitude.
- Verificação de nomes duplicados.
- Remoção de espaços desnecessários nos textos.
- Tratamento de exceções e retornos HTTP.
- Armazenamento de dados no PostgreSQL.

## Estrutura do projeto

O projeto utiliza uma arquitetura em camadas, organizando o código de acordo com a responsabilidade de cada classe.

- Controller: recebe e responde às requisições HTTP.
- Service: controla as regras de negócio e validações.
- Repository: realiza as operações no banco de dados.
- DTO: recebe os dados enviados nas requisições.
- Entity: representa os objetos armazenados no banco.
- Configs: realiza as configurações e a injeção de dependências.

## Endpoints da API

| Método | Endpoint | Funcionalidade |
|--------|----------|----------------|
| POST | /api/points | Cadastrar um ponto |
| GET | /api/points | Listar todos os pontos |
| GET | /api/points/{id} | Consultar um ponto pelo ID |
| PUT | /api/points/{id} | Alterar um ponto |
| DELETE | /api/points/{id} | Excluir um ponto |
| GET | /helloworld | Retornar uma mensagem de teste |
| GET | /helloworld/{namePath} | Retornar uma mensagem personalizada |

## Exemplo de cadastro

Método: POST

Endpoint: /api/points

```json
{
    "name": "Cristo Redentor",
    "description": "Ponto turístico do Rio de Janeiro",
    "latitude": -22.9519,
    "longitude": -43.2105
}
```

## Regras de negócio

- Nome, latitude e longitude são campos obrigatórios.
- O nome não pode estar vazio ou conter apenas espaços.
- Não é permitido cadastrar pontos com nomes duplicados.
- A latitude deve estar entre -90 e 90.
- A longitude deve estar entre -180 e 180.
- Os espaços no início e no final dos textos são removidos.
- O ponto precisa existir para ser alterado ou excluído.
- Um ponto pode manter seu próprio nome durante uma alteração.

## Códigos de resposta HTTP

| Código | Descrição |
|--------|-----------|
| 200 | Operação realizada com sucesso |
| 201 | Cadastro realizado com sucesso |
| 204 | Exclusão realizada com sucesso |
| 400 | Dados inválidos ou duplicados |
| 404 | Ponto não encontrado |
| 500 | Erro interno do servidor |

## Como executar o projeto localmente

1. Clone o repositório do GitHub.
2. Abra o projeto no IntelliJ IDEA.
3. Configure um banco de dados no PostgreSQL.
4. Configure as informações de conexão no application.properties.
5. Defina a variável de ambiente DB_PASSWORD com a senha do banco local.
6. Execute a classe GeoPointApplication.
7. Utilize o Postman para testar os endpoints.

Endereço local:

http://localhost:8080/api/points

## Testes realizados

Os testes foram realizados utilizando o Postman, tanto no ambiente local quanto na API publicada na Render.

Foram testadas todas as operações do CRUD, as validações dos campos obrigatórios, os limites das coordenadas, os nomes duplicados e as tentativas de acessar, alterar ou excluir registros inexistentes.

## API em produção

A API está hospedada na Render e utiliza um banco de dados PostgreSQL na nuvem.

Link da API:

https://geopointapi.onrender.com

Consulta dos pontos cadastrados:

https://geopointapi.onrender.com/api/points

Teste de funcionamento:

https://geopointapi.onrender.com/helloworld/Guilherme

Por utilizar o plano gratuito da Render, a primeira requisição após um período de inatividade pode demorar um pouco mais.

## Repositório

https://github.com/Guilherme-Pavan47/GeoPointAPI

## Considerações finais

O desenvolvimento deste projeto permitiu colocar em prática os conhecimentos adquiridos durante o semestre, principalmente sobre Java, Spring Boot, APIs REST, arquitetura em camadas, banco de dados, validação de informações e tratamento de exceções.

Também foi possível aprender sobre testes de API, versionamento de código e publicação de uma aplicação Back-End na nuvem.

Projeto desenvolvido para fins acadêmicos.
