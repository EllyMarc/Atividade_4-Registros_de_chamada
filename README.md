# Atividade 4 - Registro de Chamadas

Aplicativo Android desenvolvido em Java para registro e gerenciamento de chamadas recebidas.

## Sobre o projeto

O Registro de Chamadas é um aplicativo que permite identificar e armazenar números de telefone que realizam chamadas recebidas, mantendo um histórico com a quantidade de ligações de cada número. O usuário também pode editar os nomes dos contatos e gerenciar os registros.\
[Assistir a demonstração](COLE_AQUI_O_LINK_DO_YOUTUBE)

## Funcionalidades

- Identificação de chamadas recebidas.
- Registro automático dos números que realizam chamadas.
- Contagem da quantidade de ligações por número.
- Exibição dos contatos e seus respectivos números.
- Cadastro e edição do nome dos contatos.
- Exclusão de registros.
- Armazenamento dos dados no banco de dados local.
- Exibição de imagem de perfil padrão para os contatos.

## Tecnologias utilizadas

- Java
- Android Studio
- XML
- Android SDK
- SQLite

## Estrutura do projeto

```text
Atividade4/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           └── res/
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

## Como executar

1. Clone este repositório.
2. Abra o projeto no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Execute o aplicativo em um dispositivo Android.
5. Autorize o aplicativo como identificador de chamadas quando solicitado.

## Desenvolvimento

Projeto desenvolvido como atividade acadêmica.

### Observação

Para que o registro automático funcione, é necessário que tenha tido ligações após a instalação do app.
