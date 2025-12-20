# 🔗 Encurtador de URLs (URL Shortener)

> Uma API para encurtamento de links desenvolvida com Java e Spring Boot.

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-%2300f.svg?style=for-the-badge&logo=mysql&logoColor=white)

## 📖 Sobre o Projeto

Este projeto consiste em um serviço de encurtamento de URLs (similar ao Bit.ly) construído para demonstrar boas práticas de desenvolvimento backend, arquitetura em camadas e manipulação de banco de dados relacional.

O objetivo principal foi criar uma solução performática que recebe uma URL longa e retorna um identificador único curto, permitindo o redirecionamento automático ao acessar esse identificador.

## 🚀 Tecnologias Utilizadas

* **Java 17** (Linguagem base)
* **Spring Boot 3** (Framework principal)
* **Spring Data JPA** (Persistência de dados)
* **PostgreSQL** (Banco de dados)
* **Maven** (Gerenciamento de dependências)

## ⚙️ Funcionalidades

* [x] Encurtamento de URLs longas.
* [x] Redirecionamento automático ao acessar a URL encurtada.
* [x] Tratamento de erros (URL inválida, não encontrada).
* [x] Configuração de segurança via Variáveis de Ambiente.

## 📦 Como Rodar o Projeto Localmente

### Pré-requisitos
* Java 17+ instalado
* Maven instalado (ou usar o wrapper incluso)
* ostgreSQL rodando

### Passo a Passo

1.  **Clone o repositório**
    ```bash
    git clone [https://github.com/lumo4k/encurtador-de-link.git
    cd encurtador-de-link
    ```

2.  **Configure as Variáveis de Ambiente**
    Por questões de segurança, a senha do banco de dados não está hardcoded. Você precisa configurar a variável `DB_PASSWORD` no seu sistema ou na sua IDE.

    * **Linux/Mac:** `export DB_PASSWORD='sua_senha'`
    * **Windows:** `set DB_PASSWORD='sua_senha'`
    * **IntelliJ/Eclipse:** Adicione nas configurações de Run (Environment Variables).

3.  **Execute a aplicação**
    ```bash
    ./mvnw spring-boot:run
    ```

4.  **Acesse**
    A API estará rodando em `http://localhost:8080`.

## 🧪 Exemplo de Uso (Passo a Passo)

Para encurtar uma URL, você deve enviar uma requisição **POST** para o endpoint `/encurtar` com o corpo da requisição em formato JSON.

### 1. Criando a Requisição (Postman / Insomnia)

* **URL:** `http://localhost:8080/encurtar`
* **Método:** `POST`
* **Body (JSON):**

```json
{
  "urlOriginal" : "https://github.com/lumo4k/encurtador-de-link",
  "customAlias" : "github-projeto-encurtador"
  
}
```
<br>
Se preferir usar via Terminal (**cURL**):

```bash
{
  curl -X POST http://localhost:8080/encurtamento \
   -H "Content-Type: application/json" \
   -d '{"urlOriginal": "https://github.com/lumo4k/encurtador-de-link", "customAlias": "github-projeto-encurtador"}'
}
```

## 🔌 Endpoints da API

| Método | Rota           | Descrição |
| :--- |:---------------| :--- |
| `POST` | `/encurtar`    | Recebe um JSON com a URL original e retorna a encurtada. |
| `GET`  | `/{shortCode}` | Redireciona para a URL original. |

## 👨‍💻 Autor

Desenvolvido por **@luanlumo**.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/luanrsa)