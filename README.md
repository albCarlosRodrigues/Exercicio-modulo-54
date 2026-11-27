# Exercício do módulo 54

API de consulta de usuários por ID com Spring Boot e banco H2 em memória. A rota `GET /users/{id}` retorna os campos `id`, `name` e `email` ou HTTP 404 quando o usuário não existe.

Com Java 21 e Maven instalados, execute `mvn test` na raiz do projeto. Os testes unitários isolam o repositório com Mockito. Os testes de integração usam MockMvc e H2.
