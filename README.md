# Cadastro de Clientes (Java)

Sistema de cadastro de clientes em Java, executado pelo terminal. Projeto de estudo para praticar Programação Orientada a Objetos e organização de código em camadas.

## Funcionalidades

- Cadastrar clientes (nome, CPF, e-mail e telefone)
- Listar os clientes cadastrados
- Menu interativo que se repete até o usuário escolher sair

## Tecnologias

- Java 21
- Eclipse IDE

## Estrutura do projeto

- `entities`: classe `Cliente`, que representa os dados de um cliente
- `services`: classe `ClienteService`, que guarda a lista e executa as operações (cadastrar e listar)
- `application`: classe `Program`, que cuida do menu e da interação com o usuário

## Como executar

1. Clone o repositório
2. No Eclipse, crie um projeto Java novo (*File → New → Java Project*)
3. Copie a pasta `src` do repositório para dentro do projeto
4. Execute a classe `Program.java`

## Exemplo de uso

```
1 - Cadastrar cliente
2 - Listar clientes
0 - Sair
Escolha: 1
Nome: Ana Lima
CPF: 11122233344
Email: ana@email.com
Telefone: (11) 90000-0001
1 - Cadastrar cliente
2 - Listar clientes
0 - Sair
Escolha: 2
Nome: Ana Lima, CPF: 11122233344, Email: ana@email.com, Telefone: (11) 90000-0001
1 - Cadastrar cliente
2 - Listar clientes
0 - Sair
Escolha: 7
Opção inválida.
1 - Cadastrar cliente
2 - Listar clientes
0 - Sair
Escolha: 0
Encerrando...
```

## Próximos passos

- [ ] Validar os dados (CPF com 11 dígitos, e-mail com @)
- [ ] Impedir cadastro de CPF repetido
- [ ] Buscar cliente por CPF
- [ ] Salvar os dados em arquivo
- [ ] Testes unitários com JUnit

## Aprendizados

- Separar as regras de negócio em uma classe própria (`ClienteService`), para que o `Program`, que cuida do menu, não precise mudar quando uma regra mudar.
- Dividir as responsabilidades: o `ClienteService` guarda e entrega os dados, e o `Program` conversa com o usuário.
- Usar `String` para CPF e telefone, porque são identificadores e não valores de cálculo, e assim os zeros à esquerda são preservados.
- Organizar o projeto em pacotes (`entities`, `services` e `application`) para deixar o código mais legível.
- Criar um menu com `do-while`, que se repete até o usuário escolher sair.

## Autora

Carolina Feliciano de Souza (www.linkedin.com/in/carolina-feliciano-52b635142)
