# Selenium Java Course - Projeto Base

Este projeto foi criado para aulas iniciais de automação de testes com **Java + Selenium + TestNG**.

A ideia é que os alunos recebam a estrutura básica pronta e completem as classes principais durante as aulas.

## Tecnologias usadas

- Java 17
- Maven
- Selenium WebDriver
- TestNG
- WebDriverManager

## Estrutura do projeto

```text
selenium-java-course/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── core/
│   │       │   ├── BasePage.java
│   │       │   ├── DriverFactory.java
│   │       │   └── Environment.java
│   │       └── utils/
│   │           └── WaitHelper.java
│   └── test/
│       └── java/
│           ├── pages/
│           │   └── LoginPage.java
│           └── tests/
│               └── PrimeiroTeste.java
├── drivers/
├── screenshots/
├── pom.xml
├── testng.xml
└── README.md
```

## O que os alunos devem implementar

### 1. BasePage

Implementar métodos reutilizáveis como:

- `clicar(By locator)`
- `escrever(By locator, String texto)`
- `obterTexto(By locator)`
- `esperarElementoVisivel(By locator)`

### 2. LoginPage

Usar os métodos da `BasePage` para interagir com a tela de login.

### 3. PrimeiroTeste

Criar o primeiro teste automatizado:

1. Abrir a página de login
2. Preencher usuário
3. Preencher senha
4. Clicar no botão
5. Validar mensagem de sucesso

## Site usado no exemplo

https://practicetestautomation.com/practice-test-login/

Credenciais de teste:

```text
Usuário: student
Senha: Password123
```

## Como rodar

No terminal, dentro da pasta do projeto:

```bash
mvn test
```

Ou pelo Eclipse/IntelliJ, executando a classe:

```text
PrimeiroTeste.java
```

## Observação

A pasta `drivers/` foi criada caso a professora queira ensinar configuração manual do ChromeDriver.

Neste projeto, porém, já existe a dependência do **WebDriverManager**, que baixa/configura o driver automaticamente.
