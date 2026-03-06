# 💳 Simple Bank Account System

Pequeno sistema bancário desenvolvido em **Java** com foco na **modelagem de domínio**, **validação de regras de negócio** e **boas práticas de orientação a objetos**.

O projeto simula a criação de uma conta bancária, permitindo realizar **operações de saque com validação de saldo e limite**, garantindo consistência nas regras do sistema.

Este projeto foi desenvolvido com objetivo educacional para praticar **design de classes, encapsulamento, validação de dados e organização de pacotes**.

---

# 🚀 Funcionalidades

- Criação de conta bancária
- Definição de saldo inicial
- Definição de limite máximo de saque
- Operação de saque
- Validação de regras de negócio
- Tratamento de exceções

---

# 🧠 Conceitos de Programação Aplicados

Este projeto aplica diversos conceitos importantes de **Programação Orientada a Objetos**:

- Encapsulamento
- Modelagem de domínio
- Separação de responsabilidades
- Validação de dados na camada de domínio
- Uso de **Records (Java)**
- Tratamento de exceções com `IllegalArgumentException`
- Organização em **packages**

---

# 📂 Estrutura do Projeto

```

SistemaBancario
│
├── application
│   └── App.java
│
├── model
│   └── entities
│       ├── Conta.java
│       ├── Saldo.java
│       └── LimiteSaque.java
│
├── controller
├── services
├── exception
│
├── util
│
└── view

```

### 📌 application
Contém a classe principal responsável pela execução do programa.

### 📌 entities
Representa as **entidades do domínio bancário**, como conta, saldo e limite de saque.

### 📌 util / services / controller / view
Estrutura preparada para futura expansão seguindo uma organização próxima de **MVC / arquitetura em camadas**.

---

# 🏦 Regras de Negócio

O sistema aplica algumas regras importantes:

### ✔ Saldo inicial não pode ser negativo
Implementado na classe:

```

Saldo.java

```

Caso o valor seja inválido:

```

IllegalArgumentException

```

---

### ✔ Limite de saque não pode ser negativo

Implementado na classe:

```

LimiteSaque.java

```

---

### ✔ Depósito deve ser maior que zero

```

if(valor <= 0.0)
throw new IllegalArgumentException("Depósito inválido!");

```

---

### ✔ Saque respeita limite da conta

```

if(valor > limiteSaque.limite())

```

---

### ✔ Saque respeita saldo disponível

```

else if(saldo.valor() < valor)

```

---

# 📊 Fluxo do Programa

1️⃣ Usuário informa:

- Número da conta  
- Titular  
- Saldo inicial  
- Limite de saque  

2️⃣ O sistema cria a conta.

3️⃣ Usuário informa um valor de saque.

4️⃣ O sistema valida:

- limite de saque
- saldo disponível

5️⃣ Se válido → saque realizado  
6️⃣ Se inválido → exceção exibida

---

# 🧩 Exemplo de Execução

```

Entre com as informações da conta:

Número: 1001
Titular: Pedro
Saldo inicial: 1000.00
Limite de Saque: 500.00

Entre com um valor para saque: 200

Operação realizada com sucesso

```

---

# 🛠 Tecnologias Utilizadas

- **Java**
- **Java Records**
- **Programação Orientada a Objetos**
- **Tratamento de Exceções**

---

# 🎯 Objetivo do Projeto

Este projeto foi criado com fins de **aprendizado e prática**, com foco em:

- modelagem de classes
- organização de código
- aplicação de regras de domínio
- desenvolvimento de lógica segura

---

# 📌 Possíveis Melhorias Futuras

- Implementação de **depósitos via interface**
- Histórico de transações
- Interface gráfica
- Persistência em banco de dados
- Implementação completa de **MVC**
- Sistema de múltiplas contas

---

# 👨‍💻 Autor

**Pedro Augusto Ribeiro Ferreira**

Estudante de **Engenharia de Software** focado em desenvolvimento e boas práticas de programação.

---

⭐ Se este projeto foi útil ou interessante para você, considere deixar um **star** no repositório.
```
