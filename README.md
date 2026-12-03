# Biblioteca Fácil

Sistema acadêmico de gerenciamento de biblioteca em Java Web.

## Tecnologias
- Java 17
- Maven (WAR)
- Jakarta Servlet 6 / JSP 3.1 (Tomcat 10.1)
- MySQL 8+
- JSP + JSTL, HTML e CSS

## Funcionalidades
- Painel com indicadores
- Cadastro, listagem, edição e exclusão de livros
- Cadastro, listagem, edição e exclusão de usuários
- Registro de empréstimos com validação de disponibilidade
- Devolução de empréstimos com atualização do estoque
- Validação de dados e mensagens de erro
- Separação em model, dao, service, servlet e interfaces

## 1. Banco de dados
Execute `database/schema.sql` no MySQL. O script cria o banco `biblioteca_facil` e as tabelas.

## 2. Configuração de conexão
A aplicação lê estas variáveis de ambiente:
- `DB_URL` (padrão: `jdbc:mysql://localhost:3306/biblioteca_facil?serverTimezone=America/Sao_Paulo&useSSL=false`)
- `DB_USER` (padrão: `root`)
- `DB_PASSWORD` (padrão vazio)

Configure usuário e senha de acordo com seu MySQL. Não publique credenciais reais no GitHub.

Linux/macOS, exemplo:
```bash
export DB_URL='jdbc:mysql://localhost:3306/biblioteca_facil?serverTimezone=America/Sao_Paulo&useSSL=false'
export DB_USER='biblioteca_user'
export DB_PASSWORD='SUA_SENHA_LOCAL'
```

## 3. Executar
Na pasta do projeto:
```bash
mvn clean package
```
O WAR será gerado em `target/biblioteca-facil.war`. Copie-o para `TOMCAT_HOME/webapps/` ou importe o projeto Maven no Eclipse e execute no Tomcat 10.1.

Acesse: `http://localhost:8080/biblioteca-facil/`

## 4. Dados iniciais
Cadastre livros e usuários pela interface. Não há dados fictícios inseridos automaticamente.

## Observações
- A exclusão de livros/usuários vinculados a empréstimos é bloqueada pelo banco e tratada pela aplicação.
- A quantidade disponível é atualizada dentro de transações no cadastro e na devolução de empréstimos.
- O projeto é uma base acadêmica. Antes de uso real, acrescente autenticação, autorização, proteção CSRF, paginação e logs.
# BibliotecaF-cilP3
