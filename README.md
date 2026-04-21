# FiapDelivery Refatorado

Projeto organizado para entrega do Check Point 2 de Java.

## Estrutura

- `src/br/com/fiapdelivery/model` -> classes de dominio refatoradas
- `src/br/com/fiapdelivery/app` -> classe `Principal` para demonstracao
- `docs/checkpoint2-checklist.md` -> comparacao entre o projeto e o PDF
- `docs/astah/README.md` -> orientacao para anexar a exportacao do Astah

## O que foi refatorado

- encapsulamento com atributos `private`
- heranca com a classe base `Veiculo`
- associacao flexivel em `Rota`, aceitando qualquer `Veiculo`
- construtores com validacao
- nomes claros e padronizados
- validacao de regras de negocio
- organizacao em pacotes Java

## Como executar

Pela IDE:

1. Abra o projeto.
2. Execute `br.com.fiapdelivery.app.Principal`.

Pelo terminal:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out br.com.fiapdelivery.app.Principal
```

## Entrega

O codigo cobre os requisitos tecnicos do enunciado. Ainda depende de voce anexar ao repositorio:

- o link do novo repositorio GitHub
- a imagem exportada do Astah em PNG
