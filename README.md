# 🛡️ Auth_System_Java.bin

<p align="center">
  <img src="https://img.shields.io/badge/Status-OPERACIONAL-2ea44f?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Paradigma-POO-2ea44f?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Java-17+-black?style=for-the-badge&logo=java&logoColor=white" />
</p>

---

### 🖥️ Visão Geral do Sistema
> `[LOG]: Inicializando kernel de autenticação...`
> `[LOG]: Repositório de dados mapeado com sucesso.`

Este módulo Java é o motor de busca e validação de utilizadores de um sistema distribuído. Ele atua como o ponto de entrada (`Main`) para processar fluxos de login, interagindo com pacotes de dados (`DadosUsuario`) para garantir a integridade e segurança das informações.

### 🛠️ Especificações de Engenharia
O código foi estruturado seguindo as melhores práticas de **Backend**:
* **Separação de Camadas:** Utilização de classes de repositório (`SalvarUsuario`) para abstrair a lógica de acesso aos dados.
* **Segurança de Tipos:** Implementação estrita de Java Generics e Collections para gestão de contas.
* **Interatividade CLI:** Interface de terminal robusta utilizando a classe `Scanner` para entrada de dados em tempo real.

### 🏗️ Arquitetura de Classes
1. **DadosUsuario.ContasUsuarios:** Definição da entidade e atributos do utilizador.
2. **DadosUsuario.SalvarUsuario:** Camada de persistência/repositório que gere o estado das contas.
3. **Main:** Classe orquestradora que executa o fluxo de verificação de existência de registos.

### 🎓 Conceitos Aplicados
* **Encapsulamento:** Proteção do estado dos objetos.
* **Lógica de Predicados:** Validação eficiente de strings em coleções.
* **Modularidade:** Organização por pacotes para facilitar a manutenção futura.

---

### 🚀 Executar_Módulo
```bash
# Compilar o sistema
javac Main.java

# Executar a lógica de autenticação
java Main
