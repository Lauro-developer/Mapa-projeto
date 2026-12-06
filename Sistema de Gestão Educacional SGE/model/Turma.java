package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Turma implements Relatorio {
    private final int codigo;
    private Professor professor;
    private final Curso curso;
    private final ArrayList<Aluno> listaAlunos = new ArrayList<>();

    // Toda turma nasce com professor e curso: nunca fica em estado incompleto.
    public Turma(int codigo, Professor professor, Curso curso) {
        this.codigo = Validacao.positivo(codigo, "Código da turma");
        if (professor == null) {
            throw new IllegalArgumentException("A turma precisa de um professor.");
        }
        if (curso == null) {
            throw new IllegalArgumentException("A turma precisa de um curso.");
        }
        this.professor = professor;
        this.curso = curso;
    }

    public int getCodigo() {
        return codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("A turma precisa de um professor.");
        }
        this.professor = professor;
    }

    public Curso getCurso() {
        return curso;
    }

    /** Visão somente leitura: alunos só entram/saem por adicionarAluno()/removerAluno(). */
    public List<Aluno> getListaAlunos() {
        return Collections.unmodifiableList(listaAlunos);
    }

    public boolean possuiAluno(Aluno aluno) {
        return aluno != null
                && listaAlunos.stream().anyMatch(a -> a.getMatricula() == aluno.getMatricula());
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo.");
        }
        if (possuiAluno(aluno)) {
            throw new IllegalArgumentException("Aluno já está matriculado nesta turma.");
        }
        listaAlunos.add(aluno);
    }

    public void removerAluno(Aluno aluno) {
        if (aluno == null || !listaAlunos.removeIf(a -> a.getMatricula() == aluno.getMatricula())) {
            throw new IllegalArgumentException("Aluno não está matriculado nesta turma.");
        }
    }

    public void exibirResumo() {
        System.out.println("Código da turma: " + codigo);
        System.out.println("Professor: " + professor.getNome());
        System.out.println("Curso: " + curso.getNome());
        System.out.println("Alunos matriculados: " + listaAlunos.size());
        for (Aluno a : listaAlunos) {
            System.out.println("  - " + a.getNome() + " (matrícula " + a.getMatricula() + ")");
        }
    }

    @Override
    public void gerarRelatorio() {
        exibirResumo();
    }
}
