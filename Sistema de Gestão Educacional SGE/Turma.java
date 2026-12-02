import java.util.ArrayList;
import src.model.Aluno;
import src.model.Curso;
import src.model.Professor;

public class Turma {
    private int codigo;
    private Professor professor;
    private Curso curso;
    private ArrayList<Aluno> listaAlunos;

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public ArrayList<Aluno> getListaAlunos() {
        return listaAlunos;
    }

    public void setListaAlunos(ArrayList<Aluno> listaAlunos) {
        this.listaAlunos = listaAlunos;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Turma() {
        listaAlunos = new ArrayList<Aluno>();
    }

    public void adicionarAluno(Aluno aluno) {
        listaAlunos.add(aluno);
    }

    public void removerAluno(Aluno aluno) {
        listaAlunos.remove(aluno);
    }

    public void exibirResumo() {
        System.out.println("\nProfessor: " + professor.getNome());
        System.out.println("\nCodigo da turma: " + codigo);
        System.out.println("\nCurso: " + curso.getNome());
        System.out.println("Alunos Matriculados: " + listaAlunos.size());
    }
}
