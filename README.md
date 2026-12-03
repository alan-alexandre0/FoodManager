# FoodManager

Sistema de gerenciamento de produtos e pedidos desenvolvido em Java, com banco de dados MySQL e integração com a API pública ViaCEP.

## 1. Tecnologias utilizadas

- Java 26
- IntelliJ IDEA
- Maven
- MySQL
- JDBC
- Gson
- dotenv-java
- API ViaCEP

## 2. Funcionalidades do sistema

### Gerenciamento de produtos

- Cadastrar produtos.
- Listar produtos cadastrados.
- Atualizar informações dos produtos.
- Excluir produtos.

### Gerenciamento de pedidos

- Cadastrar pedidos.
- Listar pedidos.
- Atualizar pedidos.
- Excluir pedidos.
- Relacionar pedidos aos produtos cadastrados.
- Consultar endereço do cliente pelo CEP utilizando a API ViaCEP.

## 3. Requisitos para execução

Antes de executar o projeto, é necessário ter:

- Java JDK 26.
- MySQL Server.
- MySQL Workbench (recomendado).
- IntelliJ IDEA.
- Conexão com a internet para consultar a API ViaCEP.

O projeto utiliza Maven para carregar automaticamente as dependências.

## 4. Preparação do banco de dados

1. Abra o MySQL Workbench.
2. Conecte-se ao servidor MySQL.
3. Abra o arquivo `foodmanager.sql`, localizado na pasta principal do projeto.
4. Execute o script SQL.

O script cria o banco de dados `foodmanager`, as tabelas `produtos` e `pedidos` e o relacionamento entre elas.

## 5. Configuração da conexão

Na pasta principal do projeto existe o arquivo `.env.example`.

É necessário criar uma cópia desse arquivo com o nome `.env`.

### Windows (PowerShell)

Abra o terminal na pasta principal do projeto e execute:

```powershell
Copy-Item .env.example .env
```

### macOS e Linux

Abra o terminal na pasta principal do projeto e execute:

```bash
cp .env.example .env
```

Depois, abra o arquivo `.env` e configure os dados de acordo com o MySQL instalado no computador:

```properties
DB_URL=jdbc:mysql://localhost:3306/foodmanager
DB_USER=root
DB_PASSWORD=
```

Informe o usuário e a senha configurados no servidor MySQL.

A senha pode ficar vazia somente se o MySQL estiver configurado para aceitar conexões sem senha.

**Importante:** cada computador deverá utilizar sua própria configuração. O arquivo `.env` contém configurações locais e não deve ser compartilhado. O arquivo `.env.example` deve ser utilizado como modelo para criar a configuração em cada computador.

## 6. Como executar o projeto

1. Abra a pasta FoodManager na IntelliJ IDEA.
2. Aguarde o Maven carregar as dependências.
3. Confira se o arquivo `.env` está configurado corretamente.
4. Abra a classe `Main.java`.
5. Execute o método `main`.

O menu principal será apresentado:

```text
===== FOODMANAGER =====
1 - Produtos
2 - Pedidos
3 - Sair
```

## 7. Manual de utilização

### 7.1 Gerenciamento de produtos

No menu principal, escolha `1 - Produtos`.

O sistema apresentará as seguintes opções:

```text
===== MENU DE PRODUTOS =====
1 - Cadastrar produto
2 - Listar produtos
3 - Atualizar produto
4 - Excluir produto
5 - Voltar
```

**Cadastrar produto**

1. Escolha a opção 1.
2. Informe o nome do produto.
3. Informe a descrição.
4. Informe o preço.
5. Aguarde a confirmação do cadastro.

É possível cadastrar vários produtos, um após o outro.

Exemplo:

- Hambúrguer — R$ 25,90.
- Pizza — R$ 45,00.
- Suco de laranja — R$ 9,00.

**Listar produtos**

Escolha a opção 2 para visualizar os produtos cadastrados e seus respectivos IDs.

**Atualizar produto**

1. Escolha a opção 3.
2. Informe o ID do produto que deseja modificar.
3. Digite as novas informações solicitadas.
4. Verifique a confirmação da atualização.

**Excluir produto**

1. Escolha a opção 4.
2. Informe o ID do produto.
3. Verifique a confirmação da exclusão.

Observação: um produto relacionado a um pedido não pode ser excluído enquanto existir esse relacionamento no banco de dados.

### 7.2 Gerenciamento de pedidos

No menu principal, escolha `2 - Pedidos`.

O menu apresentará:

```text
===== MENU DE PEDIDOS =====
1 - Cadastrar pedido
2 - Listar pedidos
3 - Atualizar pedido
4 - Excluir pedido
5 - Voltar
```

**Cadastrar pedido**

1. Escolha a opção 1.
2. Informe o nome do cliente.
3. Informe o ID de um produto existente.
4. Informe a quantidade.
5. Digite o CEP do cliente.
6. Aguarde a consulta realizada pela API ViaCEP.
7. Confira o endereço encontrado e a confirmação do cadastro.

**Listar pedidos**

Escolha a opção 2 para visualizar os pedidos cadastrados.

A listagem apresenta informações como:

- ID do pedido.
- Nome do cliente.
- ID do produto.
- Quantidade.
- Status.
- CEP.
- Rua.
- Bairro.
- Cidade.
- Estado.

**Atualizar pedido**

1. Escolha a opção 3.
2. Informe o ID do pedido que deseja atualizar.
3. Digite o novo nome do cliente.
4. Informe o ID do produto.
5. Informe a nova quantidade.
6. Informe o novo status.
7. Digite o novo CEP.
8. Confira o endereço retornado pela API ViaCEP.
9. Aguarde a confirmação da atualização.

**Excluir pedido**

1. Escolha a opção 4.
2. Informe o ID do pedido que deseja excluir.
3. Aguarde a confirmação da exclusão.

É possível cadastrar, consultar, atualizar e excluir vários pedidos.

## 8. Integração com a API ViaCEP

O FoodManager utiliza a API pública ViaCEP para consultar endereços por meio do CEP informado pelo usuário.

A consulta acontece durante o cadastro e a atualização de pedidos.

Exemplo de CEP válido:

`01001000`

Endereço retornado:

- Rua: Praça da Sé.
- Bairro: Sé.
- Cidade: São Paulo.
- Estado: SP.

O sistema também realiza validações:

- CEP com formato inválido: apresenta mensagem de erro.
- CEP inexistente: informa que não foi encontrado.
- CEP válido: apresenta o endereço encontrado.

A consulta necessita de conexão com a internet.

Site oficial: https://viacep.com.br/

## 9. Solução de problemas comuns

### Erro: Unknown database 'foodmanager'

O banco de dados não foi encontrado.

**Solução:** execute o arquivo `foodmanager.sql` no MySQL Workbench.

### Erro: Communications link failure

O programa não conseguiu estabelecer conexão com o MySQL.

**Solução:** verifique se o serviço MySQL Server está iniciado e se a porta configurada está correta.

### Erro: CEP não encontrado

O CEP informado não foi localizado pela API.

**Solução:** confira os oito números digitados e tente novamente com um CEP válido.

### Erro ao consultar ViaCEP

Pode ocorrer por falta de conexão com a internet ou indisponibilidade temporária da API.

**Solução:** verifique a internet e tente novamente.

### Erro ao excluir produto

O produto pode estar relacionado a um pedido existente.

**Solução:** exclua primeiro os pedidos relacionados ao produto e depois tente excluir o produto.

### Problemas com a versão do Java

O projeto está configurado para Java 26.

**Solução:** confira se o JDK 26 está instalado e selecionado na configuração do projeto na IntelliJ IDEA.

## 10. Encerramento

Para finalizar o sistema, escolha:

`3 - Sair`

## 11. Informações adicionais

- Os IDs dos produtos e pedidos são gerados automaticamente pelo MySQL.
- Utilize os IDs apresentados nas listagens para atualizar ou excluir registros.
- Os pedidos dependem de produtos previamente cadastrados.
- Os dados ficam armazenados no banco MySQL.
- O projeto necessita de conexão com a internet para utilizar o ViaCEP.
- O arquivo `.env` deve ser configurado individualmente em cada computador.
- O Maven é responsável por carregar as dependências necessárias do projeto.

## 12. Projeto acadêmico