
public class GerenciadorTurma {
    private String nomeTurma;
    private Aluno[] estudantes;
    private int contador = 0;

    public GerenciadorTurma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
        this.estudantes = new Aluno[4];
        this.contador = 0;
    }

    public int getContador() {
        return contador;
    }

    public Aluno getAluno(int indice) {
        if (indice >= 0 && indice < contador) {
            return estudantes[indice];
        }
        return null;
    }

    public void cadastrarAluno(Aluno a) {
        if (contador < 4) {
            estudantes[contador] = a;
            contador++;
        } else {
            System.out.println("Turma com capacidade máxima atingida.");
        }
    }

    public void emitirBoletins() {
        for (int i = 0; i < this.contador; i++) {
            this.estudantes[i].exibirBoletim();
        }
    }

    public int contarAprovados() {
        int qtdAprovados = 0;
        for (int i = 0; i < this.contador; i++) {
            if (estudantes[i].verificarSituacao().equals("APROVADO")) {
                qtdAprovados++;
            }
        }
        return qtdAprovados;
    }

    public void exibirMaiorMedia() {
        if (contador == 0)
            return;

        Aluno melhorAluno = estudantes[0];
        for (int i = 1; i < contador; i++) {
            if (estudantes[i].calcularMedia() > melhorAluno.calcularMedia()) {
                melhorAluno = estudantes[i];
            }
        }
        System.out.println("Aluno com maior média: " + melhorAluno.getNome());
        System.out.printf("Média: %.2f%n", melhorAluno.calcularMedia());
    }
}
