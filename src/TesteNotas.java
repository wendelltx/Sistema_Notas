import java.util.Scanner;

public class TesteNotas {

    public static void main(String[] args) {
        Aluno a1 = new Aluno("Carlos", "123");
        Aluno a2 = new Aluno("Ana", "456");
        Aluno a3 = new Aluno();

        GerenciadorTurma sala = new GerenciadorTurma("3º Ano A");

        a3.lancarNotas(0, 0, 0); 
        sala.cadastrarAluno(a1);
        sala.cadastrarAluno(a2);
        sala.cadastrarAluno(a3);

        int selecao;
        Scanner ler = new Scanner(System.in);

        do {
            System.out.println("\n===== SISTEMA DE NOTAS 3º Ano A =====");
            System.out.println("1 - Emitir boletins de todos os alunos");
            System.out.println("2 - Exibir quantidade de alunos aprovados");
            System.out.println("3 - Exibir aluno com maior média");
            System.out.println("4 - Lançar notas para um aluno pelo índice");
            System.out.println("0 - Sair do sistema");
            System.out.print("Escolha uma opção: ");
            selecao = ler.nextInt();

            switch (selecao) {
                case 1:
                    sala.emitirBoletins();
                    break;
                case 2:
                    System.out.println("Quantidade de aprovados: " + sala.contarAprovados());
                    break;
                case 3:
                    sala.exibirMaiorMedia();
                    break;
                case 4:
                    System.out.print("Digite o índice do aluno (0, 1 ou 2): ");
                    int indice = ler.nextInt();
                    
                    Aluno aluno = sala.getAluno(indice);
                    
                    if (aluno != null) {
                        System.out.print("Digite a primeira nota: ");
                        double n1 = ler.nextDouble();
                        System.out.print("Digite a segunda nota: ");
                        double n2 = ler.nextDouble();
                        System.out.print("Digite a terceira nota: ");
                        double n3 = ler.nextDouble();
                        
                        aluno.lancarNotas(n1, n2, n3);
                        System.out.println("\n--- Boletim Atualizado ---");
                        aluno.exibirBoletim();
                    } else {
                        System.out.println("Aluno não encontrado no índice informado.");
                    }
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (selecao != 0);
    }
}
