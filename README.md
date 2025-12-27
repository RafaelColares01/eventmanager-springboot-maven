# EventManager

[![License](https://img.shields.io/github/license/RafaelColares01/eventmanager-springboot-maven)](https://github.com/RafaelColares01/eventmanager-springboot-maven/blob/main/LICENSE) [![Repo size](https://img.shields.io/github/repo-size/RafaelColares01/eventmanager-springboot-maven)](https://github.com/RafaelColares01/eventmanager-springboot-maven)

Projeto de aprendizado: gerenciador de eventos simples construído com Spring Boot e Maven.

Descrição

Este repositório contém um exemplo de aplicação backend em Java (Spring Boot) para gerenciar eventos, ingressos e usuários. Foi criado com foco em aprendizado e para demonstrar habilidades com Spring Boot, uso de coleções em memória (listas) e Maven — adequado para incluir no portfólio ou enviar a recrutadores.

O que já foi feito

- Inicialização do projeto Spring Boot (estrutura Maven). 
- Implementação das entidades: `Evento`, `Ingresso`, `Usuario`.
- Implementação de repositórios em memória (listas) para `Evento`, `Ingresso` e `Usuario`.
- Implementação de `UsuarioService` com método de cadastro que valida CPF duplicado.
- README inicial, LICENSE (MIT) e commit/push ao GitHub.

Tecnologias

- Java 17+
- Spring Boot
- Maven
- Coleções em memória (listas) para persistência temporária
- (opcional) banco relacional caso você queira adicionar persistência

Status

Projeto inicial — os repositórios usam listas em memória (não há integração com banco de dados). Observação: as classes `controller` estão definidas como interfaces atualmente e não expõem endpoints REST; a documentação abaixo descreve os endpoints planejados e exemplos de payloads.

Requisitos

- Java 17 ou superior
- Maven 3.6+

Como executar (modo desenvolvimento)

No Windows PowerShell, a partir da raiz do projeto (`E:\EventManager`):

```powershell
# Rodar a aplicação diretamente com o plugin do Spring Boot
mvn spring-boot:run
```

No Linux (bash), a partir da raiz do projeto:

```bash
# Rodar a aplicação em desenvolvimento
mvn spring-boot:run
```

Build e executar o JAR gerado

Windows PowerShell:

```powershell
# Gerar o artefato (pula testes se desejar usar -DskipTests)
mvn clean package

# Executar o jar gerado (substitua pelo nome do jar em target/)
java -jar target\*.jar
```

Linux (bash):

```bash
# Gerar o artefato (pula testes se desejar usar -DskipTests)
mvn clean package

# Executar o jar gerado (substitua pelo nome do jar em target/)
java -jar target/*.jar
```

Executar testes

```bash
mvn test
```

Clonar o repositório

```bash
# clonando via HTTPS
git clone https://github.com/RafaelColares01/eventmanager-springboot-maven.git
cd eventmanager-springboot-maven
```

Estrutura do projeto

- `src/main/java` - código fonte (controllers, services, repositories, entities)
- `src/main/resources` - configurações (ex.: `application.properties`), templates e assets
- `src/test/java` - testes automatizados

Configuração de persistência

Atualmente o projeto não utiliza um banco de dados: os dados são mantidos em listas na memória da aplicação (por exemplo, dentro de classes *repository* ou *service*). Isso facilita o aprendizado, mas significa que todos os dados são perdidos ao reiniciar a aplicação.

Se você quiser adicionar persistência com um banco relacional, será necessário:

1. Adicionar dependências de JPA e do driver do banco (por exemplo, PostgreSQL ou MySQL).
2. Adaptar as classes de repositório para usar Spring Data JPA ou outra camada de persistência.
3. Configurar `spring.datasource.*` em `application.properties`.

Endpoints (status: controllers ainda não implementados)

Observação: atualmente as classes dentro do pacote `controller` são interfaces vazias, portanto NÃO há endpoints expostos. Abaixo estão os endpoints planejados/esperados com base nas entidades e repositórios implementados — você pode usar isso como especificação para implementar os controllers.

- Usuários
  - POST /api/usuarios
    - Descrição: cadastrar um novo usuário (valida CPF único)
    - Payload (JSON):
      ```json
      {
        "cpf": "12345678901",
        "nome": "Rafael Colares",
        "email": "rafaelmortimercolares@gmail.com"
      }
      ```
    - Resposta: 201 Created com o objeto do usuário cadastrado
  - GET /api/usuarios
    - Descrição: listar todos os usuários
    - Resposta: 200 OK com array de usuários

- Eventos
  - POST /api/eventos
    - Descrição: criar um novo evento
    - Payload (JSON):
      ```json
      {
        "id": 1,
        "nome": "Concerto XYZ",
        "data": "2025-12-31T20:00:00",
        "local": "Teatro Central",
        "valorIngresso": 100.00,
        "lotacaoMaxima": 500
      }
      ```
    - Resposta: 201 Created com o objeto do evento
  - GET /api/eventos
    - Descrição: listar todos os eventos
    - Resposta: 200 OK com array de eventos
  - GET /api/eventos/{id}
    - Descrição: buscar evento por id
    - Resposta: 200 OK com objeto do evento ou 404 Not Found

- Ingressos
  - POST /api/ingressos
    - Descrição: emitir/registrar um ingresso para um evento
    - Payload (JSON):
      ```json
      {
        "id": 1,
        "eventoId": 1,
        "cpfComprador": "12345678901",
        "preco": 100.00
      }
      ```
    - Resposta: 201 Created com o objeto do ingresso
  - GET /api/ingressos
    - Descrição: listar todos os ingressos
    - Resposta: 200 OK com array de ingressos

Exemplos de chamada (curl)

- Cadastrar usuário (POST)

```bash
curl -X POST -H "Content-Type: application/json" -d '{"cpf":"12345678901","nome":"Rafael Colares","email":"rafael@example.com"}' http://localhost:8080/api/usuarios
```

- Listar eventos (GET)

```bash
curl http://localhost:8080/api/eventos
```

Boas práticas e dicas para recrutadores

- Para rodar rapidamente, use `mvn spring-boot:run` — o projeto iniciará localmente na porta configurada (ver `application.properties`).
- Para avaliar sua habilidade com testes, execute `mvn test` e veja os testes unitários/integrados.

Contribuição

Pull requests são bem-vindos. Para contribuir:

1. Crie uma branch com a sua feature/fix: `git checkout -b feat/nome-da-feature`
2. Faça commits pequenos e descritivos
3. Abra um Pull Request para a branch `main`

Licença

Este projeto está licenciado sob a licença MIT — consulte o arquivo `LICENSE` para mais detalhes.

