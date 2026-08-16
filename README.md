Catálogo de Livros API

API REST desenvolvida em Spring Boot para gerenciamento de um catálogo de livros, com operações completas de CRUD (Criar, Listar, Atualizar e Remover) e busca por autor.

Projeto desenvolvido como estudo prático de Spring Boot, arquitetura em camadas e versionamento com Git/GitHub.

Tecnologias utilizadas
Java 17
Spring Boot 3
Spring Web — criação dos endpoints REST
Spring Data JPA — persistência de dados
H2 Database — banco de dados em memória para desenvolvimento
Bean Validation — validação dos dados de entrada
Maven — gerenciador de dependências

Arquitetura

O projeto segue uma arquitetura em camadas, separando responsabilidades:

Controller  → recebe as requisições HTTP e retorna as respostas
Service     → contém as regras de negócio
Repository  → responsável pela comunicação com o banco de dados
Entity      → representa a tabela do banco de dados

Funcionalidades
 Cadastrar um novo livro
 Listar todos os livros
 Buscar um livro por ID
 Buscar livros por autor
 Atualizar os dados de um livro
 Remover um livro
 Validação de dados de entrada (título, autor e ano de publicação obrigatórios)
 
Endpoints da API

Método	Endpoint	Descrição
GET	/livros	Lista todos os livros cadastrados
GET	/livros/{id}	Busca um livro pelo ID
GET	/livros/buscar?autor={nome}	Busca livros pelo nome do autor
POST	/livros	Cadastra um novo livro
PUT	/livros/{id}	Atualiza os dados de um livro existente
DELETE	/livros/{id}	Remove um livro pelo ID
Exemplo de corpo de requisição (POST / PUT)
json
{
  "titulo": "Dom Casmurro",
  "autor": "Machado de Assis",
  "categoria": "Romance",
  "anoPublicacao": 1899,
  "isbn": "978-8535910669"
}
Exemplo de resposta (GET /livros/1)
json
{
  "id": 1,
  "titulo": "Dom Casmurro",
  "autor": "Machado de Assis",
  "categoria": "Romance",
  "anoPublicacao": 1899,
  "isbn": "978-8535910669"
}

Autor

Desenvolvido por Altierre Aguiar como projeto de estudo em Spring Boot, Git e GitHub.
