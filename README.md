# Gerenciador Tarefas

## Descrição do projeto:
Um aplicativo simples para gerenciar tarefas, os usuários podem adicionar, visualizar e excluir tarefas de sua lista pessoal.

## Funcionalidades do projeto
- Java 17 e Spring Boot 4.0.2
- Autenticação Stateless via JWT (Json Web Token) com biblioteca **JJWT 0.11.5**
- Persistência de dados com PostgreSQL e Spring Data JPA
- Validação de dados com Spring Validation

## Desafios e Soluções do projeto
1. **Migração e Compatibilidade de Versões**
- **Desafio**: O projeto foi desenvolvido utilizando Spring Boot 4.0.2, enquanto a maioria dos materiais de estudo ainda utiliza versões anteriores (3.1.3). Isso gerou diversos erros de dependência e mudanças em métodos depreciados.
- **Solução**: Realizei a migração manual dos pacotes para o ecossistema Jakarta EE e atualizei a sintaxe de componentes como o SecurityFilterChain e o Jwts.parserBuilder(), garantindo que a aplicação utilize os padrões de segurança mais recentes de 2026.

2. **Segurança Avançada com JWT**
- **Desafio**: Enfrentei o erro WeakKeyException ao tentar utilizar chaves de assinatura curtas com o algoritmo HS512.
- **Solução**: Aprofundei-me na especificação RFC 7518 para entender que o algoritmo exige chaves de pelo menos 512 bits. Implementei chaves de alta entropia e utilizei a classe Keys.hmacShaKeyFor() para garantir uma criptografia robusta.

3. **Arquitetura e Persistência**
- **Desafio**: Adaptação do banco de dados PostgreSQL para armazenar senhas criptografadas, que exigem mais espaço do que o padrão de muitas ferramentas.
- **Solução**: Ajustei o esquema das colunas de autenticação para 255 caracteres para suportar os hashes gerados pelo BCrypt e implementei o padrão DTO (Request/Response) para proteger a integridade das entidades.

4. **Query Derivation no Spring Data JPA**
- **Desafio**: Erros de inicialização do contexto do Spring devido à nomenclatura incorreta de métodos no Repository (ex: findAllByOrderBy...).
- **Solução**: Refatorei a camada de persistência para seguir rigorosamente a gramática de consultas do Spring Data, garantindo que a paginação e a ordenação por data de atualização funcionem de forma otimizada no servidor.

## O que aprendi no processo do projeto:
**Atualização e Migração de Frameworks**
- **Adaptação Tecnológica**: Desenvolvi a habilidade de migrar a lógica de projetos baseados em versões anteriores (Spring Boot 3) para a versão 4.0.2, garantindo compatibilidade com o ecossistema Jakarta EE.
- **Resolução de Conflitos de Dependência**: Aprendi a gerenciar o Maven para alinhar APIs modernas (JJWT 0.11.5) com as exigências de segurança do Spring Security atual.

**Segurança e Criptografia**
- **Entropia e Algoritmos**: Compreendi a necessidade técnica de chaves de alta entropia (512 bits) para o algoritmo HS512, superando erros de chaves fracas através do padrão RFC 7518.
- **Persistência Segura**: Implementei o armazenamento de senhas utilizando hashes BCrypt, ajustando a modelagem do banco de dados PostgreSQL para suportar a extensão desses dados (255 caracteres).

**Boas Práticas de Engenharia de Software**
- **Arquitetura Limpa**: Reforcei o uso de DTOs (Request/Response) para proteger a integridade das entidades do banco de dados e evitar o acoplamento excessivo.
* **Tratamento Global de Erros**: Implementei um manipulador centralizado de exceções para fornecer respostas HTTP claras e padronizadas, melhorando a experiência de consumo da API.

## Autor do projeto
Gabriel de Souza Conceição