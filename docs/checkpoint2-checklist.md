# Checklist do Check Point 2

Base de comparacao: `Check Point 2.pdf`.

## Requisitos tecnicos do PDF

### 1. Encapsulamento

Status: Atendido

- Todos os atributos das classes de dominio estao `private`.
- O codigo legado com campos `public` foi eliminado.

### 2. Heranca

Status: Atendido

- `Veiculo` virou a classe base.
- `Caminhao` e `Moto` herdam de `Veiculo`.
- A duplicacao de `placa` e `capacidade` deixou de existir.

### 3. Associacao

Status: Atendido

- `Rota` associa `Pacote` com `Veiculo`.
- A rota nao ficou presa a `Caminhao`; qualquer subclasse de `Veiculo` pode ser usada.

### 4. Construtores

Status: Atendido

- `Veiculo`, `Caminhao`, `Moto`, `Pacote` e `Rota` exigem dados validos no construtor.
- O objeto nao nasce em estado invalido.

### 5. Documentacao e Clean Code

Status: Atendido

- Classes e atributos receberam nomes claros.
- O projeto foi organizado em pacotes.
- Ha `README` com instrucoes de execucao e entrega.
- O dominio ganhou um `enum` para status do pacote, evitando texto solto.

## Falhas do codigo legado corrigidas

1. Nomes ruins: corrigido.
2. Dados expostos com `public`: corrigido.
3. Codigo duplicado sem heranca: corrigido.
4. Associacao engessada em `Rota`: corrigido.

## Itens de entrega fora do codigo

### 1. Novo repositorio GitHub

Status: Nao comprovado neste diretorio.

Observacao: o PDF pede a criacao de um novo repositorio do GitHub, mas isso nao pode ser validado apenas pelos arquivos locais.

### 2. Exportacao do Astah

Status: Pendente de anexar

Observacao: o PDF pede exportar o diagrama do Astah em PNG e enviar junto com o projeto. A pasta `docs/astah` foi preparada para receber esse arquivo.
