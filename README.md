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

Status

Projeto inicial — os repositórios usam listas em memória (não há integração com banco de dados). Observação: as classes `controller` estão definidas como interfaces atualmente e não expõem endpoints REST; a documentação abaixo descreve os endpoints planejados e exemplos de payloads.

Requisitos

- Java 17 ou superior
- Maven 3.6+

Como executar

No Windows PowerShell, a partir da raiz do projeto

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

Estrutura do projeto

- `src/main/java` - código fonte (controllers, services, repositories, entities)
- `src/main/resources` - configurações (ex.: `application.properties`), templates e assets
- `src/test/java` - testes automatizados

Licença

Este projeto está licenciado sob a licença MIT — consulte o arquivo `LICENSE` para mais detalhes.

