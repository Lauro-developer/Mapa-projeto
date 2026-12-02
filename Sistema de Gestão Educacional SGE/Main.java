
import java.util.Scanner;
import src.model.Administrador;
import src.model.Aluno;
import src.model.Avaliacao;
import src.model.Curso;
import src.model.CursoEAD;
import src.model.CursoPresencial;
import src.model.Professor;

public class Main {
    public static void main(String[] args) {

        Aluno primeiroAluno = new Aluno();
        primeiroAluno.setNome("Lauro Luiz");
        primeiroAluno.setMatricula(1057352);
        primeiroAluno.setCurso("Analise e Desenvolvimento de Sistemas");
        primeiroAluno.setLogin("Lauro@braido");
        primeiroAluno.setSenha("12345678");

        Professor professor1 = new Professor();
        professor1.setNome("Jorge Allonso");
        professor1.setEspecialidade("Desenvolvedor Full Stack");
        professor1.setRegistro(241085);
        professor1.setLogin("jorge@Allonso");
        professor1.setSenha("1234554321");

        Curso curso_1 = new Curso();
        curso_1.setNome("Desenvolvimento Web para mobile");
        curso_1.setCargaHoraria(233);
        curso_1.setCodigo(23560198);

        System.out.println("\nALUNO: " + primeiroAluno.getNome() + "\nMatricula: " + primeiroAluno.getMatricula()
                + "\nMatriculado no curso de: " + primeiroAluno.getCurso() + "\n");

        System.out.println("\nPROFESSOR: " + professor1.getNome() + "\nRegistro: " + professor1.getRegistro()
                + "\nEspecialidade: " + professor1.getEspecialidade() + "\n");

        System.out.println("\nCURSO: " + curso_1.getNome() + "\nCodigo do Curso: " + curso_1.getCodigo()
                + "\nCurso com: " + curso_1.getCargaHoraria() + " horas \n");

        Turma turma1 = new Turma();
        turma1.adicionarAluno(primeiroAluno);
        turma1.setProfessor(professor1);
        turma1.setCurso(curso_1);
        turma1.setCodigo(12563086);
        turma1.exibirResumo();

        Avaliacao av1 = new Avaliacao();
        av1.atribuirNota(10);
        av1.setDescricao("Prova de portugues, cabaritou");
        primeiroAluno.adicionarAvaliacao(av1);

        System.out.println("Nota da avaliacao: " + av1.getNota());
        System.out.println("Descricao da avaliacao: " + av1.getDescricao());
        System.out.println("Quantidade de avaliacaoes que o aluno tem: " + primeiroAluno.getAvaliacoes().size());

        CursoPresencial curso1 = new CursoPresencial();
        CursoEAD curso2 = new CursoEAD();

        curso1.setNome("Back-end em java com I.A");
        curso1.setCargaHoraria(233);
        curso1.setCodigo(23560198);
        curso1.setSalaDeAula("Sala 034");
        curso1.detalharCurso();

        curso2.setNome("Desenvolvimento Web para mobile");
        curso2.setCargaHoraria(300);
        curso2.setCodigo(4087654);
        curso2.setPlataformaVirtual("Studeo");
        curso2.detalharCurso();

        primeiroAluno.autenticar("Lauro Luiz", "12345");
        professor1.autenticar("euEuEU", "123");

        primeiroAluno.autenticar("Lauro@braido", "12345678");
        professor1.autenticar("jorge@Allonso", "1234554321");

        Administrador administrador = new Administrador();
        administrador.setLogin("administrador@123");
        administrador.setSenha("12345678910");
        administrador.autenticar("administrador@123", "12345678910");

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("1 - Relatório de Aluno");
            System.out.println("2 - Relatório de Professor");
            System.out.println("3 - Relatório de Curso");
            System.out.println("4 - Sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    primeiroAluno.gerarRelatorio();
                    break;
                case 2:
                    professor1.gerarRelatorio();
                    break;
                case 3:
                    curso_1.gerarRelatorio();
                    break;
                case 4:
                    System.out.println("Saindo do Gerador de Relátorio");
                    break;
                default:
                    System.out.println("Opcao invalida, tente novamente");
            }
        }
    }
}
