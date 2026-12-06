package service;

import java.util.List;
import model.Curso;
import repository.CursoRepository;

public class CursoService {

  private final CursoRepository cursoRepository;

  public CursoService(CursoRepository cursoRepository) {
    this.cursoRepository = cursoRepository;
  }

  public void cadastrarCurso(Curso curso) {
    if (curso == null) {
      throw new IllegalArgumentException("Curso não pode ser nulo.");
    }
    if (cursoRepository.buscarPorCodigo(curso.getCodigo()).isPresent()) {
      throw new IllegalArgumentException("Já existe um curso com esse código.");
    }
    cursoRepository.adicionarCurso(curso);
  }

  public List<Curso> listarCursos() {
    return cursoRepository.listarCursos();
  }

  public Curso buscarPorCodigo(int codigo) {
    return cursoRepository.buscarPorCodigo(codigo)
        .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado."));
  }
}
