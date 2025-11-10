import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== Cadastro de Aluno ===");

        // 1. Criar objeto ClasseSecundaria usando o construtor
        System.out.print("Digite o nome do aluno: ");
        String nome = entrada.nextLine();

        System.out.print("Digite a idade do aluno: ");
        int idade = entrada.nextInt();
        entrada.nextLine(); // limpar o buffer

        System.out.print("Digite o curso do aluno: ");
        String curso = entrada.nextLine();

        ClasseSecundaria aluno1 = new ClasseSecundaria(nome, idade, curso);

        // Exibir se o aluno é maior de idade ou não
        System.out.println("\n--- Verificação de Maioridade ---");
        System.out.println(aluno1.verificarMaioridade());

        // Chamar o matricular()
        System.out.println("\n--- Matrícula ---");
        aluno1.matricular();

        // Cadastrar as notas com cadastrarNotas(...)
        System.out.println("\n--- Cadastro de Notas ---");
        System.out.print("Digite a primeira nota: ");
        double nota1 = entrada.nextDouble();
        System.out.print("Digite a segunda nota: ");
        double nota2 = entrada.nextDouble();

        aluno1.cadastrarNotas(nota1, nota2);

        // Exibir as informações com exibirInformacoes()
        System.out.println("\n--- Informações do Aluno ---");
        aluno1.exibirInformacoes();

        // Mostrar a média e verificar se o aluno foi aprovado
        double media = aluno1.calcularMedia();
        if (media != -1.0) {
            System.out.println("Média final: " + media);
        }
        aluno1.verificarAprovacao();

        // Perguntar ao usuário se quer cancelar a matrícula
        System.out.println("\n--- Cancelamento de Matrícula ---");
        entrada.nextLine(); // limpar o buffer
        System.out.print("Deseja cancelar a matrícula? (s/n): ");
        String resposta = entrada.nextLine();

        if (resposta.equalsIgnoreCase("s")) {
            aluno1.cancelarMatricula();
            System.out.println("Matrícula do aluno foi cancelada com sucesso!");
            System.out.println("O aluno não está mais ativo no sistema.");
        } else {
            System.out.println("Matrícula mantida. O aluno continua ativo no sistema.");
        }

        // Exibir a situação final do aluno
        System.out.println("\n--- Situação Atualizada ---");
        aluno1.exibirInformacoes();

        entrada.close();
    }
}
