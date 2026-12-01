# Cadastro de Alunos — Grupo 3

![Java](https://img.shields.io/badge/Java-17%2B-orange) ![Interface](https://img.shields.io/badge/Interface-Swing-blue) ![Dados](https://img.shields.io/badge/Dados-CSV-green)

## Sobre o projeto

Sistema desktop de gerenciamento de alunos, desenvolvido como projeto acadêmico do curso de Análise e Desenvolvimento de Sistemas (ADS) da Fatec Carapicuíba. O objetivo é aplicar operações CRUD, interfaces gráficas e persistência de dados em arquivos CSV.

## Interface do Sistema

O sistema possui uma interface gráfica desenvolvida
com Java Swing, permitindo o gerenciamento de alunos
de maneira simples e intuitiva.

![Interface do CRUD de Alunos](screenshot.png)


## Funcionalidades

- Cadastrar, listar, atualizar e remover alunos.
- Pesquisar registros e ordenar a tabela.
- Popular o arquivo com 50 alunos fictícios a cada acionamento, com matrículas únicas.
- Salvar os registros em CSV.

## Campos do cadastro

| Campo | Exemplo |
| --- | --- |
| Nome | Lucas Silva |
| Idade | 22 |
| Curso | Engenharia |
| Matrícula | 202312345 |

## Tecnologias

- Java (JDK 17 ou superior recomendado)
- Java Swing e JTable
- Arquivos CSV

## Estrutura do projeto

```text
CrudMenuCsv.java  # Interface e operações CRUD
CsvPopulator.java # Geração de registros fictícios
alunos.csv        # Gerado durante a execução
README.md         # Documentação
```

## Como executar

Baixe ou clone o repositório, abra a pasta no VS Code e execute no terminal:

```bash
javac -encoding UTF-8 CrudMenuCsv.java CsvPopulator.java
java CrudMenuCsv
```

Não são necessárias bibliotecas externas. Clique em **Popular (50)** para gerar os registros de demonstração. Selecione uma linha para atualizar ou remover um aluno. Não utilize vírgulas nos campos.

## Desenvolvedores — Grupo 3

- Bruno Alves Ferreira
- Lucas Yoshiharu Carvalho Misugui
- Paulo Marcelo Vieira de Carvalho
- Pedro Henrique Gonçalves Mendes
- Renan Pietro Teixeira de Farias Santos

## Contexto acadêmico

Projeto desenvolvido para fins educacionais, com dados fictícios para demonstração.
