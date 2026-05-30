# ARRAKISNET API

## Sobre o Projeto

A ARRAKISNET API foi desenvolvida como solução da Global Solution utilizando Java com Spring Boot.

O projeto simula um sistema de gerenciamento espacial, permitindo o controle de:

* Astronautas
* Espaçonaves
* Missões
* Planetas

A aplicação segue arquitetura em camadas, utilização de DTOs, persistência em banco MySQL, documentação com Swagger/OpenAPI e execução via Docker.

---

# Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Docker
* Swagger/OpenAPI
* ModelMapper
* Lombok

---

# Estrutura do Projeto

```bash
src/main/java/br/com/fiap/arrakisnet
│
├── controller
├── dto
│   ├── create
│   ├── response
│   ├── update
│   └── mapper
├── model
├── repository
├── service
```

---

# Configuração da Aplicação

A aplicação está configurada para executar na porta:

```properties
server.port=9000
```

A versão da API utilizada é:

```properties
api.version=v2
```

---

# Configuração do Banco de Dados

## Subindo MySQL com Docker

1. Menu Iniciar (pesquisar por Docker)
2. Iniciar Start Docker Service
3. Clicar em Docker Desktop

4. Execute o seguinte comando (bash):

```bash
docker run -d \
  --platform linux/amd64 \
  --name mysql \
  -e MYSQL_ROOT_PASSWORD=root_pwd \
  -e MYSQL_USER=new_user \
  -e MYSQL_PASSWORD=my_pwd \
  -p 3306:3306 \
  mysql:8.0
```
---

# Como Executar o Projeto

## 1. Clonar o repositório

```bash
git clone https://github.com/thisgeh/arrakisnet.git
```

---

## 2. Abrir o projeto

Abrir o projeto no VSCode.

---

## 3. Executar o projeto

```bash
mvn spring-boot:run
```
---

# Swagger/OpenAPI

A documentação da API pode ser acessada em:

```bash
http://localhost:9000/
```

---

# Endpoints da API

## Astronautas

```bash
GET    /api/v2/astronautas
GET    /api/v2/astronautas/{id}
POST   /api/v2/astronautas
PUT    /api/v2/astronautas/{id}
DELETE /api/v2/astronautas/{id}
```

---

## Espaçonaves

```bash
GET    /api/v2/espaconaves
GET    /api/v2/espaconaves/{id}
POST   /api/v2/espaconaves
PUT    /api/v2/espaconaves/{id}
DELETE /api/v2/espaconaves/{id}
```

---

## Missões

```bash
GET    /api/v2/missoes
GET    /api/v2/missoes/{id}
POST   /api/v2/missoes
PUT    /api/v2/missoes/{id}
DELETE /api/v2/missoes/{id}
```

---

## Planetas

```bash
GET    /api/v2/planetas
GET    /api/v2/planetas/{id}
POST   /api/v2/planetas
PUT    /api/v2/planetas/{id}
DELETE /api/v2/planetas/{id}
```

---

# Conceitos Aplicados

* Arquitetura em camadas
* DTO Pattern
* REST API
* CRUD completo
* Injeção de Dependência
* Persistência com JPA
* Documentação OpenAPI
* Versionamento de API
* Docker para banco de dados

---

☕🐋🚀🧑‍🚀🐻