# Endpoint Inventory (Java)

[![CI](https://github.com/juanloiola/endpoint-inventory-java/actions/workflows/ci.yml/badge.svg)](https://github.com/juanloiola/endpoint-inventory-java/actions/workflows/ci.yml)

Projeto de estudo: inventário de dispositivos (notebooks, desktops, celulares)
em linha de comando, com cadastro, listagem, busca, remoção e persistência em
arquivo CSV. Java puro, sem framework — o objetivo é praticar orientação a
objetos e coleções antes de partir para Spring.

A ideia vem do suporte: saber qual equipamento está com quem, com qual sistema
e em qual status, sem depender de planilha solta.

## Como executar

Requer JDK 11+.

```bash
javac -d out src/*.java
java -cp out Main add PAT-001 notebook juan Windows11 ativo
java -cp out Main add PAT-002 desktop maria Ubuntu24 ativo
java -cp out Main list
java -cp out Main search maria
java -cp out Main remove PAT-001
```

Os dados são salvos em `inventario.csv` na pasta atual. Patrimônio duplicado é
rejeitado.

## Estrutura

- `src/Device.java` — modelo do dispositivo e conversão para/de CSV
- `src/Inventory.java` — regras (duplicidade, busca) e leitura/escrita do CSV
- `src/Main.java` — interface de linha de comando

## O que pratiquei

- Classes, encapsulamento e `toString`
- `List` e Streams (`filter`, `anyMatch`, `removeIf`)
- Leitura e escrita de arquivos com `java.nio.file`

## Próximos passos

- [ ] Testes com JUnit
- [ ] Trocar o CSV por SQLite/PostgreSQL via JDBC
- [ ] API REST com Spring Boot
