public class ClasseSecundaria {

    private String nome;
    private int idade;
    private String curso;
    private boolean matriculado;
    private double nota1;
    private double nota2;


    public ClasseSecundaria(String nome, int idade, String curso) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.matriculado = false; // não matriculado por padrão
        this.nota1 = 0.0;
        this.nota2 = 0.0;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }

    public boolean isMatriculado() {
        return matriculado;
    }
    public void setMatriculado(boolean matriculado) {
        this.matriculado = matriculado;
    }

    public double getNota1() {
        return nota1;
    }
    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }
    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    // Matricular
    public void matricular() {
        if (!this.matriculado) {
            this.matriculado = true;
            System.out.println("Aluno matriculado com sucesso!");
        } else {
            System.out.println("Aluno já está matriculado.");
        }
    }

    // Cancelar matrícula
    public void cancelarMatricula() {
        if (this.matriculado) {
            this.matriculado = false;
            System.out.println("Matrícula cancelada.");
        } else {
            System.out.println("Aluno já está com matrícula inativa.");
        }
    }

    // Verificar maior idade
    public String verificarMaioridade() {
        if (this.idade >= 18) {
            return "Aluno é maior de idade e pode participar de cursos noturnos.";
        } else {
            return "Aluno é menor de idade e não pode participar de cursos noturnos.";
        }
    }

    // Cadastrar notas
    public void cadastrarNotas(double n1, double n2) {
        this.nota1 = n1;
        this.nota2 = n2;
        System.out.println("Notas cadastradas com sucesso.");
    }

    // Calcular média
    public double calcularMedia() {
        if (this.nota1 == 0.0 && this.nota2 == 0.0) {
            System.out.println("Notas ainda não cadastradas.");
            return -1.0;
        }
        return (this.nota1 + this.nota2) / 2;
    }

    // Verificando aprovação
    public void verificarAprovacao() {
        double media = calcularMedia();
        if (media == -1.0) {
            System.out.println("Notas não cadastradas.");
        } else if (media >= 6.0) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
    }

    // exibirInformacoes()
    public void exibirInformacoes() {
        System.out.println("----- Informações do Aluno -----");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Curso: " + this.curso);
        System.out.println("Matrícula: " + (this.matriculado ? "Ativa" : "Inativa"));

        if (this.nota1 == 0.0 && this.nota2 == 0.0) {
            System.out.println("Notas: Não cadastradas");
            System.out.println("Média: N/A");
        } else {
            System.out.println("Nota 1: " + this.nota1);
            System.out.println("Nota 2: " + this.nota2);
            double media = calcularMedia();
            if (media != -1.0) {
                System.out.println("Média: " + media);
            }
        }
        System.out.println("--------------------------------");
    }
}

