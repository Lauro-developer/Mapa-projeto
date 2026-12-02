package src.service;

import java.util.ArrayList;
import src.model.Curso;
import src.repository.CursoRepository;

public class CursoService {
  private CursoRepository cursoRepository;

  public CursoService() {
    this.cursoRepository = new CursoRepository();
  }

  public void cadastrarCurso(Curso curso) {
    cursoRepository.adicionarCurso(curso);
  }

  public ArrayList<Curso> listarCursos() {
    return cursoRepository.listarCursos();
  }
}
