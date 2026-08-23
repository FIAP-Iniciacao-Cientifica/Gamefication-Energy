# ⚡ Gamification Energy

> Um jogo competitivo e interativo que combina esforço físico e conhecimentos gerais utilizando Arduino e interface web.

---

# 📖 Sobre o Projeto

O **Gamification Energy** é um protótipo de uma instalação interativa desenvolvida para validar a mecânica de um jogo físico entre duas equipes.

Cada equipe deve gerar energia girando uma manivela (simulada neste protótipo por um botão), disputar desafios de conhecimentos gerais e roubar a energia do adversário até completar sua barra de energia.

O objetivo deste protótipo é validar toda a lógica do jogo antes da integração com o hardware (Arduino/ESP32).

---

# 🎮 Como Funciona

A partida acontece em quatro etapas:

### 1. Inicialização

O operador inicia uma nova partida pelo painel central.

### 2. Geração de Energia

As equipes **Verde** e **Vermelha** geram energia girando suas manivelas (no protótipo, clicando no botão correspondente).

Cada ciclo exige que ambas as equipes acumulem **10 pontos de energia**.

### 3. Evento de Conhecimento

Ao atingir os 10 pontos, a geração de energia é interrompida e uma pergunta aparece na tela.

Cada equipe deve responder entre duas alternativas.

**Resultado do desafio:**

* ✅ Apenas uma equipe acerta → ela vence o embate.
* ✅ Ambas acertam → vence quem respondeu mais rápido.
* ❌ Ambas erram → ninguém recebe bônus.

A equipe vencedora rouba toda a energia produzida pela equipe adversária naquele ciclo.

Exemplo:

* Verde: 10 pontos
* Vermelho: 10 pontos

Se o Verde vencer:

* Verde fica com **20 pontos**
* Vermelho volta para **0 pontos** naquele ciclo.

### 4. Vitória

A primeira equipe que atingir **100 pontos de energia** vence a partida.

Ao final:

* a barra de energia é completada;
* a vitória é exibida na tela;
* o placar geral do evento é atualizado.

---

# 🛠 Tecnologias Utilizadas

## Backend

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA

## Banco de Dados

* H2 Database (Em Memória)

## Frontend

* HTML5
* CSS3
* JavaScript (Fetch API)

---

# 📋 Pré-requisitos

É necessário possuir instalado:

* Java 17 (ou superior)

Para verificar:

```bash
java -version
```

Caso não possua o Java instalado, baixe.

---

# 🚀 Como Executar

## 1. Clonar o projeto

```bash
git clone https://github.com/FIAP-Iniciacao-Cientifica/Gamefication-Energy.git
```


---

## 2. Abrir o projeto

Abra um terminal na pasta onde está localizado o arquivo **pom.xml** (demo-back).

---

## 3. Executar o Backend

### Windows

```bash
mvnw.cmd spring-boot:run
```

### Linux / Mac

```bash
./mvnw spring-boot:run
```

Quando aparecer:

```
Started Application...
```

o servidor estará funcionando.

---

## 4. Abrir o Frontend

Basta abrir o arquivo:

```
index.html
```

em qualquer navegador moderno.

---

# 🗄 Banco de Dados

O projeto utiliza um banco H2 em memória.

As perguntas ficam armazenadas em:

```
src/main/resources/data.sql
```

Sempre que a aplicação é iniciada, o banco é recriado automaticamente.

---

## Console H2

Acesse:

```
http://localhost:8080/h2-console
```

Configuração:

| Campo    | Valor                 |
| -------- | --------------------- |
| JDBC URL | jdbc:h2:mem:energylab |
| Usuário  | sa                    |
| Senha    | *(em branco)*         |

---

# 📁 Estrutura do Projeto

```
energy-lab
│
├── src
│   ├── main
│   │   ├── java
│   │   ├── resources
│   │   │   ├── application.properties
│   │   │   └── data.sql
│   │   └── static
│   │       ├── index.html
│   │       ├── css
│   │       └── js
│
├── pom.xml
└── README.md
```

---

# 🎯 Objetivos do Protótipo

* Validar a lógica da partida
* Testar a máquina de estados
* Simular a comunicação com o hardware
* Balancear as regras do jogo
* Preparar a futura integração com Arduino/ESP32

---

# 🔮 Próximas Etapas

* Integração com Arduino
* Leitura das manivelas reais
* Controle das barras de LED
* Sistema de pontuação física
* Sons e efeitos visuais
* Ranking persistente

---

# 🤝 Contribuindo

Contribuições são bem-vindas!

Caso encontre algum problema ou tenha sugestões de melhoria, abra uma **Issue** ou envie um **Pull Request**.

---

# 📄 Licença

Este projeto foi desenvolvido para fins acadêmicos como protótipo de uma instalação física interativa utilizando Arduino, Spring Boot e tecnologias Web.
