
public class Aluno {
    private String nome;
    private String matricula;
    private double nota1, nota2, nota3;

    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = 0;
        this.nota2 = 0;
        this.nota3 = 0;
    }

    public Aluno() {
        this.nome = "Sem Nome";
        this.matricula = "000";
        this.nota1 = 0;
        this.nota2 = 0;
        this.nota3 = 0;
    }

    public String getNome() {
        return nome;
    }

    public void lancarNotas(double n1, double n2, double n3) {
        this.nota1 = n1;
        this.nota2 = n2;
        this.nota3 = n3;
    }

    public double calcularMedia() {
        double media = ((nota1 + nota2 + nota3) / 3);
        return media;
    }

    public String verificarSituacao() {
        double media = calcularMedia();
        if (media >= 6) {
            return "APROVADO";
        } else if (media >= 4 && media < 6) {
            return "RECUPERAÇÃO";
        } else {
            return "REPROVADO";
        }
    }

    public void exibirBoletim() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Matricula: " + this.matricula);
        System.out.printf("Nota 1: %.2f%n", this.nota1);
        System.out.printf("Nota 2: %.2f%n", this.nota2);
        System.out.printf("Nota 3: %.2f%n", this.nota3);
        System.out.printf("Media: %.2f%n", calcularMedia());
        System.out.println("Situação: " + verificarSituacao());

    }
}
