package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import model.Turma;

public class TurmaRepository {

  // Armazenamento temporário em lista (somente em memória)
  private final ArrayList<Turma> turmas = new ArrayList<>();

  public void adicionarTurma(Turma turma) {
    turmas.add(turma);
  }

  public List<Turma> listarTurmas() {
    return Collections.unmodifiableList(turmas);
  }

  public Optional<Turma> buscarPorCodigo(int codigo) {
    return turmas.stream().filter(t -> t.getCodigo() == codigo).findFirst();
  }
}
