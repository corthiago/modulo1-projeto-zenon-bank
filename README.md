# 🏦 Zenón Bank - Projeto Prático: Fundamentos Java

Bem-vindo ao repositório base do projeto prático da disciplina de Fundamentos Java. Este projeto simula o backend de uma fintech fictícia, o **Zenón Bank**, onde você aplicará conceitos desde manipulação de tipos básicos até processamento de alta performance e concorrência.

## 📋 Sobre o Projeto

O objetivo é consolidar os conhecimentos adquiridos em aula através de um cenário realista. Você lidará com:
* Modelagem de dados com **Records**.
* API de Collections e Streams.
* Manipulação de I/O de arquivos grandes.
* Tratamento de Exceções.
* Integração com Banco de Dados.
* Concorrência e Paralelismo.

## Ingestão de dados

O projeto processará um arquivo de uma empresa real com mais de **6 milhões de linhas**. Baixe os arquivos reais através dos links abaixo e salve na pasta **zenon-fraud-detector/data**.

### Sobre o arquivo **PS_20174392719_1491204439457_log.csv**:
É o arquivo principal de log de transaçoes (+6 milhões de linhas | aproximadamente 500MB). Baixe o .zip através do link e descompacte na pasta /data indicada acima.

Link: https://www.kaggle.com/datasets/ealaxi/paysim1

Paysim synthetic dataset of mobile money transactions. Each step represents an hour of simulation. This dataset is scaled down 1/4 of the original dataset which is presented in the paper "PaySim: A financial mobile money simulator for fraud detection".

### Sobre o aquivo **paysim_with_bad_data.csv**
Link: https://gist.githubusercontent.com/alexandreaquiles/5b78c8ce49699b69e40ea248d560ff86/raw/635b63fede16b07bbf7bfa4735fd6f6e89e40fb2/paysim_with_bad_data.csv

Uma pequena parte do arquivo pricipal com alguns campos inválidos para testar como o projeto trata campos inválidos.

### Sobre o arquivo

## 📦 Requisitos

* **Git e GitHub**: para controle de versões e portifólio de repositórios.
* **Java JDK**: 25 (LTS).
* **IDE**: IntelliJ IDEA ou Eclipse.
* **Docker e Docker Compose**: Para a tarefa de Banco de Dados.
