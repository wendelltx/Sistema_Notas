# Sistema de Notas (SistemaNotas)

Este projeto foi desenvolvido como parte de uma atividade prática da disciplina de Programação Orientada a Objetos (POO). O sistema permite o gerenciamento de notas de alunos em uma turma, realizando cálculos de médias, verificação de aprovação e emissão de boletins.

## 🚀 Tecnologias Utilizadas
* **Linguagem:** Java 21
* **IDE:** Eclipse IDE

## 🛠️ Como Executar o Projeto
Para compilar e rodar o projeto diretamente pelo console, siga os passos abaixo:

1. Abra o terminal ou prompt de comando.
2. Navegue até a pasta `src` do projeto.
3. Compile as classes com o comando:
   ```bash
   javac *.java
   ```
4. Execute o sistema com o comando:
   ```bash
   java TesteNotas
   ```

## 📋 Descrição das Classes
O projeto está estruturado em três classes principais:

* **`Aluno`**: Responsável por armazenar os dados individuais de cada estudante (nome, matrícula e três notas bimestrais). Contém métodos para calcular a média aritmética e verificar a situação final (Aprovado, Recuperação ou Reprovado).
* **`GerenciadorTurma`**: Gerencia um conjunto fixo de até 4 alunos utilizando um array. É responsável por cadastrar alunos, emitir boletins de toda a turma e identificar o aluno com a maior média.
* **`TesteNotas`**: Classe de entrada do sistema. Contém o menu interativo (`do-while` e `switch`) que permite ao usuário interagir com as funcionalidades do sistema.

### 5. Identificação do Aluno
* **Nome:** Wendell Henrique Teixeira
* **Turma:** Informática 2º Período - CEFET-MG
* **Professor:** MSc Rodrigo de Lima Cunha
