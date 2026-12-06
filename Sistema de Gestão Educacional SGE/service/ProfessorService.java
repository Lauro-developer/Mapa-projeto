package service;

import java.util.List;
import model.Professor;
import repository.ProfessorRepository;

public class ProfessorService {

  private final ProfessorRepository professorRepository;

  public ProfessorService(ProfessorRepository professorRepository) {
    this.professorRepository = professorRepository;
  }

  public void cadastrarProfessor(Professor professor) {
    if (professor == null) {
      throw new IllegalArgumentException("Professor não pode ser nulo.");
    }
    if (professorRepository.buscarPorRegistro(professor.getRegistro()).isPresent()) {
      throw new IllegalArgumentException("Já existe um professor com esse registro.");
    }
    professorRepository.adicionarProfessor(professor);
  }

  public List<Professor> listarProfessores() {
    return professorRepository.listarProfessores();
  }

  public Professor buscarPorRegistro(int registro) {
    return professorRepository.buscarPorRegistro(registro)
        .orElseThrow(() -> new IllegalArgumentException("Professor não encontrado."));
  }
}
