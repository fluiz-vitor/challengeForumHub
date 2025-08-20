# Forum Hub API

API REST para gerenciamento de fórum de discussão desenvolvida com Spring Boot.

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.4**
- **Spring Security**
- **Spring Data JPA**
- **PostgreSQL**
- **JWT (Auth0)**
- **Maven**

## Funcionalidades

- **Autenticação e Autorização**: Sistema de login e cadastro com JWT
- **Gerenciamento de Tópicos**: CRUD completo para tópicos de discussão
- **Sistema de Respostas**: Respostas associadas aos tópicos
- **Validação de Dados**: Validação robusta com Bean Validation
- **Paginação**: Listagem paginada de tópicos

## Estrutura do Projeto

```
src/main/java/com/br/api/forum_hub/
├── config/
│   ├── ConversorDTO.java
│   ├── exception/
│   │   ├── TopicoComInformacaoFaltandoException.java
│   │   └── TopicoNaoEncontradoException.java
│   └── security/
│       ├── SecurityConfigurations.java
│       └── SecurityFilter.java
├── controller/
│   ├── AutenticacaoController.java
│   └── TopicoController.java
├── dto/
│   ├── AutenticacaoDTO.java
│   ├── DadosTokenDTO.java
│   ├── ListagemTopicoDTO.java
│   ├── RespostaDTO.java
│   ├── SalvarTopicoDTO.java
│   ├── TopicoResponseDTO.java
│   ├── UsuarioDTO.java
│   └── UsuarioResponseDTO.java
├── enums/
│   ├── Categoria.java
│   └── Status.java
├── model/
│   ├── Curso.java
│   ├── Perfil.java
│   ├── Resposta.java
│   ├── Topico.java
│   └── Usuario.java
├── repository/
│   ├── ITopicoRepository.java
│   └── IUsuarioRepository.java
├── service/
│   ├── AutenticacaoService.java
│   ├── TokenService.java
│   └── TopicoService.java
└── ForumHubApplication.java
```

## Endpoints da API

### Autenticação
- `POST /auth/cadastrar` - Cadastrar novo usuário
- `POST /auth/login` - Fazer login

### Tópicos
- `GET /topicos` - Listar tópicos (paginado)
- `GET /topicos/{id}` - Buscar tópico por ID
- `POST /topicos` - Criar novo tópico
- `PUT /topicos/{id}` - Atualizar tópico
- `DELETE /topicos/{id}` - Excluir tópico

## Configuração

1. **Banco de Dados**: Configure o PostgreSQL no `application.properties`
2. **Secret JWT**: Configure a chave secreta para JWT
3. **Executar**: `mvn spring-boot:run`

## Melhorias Implementadas

- **Injeção de Dependência**: Removidas anotações `@Autowired` desnecessárias
- **Estrutura de Código**: Melhor organização e formatação
- **Validações**: Validações mais robustas nos DTOs
- **Segurança**: Remoção de senha dos responses
- **Tratamento de Erros**: Melhor tratamento de exceções
- **Documentação**: Código mais limpo e legível
- **Configuração**: Arquivos de configuração organizados

## Executando o Projeto

```bash
# Clonar o repositório
git clone <repository-url>

# Navegar para o diretório
cd challengeForumHub

# Executar com Maven
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`
