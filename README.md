# Imóvel 360

Uma API backend para gerenciamento de clientes, vendedores, documentos e vendas usada em um fluxo de vendas imobiliárias.

Este repositório contém uma aplicação Spring Boot (Java) com endpoints REST para agendamento de clientes, upload/consulta de documentos, registro de vendas e gerenciamento de vendedores.

---

## Principais funcionalidades

- Agendamento de visitas e registro de atributos da primeira/segunda visita de clientes
- Upload e download de documentos (simulação, contrato, vale-lance, controle de qualidade)
- CRUD e buscas para vendedores (com endpoints para melhor/pior vendedor)
- Registro de fechamento (venda) para um cliente

---

## Tecnologias

- Java (propriedade do projeto: `java.version = 25`)
- Spring Boot 3.x (declared parent: 3.5.6)
  - spring-boot-starter-web
  - spring-boot-starter-data-jpa
  - spring-boot-starter-validation
  - spring-boot-starter-test (testes)
- PostgreSQL (driver configurado como dependência `runtime`)
- Lombok (opcional, para gerar getters/setters/builders)
- Build: Maven (com `mvnw` / `mvnw.cmd` presente)
- Docker / docker-compose (arquivos `Dockerfile` e `docker-compose.yaml` presentes)

---

## Base URL

Todos os endpoints estão sob o prefixo:

/v1/api/realizza/imovel360

Ex.: http://localhost:8080/v1/api/realizza/imovel360

---

## Endpoints (resumo)

Obs: alguns endpoints aceitam paginação via query params `page` (default 0) e `size` (default 10).

### Clientes
Prefixo: `/clientes`

- POST /clientes/agendar
  - Descrição: cria um agendamento do cliente (primeira visita)
  - Body: `CustomerScheduledRequestDTO` (JSON)
  - Resposta: `CustomerResponseDTO` (201 Created)

- POST /clientes/{id}/registrar/primeira-visita
  - Descrição: registra atributos da primeira visita para o cliente {id}
  - Body: `CustomerFirstVisitRequestDTO` (JSON)
  - Resposta: `CustomerResponseDTO` (200 OK)

- POST /clientes/{id}/segunda-visita
  - Descrição: agenda/atualiza a segunda visita do cliente {id}
  - Body: `CustomerScheduledSecondVisitDTO` (JSON)
  - Resposta: mensagem (200 OK)

- GET /clientes/
  - Descrição: lista clientes paginados
  - Query params: `page` (default 0), `size` (default 10)
  - Resposta: página de `CustomerResponseDTO` (200 OK)

- GET /clientes/{id}/controle-qualidade
  - Descrição: retorna o arquivo de controle de qualidade (byte[]) associado ao cliente {id}
  - Resposta: arquivo (inline) com headers apropriados (200 OK) ou 404 se não existir

---

### Vendedores
Prefixo: `/vendedores`

- POST /vendedores/registrar
  - Descrição: registra um novo vendedor
  - Body: `SellerRequestDTO` (JSON)
  - Resposta: objeto criado (201 Created)

- GET /vendedores/
  - Descrição: lista vendedores paginados (`page`, `size`)

- GET /vendedores/better-seller
  - Descrição: lista os melhores vendedores (paginação)

- GET /vendedores/worst-seller
  - Descrição: lista os piores vendedores (paginação)

- GET /vendedores/search?name={name}
  - Descrição: busca vendedores por nome (paginação)

- GET /vendedores/{id}
  - Descrição: obtém vendedor por id

- PATCH /vendedores/{id}/editar
  - Descrição: atualiza campos (ex.: nome) do vendedor {id}
  - Body: `SellerUpdateDTO` (JSON)

- DELETE /vendedores/{id}
  - Descrição: remove vendedor {id}

---

### Vendas
Prefixo: `/vendas`

- POST /vendas/{id}/registrar-fechamento
  - Descrição: registra o fechamento (venda) do cliente {id}. Atualiza status e contadores dos vendedores envolvidos.
  - Resposta: mensagem (200 OK)

---

### Documentos
Prefixo: `/documentos`

- POST /documentos/{id}/simulacao/anexar
  - Descrição: anexa um documento de simulação para o cliente {id}
  - Consumes: multipart/form-data (`file`)

- POST /documentos/{id}/contrato
  - Descrição: anexa o contrato (file) para o cliente {id}
  - Body: multipart/form-data / requestPart `file`

- POST /documentos/{id}/vale-lance
  - Descrição: anexa o vale-lance (file) para o cliente {id}

- POST /documentos/{id}/controle-qualidade
  - Descrição: anexa o arquivo de controle de qualidade para o cliente {id}

- GET /documentos/{customerId}/documento/{documentId}
  - Descrição: obtém o documento especificado para o cliente indicado
  - Resposta: arquivo (inline) com tipo de mídia correta e header `Content-Disposition`

---

## Configuração e execução local

Requisitos:
- Java (compatível com `java.version` definido no `pom.xml` — propriedade `java.version = 25`)
- Maven (ou use o wrapper incluído)
- PostgreSQL (ou use o serviço via Docker Compose)
- (Opcional) Docker e docker-compose

1) Preparar banco de dados
- Configure as propriedades de conexão no profile de desenvolvimento (por exemplo `application-dev.yaml`) ou via variáveis de ambiente. As propriedades padrão do Spring Boot que você pode definir são:
  - `SPRING_DATASOURCE_URL`
  - `SPRING_DATASOURCE_USERNAME`
  - `SPRING_DATASOURCE_PASSWORD`

2) Build e execução com Maven (PowerShell)

```powershell
# Build
.\mvnw.cmd clean package

# Rodar via Spring Boot (usa a configuração application.yaml / profile desejado)
.\mvnw.cmd spring-boot:run

# Ou rodar o jar gerado
java -jar target\Imovel-360-0.0.1-SNAPSHOT.jar
```

3) Com Docker Compose (se preferir levantar Postgres e app via container)

```powershell
docker-compose up --build
```

Observação: ajuste o profile ativo se necessário (p.ex. `-Dspring.profiles.active=dev` no comando `mvnw` ou variáveis de ambiente `SPRING_PROFILES_ACTIVE`).

---

## Exemplos rápidos (curl)

- Agendar cliente (JSON):

```bash
curl -X POST "http://localhost:8080/v1/api/realizza/imovel360/clientes/agendar" \
  -H "Content-Type: application/json" \
  -d '{ /* CustomerScheduledRequestDTO JSON */ }'
```

- Upload de contrato (multipart):

```bash
curl -X POST "http://localhost:8080/v1/api/realizza/imovel360/documentos/1/contrato" \
  -F "file=@/caminho/para/contrato.pdf"
```

- Download de documento:

```bash
curl -O "http://localhost:8080/v1/api/realizza/imovel360/documentos/1/documento/10"
```

---

Licença: Consulte o repositório (não especificada no `pom.xml`).

