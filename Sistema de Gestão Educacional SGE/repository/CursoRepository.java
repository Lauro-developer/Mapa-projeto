package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import model.Curso;

public class CursoRepository {

  // Armazenamento temporário em lista (somente em memória)
  private final ArrayList<Curso> cursos = new ArrayList<>();

  public void adicionarCurso(Curso curso) {
    cursos.add(curso);
  }

  public List<Curso> listarCursos() {
    return Collections.unmodifiableList(cursos);
  }

  public Optional<Curso> buscarPorCodigo(int codigo) {
    return cursos.stream().filter(c -> c.getCodigo() == codigo).findFirst();
  }
}
