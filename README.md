#  Lista Telefônica (Agenda de Contatos) em Java

Aplicação de console em Java para gerenciar uma agenda de contatos, com persistência automática em arquivo de texto.

##  Funcionalidades

- **Adicionar** contato (nome, telefone, email)
- **Listar** todos os contatos (ordenados alfabeticamente por nome)
- **Buscar** contato de forma parcial (por nome ou telefone)
- **Editar** telefone e/ou email de um contato existente
- **Remover** contato pelo nome
- **Persistência automática** em arquivo (`contatos.txt`) — os dados são salvos a cada alteração e carregados automaticamente ao iniciar o programa

## Estrutura do projeto

```
ListaTelefonica/
├── app/
│   └── TesteAgenda.java   # Menu interativo (Scanner) — ponto de entrada do programa
└── modelo/
    ├── Contato.java        # Representa um contato individual
    └── Agenda.java         # Gerencia a coleção de contatos (CRUD + persistência)
```

O projeto segue uma separação entre **lógica de domínio** (`modelo`) e **interface com o usuário** (`app`): a classe `Agenda` não conhece o `Scanner` nem o menu, e pode ser reaproveitada em qualquer outro tipo de interface (gráfica, web, etc.) sem alterações.

## Como compilar e executar

A partir da pasta raiz do projeto:

```bash
javac app/TesteAgenda.java modelo/Agenda.java modelo/Contato.java
java app.TesteAgenda
```

## Exemplo de uso

```
1-adicionar 2-listar 3-Buscar 4-editar 5-remover 0-sair
1
nome: Maria Souza
telefone: 85999998888
email: maria@gmail.com
1-adicionar 2-listar 3-Buscar 4-editar 5-remover 0-sair
2
Contato [nome=Maria Souza, telefone=85999998888, email=maria@gmail.com]
```

## Formato de armazenamento

Os contatos são salvos em `contatos.txt`, um por linha, com os campos separados por `;`:

```
Maria Souza;85999998888;maria@gmail.com
```

##  Possíveis melhorias futuras

- Suportar campos com `;` sem quebrar a leitura (ex.: usar outro separador ou formato JSON)
- Interface gráfica (JavaFX)
- Validação de formato de telefone/email
