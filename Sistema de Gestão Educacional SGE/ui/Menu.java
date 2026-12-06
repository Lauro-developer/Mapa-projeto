package ui;

import java.util.List;
import java.util.OptionalDouble;
import java.util.Scanner;
import model.Aluno;
import model.Avaliacao;
import model.Curso;
import model.CursoEAD;
import model.CursoPresencial;
import model.Professor;
import model.Relatorio;
import model.Turma;
import service.AlunoService;
import service.CursoService;
import service.ProfessorService;
import service.TurmaService;

/**
 * Camada de interface: só lê a entrada, chama os services e mostra o resultado.
 * As regras de negócio (validação, duplicidade, associações) ficam em model e service.
 */
public class Menu {

    private final AlunoService alunoService;
    private final ProfessorService professorService;
    private final CursoService cursoService;
    private final TurmaService turmaService;
    private final Scanner scanner;

    public Menu(AlunoService alunoService, ProfessorService professorService,
                CursoService cursoService, TurmaService turmaService) {
        this.alunoService = alunoService;
        this.professorService = professorService;
        this.cursoService = cursoService;
        this.turmaService = turmaService;
        this.scanner = new Scanner(System.in);
    }

    /** Sinaliza que a entrada acabou (ex.: Ctrl+D) para encerrar sem stack trace. */
    private static class EntradaEncerradaException extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }

    public void exibirMenu() {

        System.out.println("\nBem-vindo ao Sistema de Gestão Educacional SGE\n");

        int opcao = -1;

        try {
            while (opcao != 0) {
                imprimirOpcoes();
                opcao = lerOpcao();
                executar(opcao);
            }
        } catch (EntradaEncerradaException e) {
            System.out.println("\nEntrada encerrada. Saindo do sistema.");
        }
    }

    private void imprimirOpcoes() {
        System.out.println("===== ESCOLHA UMA OPÇÃO =====");
        System.out.println();
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Listar alunos");
        System.out.println();
        System.out.println("3 - Cadastrar professor");
        System.out.println("4 - Listar professores");
        System.out.println();
        System.out.println("5 - Cadastrar curso");
        System.out.println("6 - Listar cursos");
        System.out.println();
        System.out.println("7 - Criar turma");
        System.out.println("8 - Listar turmas");
        System.out.println();
        System.out.println("9 - Associar aluno à turma");
        System.out.println("10 - Associar professor à turma");
        System.out.println();
        System.out.println("11 - Registrar avaliação");
        System.out.println("12 - Gerar relatórios gerais");
        System.out.println();
        System.out.println("0 - Sair");
    }

    // Qualquer erro de validação (entrada, model ou service) vira uma mensagem
    // e o programa volta ao menu, sem perder os dados já cadastrados.
    private void executar(int opcao) {
        try {
            switch (opcao) {
                case 1 -> cadastrarAluno();
                case 2 -> listarAlunos();
                case 3 -> cadastrarProfessor();
                case 4 -> listarProfessores();
                case 5 -> cadastrarCurso();
                case 6 -> listarCursos();
                case 7 -> criarTurma();
                case 8 -> listarTurmas();
                case 9 -> associarAlunoATurma();
                case 10 -> associarProfessorATurma();
                case 11 -> registrarAvaliacao();
                case 12 -> gerarRelatorios();
                case 0 -> System.out.println("Saindo do sistema.");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // =====================================
    // LEITURA DA ENTRADA
    // =====================================

    private String lerTexto(String mensagem) {
        System.out.println(mensagem);
        if (!scanner.hasNextLine()) {
            throw new EntradaEncerradaException();
        }
        return scanner.nextLine();
    }

    private int lerInteiro(String mensagem) {
        String texto = lerTexto(mensagem).trim();
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Entrada inválida: informe um número inteiro.");
        }
    }

    private double lerNota(String mensagem) {
        String texto = lerTexto(mensagem).trim().replace(',', '.');
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Entrada inválida: informe uma nota numérica entre 0 e 10.");
        }
    }

    // Texto ou número fora do formato vira -1, tratado como opção inválida
    private int lerOpcao() {
        if (!scanner.hasNextLine()) {
            throw new EntradaEncerradaException();
        }
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // =====================================
    // ALUNOS
    // =====================================

    private void cadastrarAluno() {
        System.out.println("Cadastro de aluno selecionado.");

        String nome = lerTexto("Digite o nome do aluno:");
        int matricula = lerInteiro("Digite a matrícula do aluno:");
        String curso = lerTexto("Digite o curso do aluno:");

        Aluno aluno = new Aluno(nome, matricula, curso);
        alunoService.cadastrarAluno(aluno);

        System.out.println("Aluno cadastrado com sucesso: "
                + aluno.getNome() + ", Matrícula: " + aluno.getMatricula()
                + ", Curso: " + aluno.getCurso());
    }

    private void listarAlunos() {
        System.out.println("Listagem de alunos selecionada.");

        List<Aluno> alunos = alunoService.listarAlunos();

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno foi cadastrado.");
            return;
        }

        System.out.println("Alunos cadastrados:");
        for (Aluno a : alunos) {
            System.out.println("Nome: " + a.getNome()
                    + ", Matrícula: " + a.getMatricula()
                    + ", Curso: " + a.getCurso());
        }
    }

    // =====================================
    // PROFESSORES
    // =====================================

    private void cadastrarProfessor() {
        System.out.println("Cadastro de professor selecionado.");

        String nome = lerTexto("Digite o nome do professor:");
        String especialidade = lerTexto("Digite a especialidade do professor:");
        int registro = lerInteiro("Digite o registro do professor:");

        Professor professor = new Professor(nome, especialidade, registro);
        professorService.cadastrarProfessor(professor);

        System.out.println("Professor cadastrado com sucesso: "
                + professor.getNome() + ", Especialidade: " + professor.getEspecialidade()
                + ", Registro: " + professor.getRegistro());
    }

    private void listarProfessores() {
        System.out.println("Listagem de professores selecionada.");

        List<Professor> professores = professorService.listarProfessores();

        if (professores.isEmpty()) {
            System.out.println("Nenhum professor foi cadastrado.");
            return;
        }

        System.out.println("Professores cadastrados:");
        for (Professor p : professores) {
            System.out.println("Nome: " + p.getNome()
                    + ", Especialidade: " + p.getEspecialidade()
                    + ", Registro: " + p.getRegistro());
        }
    }

    // =====================================
    // CURSOS
    // =====================================

    private void cadastrarCurso() {
        System.out.println("Cadastro de curso selecionado.");

        // O tipo é perguntado primeiro: se for inválido, nada foi digitado à toa.
        String tipo = lerTexto("""
                Qual o tipo de curso?
                1 - Presencial
                2 - EAD""").trim();

        if (!tipo.equals("1") && !tipo.equals("2")) {
            System.out.println("Opção inválida. Tente novamente.");
            return;
        }

        String nome = lerTexto("Digite o nome do curso:");
        int cargaHoraria = lerInteiro("Digite a carga horária do curso (em horas):");
        int codigo = lerInteiro("Digite o código do curso:");

        Curso curso;
        if (tipo.equals("1")) {
            String sala = lerTexto("Digite a sala de aula:");
            curso = new CursoPresencial(nome, codigo, cargaHoraria, sala);
        } else {
            String plataforma = lerTexto("Digite a plataforma virtual:");
            curso = new CursoEAD(nome, codigo, cargaHoraria, plataforma);
        }

        cursoService.cadastrarCurso(curso);

        System.out.println("Curso " + curso.getTipo() + " cadastrado com sucesso!");
    }

    private void listarCursos() {
        System.out.println("Listagem de cursos selecionada.");

        List<Curso> cursos = cursoService.listarCursos();

        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso foi cadastrado.");
            return;
        }

        System.out.println("Cursos cadastrados:");
        for (Curso c : cursos) {
            System.out.print("Código: " + c.getCodigo() + " | ");
            c.detalharCurso(); // polimorfismo: cada tipo de curso mostra o que lhe é próprio
        }
    }

    // =====================================
    // TURMAS
    // =====================================

    private void criarTurma() {
        System.out.println("===== CRIAR TURMA =====");

        int codigoTurma = lerInteiro("Digite o código da turma:");
        turmaService.verificarCodigoDisponivel(codigoTurma);

        if (professorService.listarProfessores().isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
            return;
        }

        for (Professor p : professorService.listarProfessores()) {
            System.out.println("Professor: " + p.getNome()
                    + ", Especialidade: " + p.getEspecialidade()
                    + ", Registro: " + p.getRegistro());
        }

        int registro = lerInteiro("Digite o registro do professor:");
        Professor professor = professorService.buscarPorRegistro(registro);

        if (cursoService.listarCursos().isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
            return;
        }

        for (Curso c : cursoService.listarCursos()) {
            System.out.println("Curso: " + c.getNome()
                    + ", Carga horária: " + c.getCargaHoraria() + "h"
                    + ", Código: " + c.getCodigo()
                    + ", Tipo: " + c.getTipo());
        }

        int codigoCurso = lerInteiro("Digite o código do curso:");
        Curso curso = cursoService.buscarPorCodigo(codigoCurso);

        turmaService.cadastrarTurma(new Turma(codigoTurma, professor, curso));

        System.out.println("Turma cadastrada com sucesso!");
    }

    private void listarTurmas() {
        System.out.println("\n========== LISTAGEM DE TURMAS ==========");

        List<Turma> turmas = turmaService.listarTurmas();

        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma foi cadastrada.");
            return;
        }

        System.out.println("\n===== TURMAS CADASTRADAS =====");

        for (Turma t : turmas) {
            System.out.println("-----------------------------------");
            System.out.println("Código da turma: " + t.getCodigo());

            System.out.println("Professor: " + t.getProfessor().getNome());
            System.out.println("Especialidade: " + t.getProfessor().getEspecialidade());
            System.out.println("Registro: " + t.getProfessor().getRegistro());

            System.out.println("Curso: " + t.getCurso().getNome());
            System.out.println("Carga horária: " + t.getCurso().getCargaHoraria() + "h");
            System.out.println("Tipo: " + t.getCurso().getTipo());

            System.out.println("Alunos matriculados: " + t.getListaAlunos().size());
            for (Aluno a : t.getListaAlunos()) {
                System.out.println("  - " + a.getNome() + " (matrícula " + a.getMatricula() + ")");
            }
            System.out.println("-----------------------------------");
        }
    }

    // =====================================
    // ASSOCIAÇÕES
    // =====================================

    private void associarAlunoATurma() {
        System.out.println("\n===== ASSOCIAR ALUNO À TURMA =====");

        if (alunoService.listarAlunos().isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        if (turmaService.listarTurmas().isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
            return;
        }

        for (Aluno a : alunoService.listarAlunos()) {
            System.out.println("Aluno: " + a.getNome() + ", Matrícula: " + a.getMatricula());
        }

        int matricula = lerInteiro("Digite a matrícula do aluno:");
        Aluno aluno = alunoService.buscarPorMatricula(matricula);

        for (Turma t : turmaService.listarTurmas()) {
            System.out.println("Código da turma: " + t.getCodigo());
        }

        int codigoTurma = lerInteiro("Digite o código da turma:");
        Turma turma = turmaService.buscarPorCodigo(codigoTurma);

        turmaService.matricularAluno(turma, aluno);

        System.out.println("Aluno associado à turma com sucesso!");
    }

    private void associarProfessorATurma() {
        System.out.println("\n===== ASSOCIAR PROFESSOR À TURMA =====");

        if (professorService.listarProfessores().isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
            return;
        }

        if (turmaService.listarTurmas().isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
            return;
        }

        for (Turma t : turmaService.listarTurmas()) {
            System.out.println("Código da turma: " + t.getCodigo()
                    + ", Professor atual: " + t.getProfessor().getNome());
        }

        int codigoTurma = lerInteiro("Digite o código da turma:");
        Turma turma = turmaService.buscarPorCodigo(codigoTurma);

        for (Professor p : professorService.listarProfessores()) {
            System.out.println("Professor: " + p.getNome() + ", Registro: " + p.getRegistro());
        }

        int registro = lerInteiro("Digite o registro do professor:");
        Professor professor = professorService.buscarPorRegistro(registro);

        Professor anterior = turmaService.associarProfessor(turma, professor);

        System.out.println("Professor associado à turma com sucesso!");
        System.out.println("Professor substituído: " + anterior.getNome()
                + " (registro " + anterior.getRegistro() + ")");
    }

    // =====================================
    // AVALIAÇÕES
    // =====================================

    private void registrarAvaliacao() {
        System.out.println("\n===== REGISTRAR AVALIAÇÃO =====");

        if (alunoService.listarAlunos().isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (Aluno a : alunoService.listarAlunos()) {
            System.out.println("Aluno: " + a.getNome() + ", Matrícula: " + a.getMatricula());
        }

        int matricula = lerInteiro("Digite a matrícula do aluno:");
        Aluno aluno = alunoService.buscarPorMatricula(matricula);

        // A avaliação é do aluno em uma turma: só vale para turmas em que ele está matriculado.
        List<Turma> turmasDoAluno = turmaService.listarTurmasDoAluno(aluno);

        if (turmasDoAluno.isEmpty()) {
            System.out.println("O aluno não está matriculado em nenhuma turma.");
            return;
        }

        for (Turma t : turmasDoAluno) {
            System.out.println("Código da turma: " + t.getCodigo()
                    + ", Curso: " + t.getCurso().getNome());
        }

        int codigoTurma = lerInteiro("Digite o código da turma:");
        Turma turma = turmaService.buscarPorCodigo(codigoTurma);

        String descricao = lerTexto("Digite a descrição da avaliação:");
        double nota = lerNota("Digite a nota (0 a 10):");

        alunoService.registrarAvaliacao(aluno, turma, descricao, nota);

        System.out.println("Avaliação registrada com sucesso!");
    }

    // =====================================
    // RELATÓRIOS
    // =====================================

    private void gerarRelatorios() {
        System.out.println("\n========== RELATÓRIOS GERAIS ==========");

        imprimirSecao("ALUNOS", alunoService.listarAlunos(), "Nenhum aluno cadastrado.");
        imprimirSecao("PROFESSORES", professorService.listarProfessores(), "Nenhum professor cadastrado.");
        imprimirSecao("CURSOS", cursoService.listarCursos(), "Nenhum curso cadastrado.");
        imprimirSecao("TURMAS", turmaService.listarTurmas(), "Nenhuma turma cadastrada.");

        System.out.println("\n===== ESTATÍSTICAS =====");
        System.out.println("Total de alunos: " + alunoService.listarAlunos().size());
        System.out.println("Total de professores: " + professorService.listarProfessores().size());
        System.out.println("Total de cursos: " + cursoService.listarCursos().size());
        System.out.println("Total de turmas: " + turmaService.listarTurmas().size());

        OptionalDouble media = alunoService.calcularMediaGeral();
        System.out.println("Média geral das avaliações: "
                + (media.isPresent() ? Avaliacao.formatarNota(media.getAsDouble()) : "nenhuma avaliação registrada"));

        System.out.println("\n===== FIM DOS RELATÓRIOS =====");
    }

    // Um único método atende a qualquer entidade: chama gerarRelatorio() de cada uma (polimorfismo)
    private void imprimirSecao(String titulo, List<? extends Relatorio> itens, String mensagemVazia) {
        System.out.println("\n===== " + titulo + " =====");

        if (itens.isEmpty()) {
            System.out.println(mensagemVazia);
            return;
        }

        for (Relatorio item : itens) {
            item.gerarRelatorio();
            System.out.println();
        }
    }
}
