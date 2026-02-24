# 🧩 BuildPipeline Refactoring Kata – TP2
**Autor:** Diego Cruz  
**Branch:** `refatoracao-TP1`  
**Repositório base:** [Emily Bache - BuildPipeline Refactoring Kata](https://github.com/emilybache/BuildPipeline-Refactoring-Kata)

---

## 🚀 Objetivo
Refatorar o código legado da pipeline de build e deploy, aplicando boas práticas de engenharia de software e testes automatizados, sem alterar o comportamento original.

---

## 🛠️ Principais Melhorias
- Separação de responsabilidades em classes específicas:
    - `TestAction` → executa testes
    - `DeployAction` → realiza deploy
    - `EmailAction` → envia notificações
- Simplificação da classe `Pipeline` (apenas conduz as ações).
- Tratamento de exceções específico e mensagens de log claras.
- Criação e atualização de testes com **JUnit 5** e **Mockito**.
- Atualização do projeto para **Java 21**.

---

## ✅ Estrutura Final  

```
src/
├── main/java/org/sammancoaching/pipeline/
│ ├── Pipeline.java
│ ├── actions/
│ │ ├── TestAction.java
│ │ ├── DeployAction.java
│ │ └── EmailAction.java
│ └── exceptions/
│ ├── TestFailedException.java
│ ├── DeployFailedException.java
│ └── EmailNotificationException.java
└── test/java/org/sammancoaching/PipelineTest.java
```
## 🧪 Testes
Rodar testes:
```bash
mvn clean test

