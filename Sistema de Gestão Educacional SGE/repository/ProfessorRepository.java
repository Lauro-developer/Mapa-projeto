package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import model.Professor;

public class ProfessorRepository {

  // Armazenamento temporário em lista (somente em memória)
  private final ArrayList<Professor> professores = new ArrayList<>();

  public void adicionarProfessor(Professor professor) {
    professores.add(professor);
  }

  public List<Professor> listarProfessores() {
    return Collections.unmodifiableList(professores);
  }

  public Optional<Professor> buscarPorRegistro(int registro) {
    return professores.stream().filter(p -> p.getRegistro() == registro).findFirst();
  }
}
