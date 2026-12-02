package src.repository;

import src.model.Curso;
import java.util.ArrayList;

public class CursoRepository {
  private ArrayList<Curso> cursos;

  public CursoRepository() {
    this.cursos = new ArrayList<>();
  }

  public void adicionarCurso(Curso curso) {
    cursos.add(curso);
  }

  public ArrayList<Curso> listarCursos() {
    return cursos;
  }
}
