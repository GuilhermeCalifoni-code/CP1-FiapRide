# FiapRide — Java Fleet Management Refactoring

> Academic exercise · Object-oriented programming, encapsulation and domain rules.

## 🎯 Sobre o Projeto
Este projeto faz parte da avaliação (CP 1) da disciplina de Programação Orientada a Objetos. A missão foi realizar a refatoração de um código legado do sistema de gestão de veículos do aplicativo FiapRide, corrigindo falhas arquiteturais e aplicando boas práticas de Engenharia de Software.

## 🛠️ Tecnologias e Ferramentas
* **Linguagem:** Java
* **Modelagem:** Astah UML
* **Versionamento:** Git & GitHub
* **IDE:** IntelliJ

## 🔄 O que foi refatorado (Clean Code & OO)?
O código original entregue pelo "estagiário" possuía falhas críticas de segurança e não seguia os padrões da linguagem. As seguintes melhorias foram implementadas:

* **Clean Code:** Padronização da nomenclatura da classe para `veiculos` e alteração dos atributos vagos para nomes descritivos e com tipos corretos (`dono`, `placa`, `gasolina`).
* **Encapsulamento:** Proteção rigorosa do estado do objeto, alterando a visibilidade dos atributos de `public` para `private`. Foram criados os métodos de acesso (Getters e Setters) adequados.
* **Regras de Negócio (Comportamentos):** Os métodos genéricos de soma e subtração foram transformados em ações reais do domínio (`abastecer` e `consumir`). Foram incluídas travas de segurança (validações com `if`) para impedir que o veículo fique com combustível negativo ou tente realizar viagens sem saldo suficiente no tanque.

## 🚀 Como executar os testes
1. Clone este repositório na sua máquina local.
2. Abra o projeto na sua IDE de preferência (Eclipse, IntelliJ, VS Code).
3. Navegue até o pacote `br.com.fiapride.main` e execute o arquivo `principal.java`.
4. O console exibirá a simulação do sistema, demonstrando as blindagens de segurança em ação (bloqueando dados inválidos) e o status final do veículo.

## 👤 Autor
* **Guilherme Califoni** - RM: RM 565157
