# GeoPoint API — versão com estrutura IntelliJ preservada

## Atenção: Java Class e `br.edu.atitus.geopoint`

Todos os itens de código Java são **classes Java reais (`public class`)**,
exceto **`PointRequest`**, que é um `public record` Java, como no arquivo original.
Na IDE, arquivos de classe mostram ícone **C**; `PointRequest` mostra **R**.
Arquivos Java precisam ter extensão **`.java`** — `Java Class` não é uma
extensão de arquivo. O `br.edu.atitus.geopoint` é um **package Java**, cujo
caminho real é `src/main/java/br/edu/atitus/geopoint/`.

Foi incluído um módulo `GeoPoint.iml` e `.idea/modules.xml` para definir
`src/main/java` como **Sources Root (pasta azul)** e `src/main/resources` como
Resources Root. Isso ajuda o IntelliJ a reconhecer a hierarquia de pacotes.

### Para abrir exatamente como no print

1. Extraia o ZIP inteiro. Abra o **IntelliJ IDEA**.
2. Use **File → Open** e selecione a pasta **GeoPoint** (a que contém `pom.xml`,
   `GeoPoint.iml` e `.idea`), não a pasta `java` nem uma classe.
3. Se o IntelliJ pedir para confiar no projeto, escolha **Trust Project**.
4. No painel **Project**, selecione a visualização **Project** (não **Files**).
5. Se o package aparecer separado em `br > edu > atitus > geopoint`, abra os três
   pontinhos (`...`) no painel Project e habilite **Compact Middle Packages**.
6. Se `java` não estiver azul, botão direito em `src/main/java` →
   **Mark Directory as → Sources Root**. Importe/sincronize o projeto Maven.

O painel esperado mostrará `br.edu.atitus.geopoint` com as seguintes classes:

```text
GeoPoint/
├── .idea/
├── .mvn/
├── src/
│   └── main/
│       ├── java/                      [Sources Root]
│       │   └── br.edu.atitus.geopoint [package exibido pela IDE]
│       │       ├── configs/Factory.java
│       │       ├── controllers/GeoPointController.java
│       │       ├── controllers/PointController.java
│       │       ├── dtos/PointRequest.java     [record Java]
│       │       ├── entities/PointEntity.java
│       │       ├── repositories/PointRepository.java
│       │       ├── services/PointService.java
│       │       └── GeoPointApplication.java
│       └── resources/application.properties
├── pom.xml
├── mvnw
└── mvnw.cmd
```

> A árvore compacta da IDE é a **exibição** do caminho `br/edu/atitus/geopoint`.
> Não crie uma pasta física chamada `br.edu.atitus.geopoint` dentro de `java`.

## O que a API implementa

- `POST /api/points`: cadastro (HTTP 201), validação dos campos.
- `GET /api/points`: consulta da lista em ordem alfabética (HTTP 200).
- `GET /api/points/{id}`: consulta por UUID (200) ou não encontrado (404).
- `PUT /api/points/{id}`: atualização de ponto (200) ou não encontrado (404).
- `DELETE /api/points/{id}`: exclusão (204) ou não encontrado (404).
- `@ExceptionHandler` na `PointController`: erros 404, 400 e 500 conforme o exercício.
- `RowMapper<PointEntity>`, `JdbcTemplate`, SQL parametrizado e PostgreSQL.
- `schema.sql` cria a tabela `points` no banco existente, caso não exista.
- `Dockerfile` para preparar o deploy na Render (deploy não realizado).
- Endpoint `/helloworld` da sua classe `GeoPointController` foi preservado.

## Banco de dados e execução local

1. Inicie o PostgreSQL e crie um banco chamado **`geo_point`** no pgAdmin.
2. Em **Run → Edit Configurations → Environment variables**, configure
   `DB_PASSWORD` com sua senha do PostgreSQL. Por padrão, usuário `postgres`,
   porta `5432` e URL `jdbc:postgresql://localhost:5432/geo_point`.
3. Faça a sincronização Maven. Execute **GeoPointApplication**.
4. O projeto usa JDK 17+ (`java.version=17` no `pom.xml`); no seu IntelliJ,
   um JDK 25 também pode compilar bytecode de versão 17.

## Testes no Bruno (ou Postman)

URL base: `http://localhost:8080/api/points`.
Para POST/PUT, selecione Body → JSON (Content-Type: application/json).

### POST válido — HTTP 201

```json
{
  "name": "Atitus - Campus Santa Terezinha",
  "description": "Localização do campus Santa Terezinha",
  "latitude": -28.255,
  "longitude": -52.401
}
```

### POST inválido — HTTP 400, mensagem `Nome inválido`

```json
{
  "description": "Sem nome",
  "latitude": -28.255,
  "longitude": -52.401
}
```

Para listar: `GET http://localhost:8080/api/points`.
Para buscar pelo ID, copie um UUID recebido após cadastrar:
`GET http://localhost:8080/api/points/{id}`. UUID inexistente retorna 404.

**Importante:** Este ZIP inclui código e configuração, mas é necessário ter
PostgreSQL ativo e baixar as dependências Maven antes de testar requisições reais.
